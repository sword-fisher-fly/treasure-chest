package service

import (
	"context"
	"errors"
	"fmt"
	"os"
	"os/exec"
	"strconv"
	"strings"
	"syscall"
	"time"

	"github.com/Shopify/sarama"
	backoff "github.com/cenkalti/backoff"
	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmzk "gitlab.senseauto.com/beacon/app/common-go/client/zookeeper"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmlib "gitlab.senseauto.com/beacon/app/common-go/lib"
	"gitlab.senseauto.com/beacon/app/common-go/lib/genid"
	cmpb "gitlab.senseauto.com/beacon/app/common-go/lib/pb"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/model"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/model/dao"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/service/helper"
	"gitlab.senseauto.com/beacon/app/proto/api/common"
	v2x_data_api "gitlab.senseauto.com/beacon/app/proto/api/data-manager-service"
	v2x_device_api "gitlab.senseauto.com/beacon/app/proto/api/v2x-device/v1"
	"google.golang.org/protobuf/types/known/timestamppb"
)

type MiningConfig struct {
	AvgSize int64 `mapstructure:"avg_size"`
}

type RetryConfig struct {
	Enabled  bool   `mapstructure:"enabled"`
	Strategy string `mapstructure:"strategy"`
	Times    int64  `mapstructure:"times"`
	Interval int64  `mapstructure:"interval"`
}

type MiningServer struct {
	deviceTaskModel model.DeviceTaskModel
	taskInfoModel   model.TaskInfoModel

	zkClient *cmzk.Wrapper

	config MiningConfig
	retry  backoff.BackOff

	miningScriptPath        string
	fileConverterScriptPath string

	retainTemporaryData bool

	bucketName string

	miningInterval int64

	done chan struct{}
}

func NewMiningServer(ctx context.Context) *MiningServer {
	logger := cmlog.Extract(ctx)

	config := MiningConfig{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgMecData, &config); err != nil {
		logger.Panic(err)
	}

	retryConfig := RetryConfig{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgRetry, &retryConfig); err != nil {
		logger.Panic(err)
	}

	srv := &MiningServer{
		deviceTaskModel: model.NewDeviceTask(),
		taskInfoModel:   model.NewTaskInfo(),

		config:                  config,
		retry:                   buildRetryer(ctx, &retryConfig),
		miningScriptPath:        cmconfig.Global().GetString(constant.CfgMiningScript),
		fileConverterScriptPath: cmconfig.Global().GetString(constant.CfgFileConverterScript),

		retainTemporaryData: cmconfig.Global().GetBool(constant.CfgRetainTemporaryData),

		miningInterval: cmconfig.Global().GetInt64(constant.CfgMiningInterval),

		zkClient: cmclient.Zookeeper.New(ctx),
		done:     make(chan struct{}),
	}

	buckets := cmconfig.Global().GetStringSlice(constant.CfgMinioBuckets)
	if len(buckets) == 0 {
		logger.Panic("empty buckets slice")
	}

	bucketName := buckets[0]
	if err := cmclient.Minio.EnsureBucket(ctx, bucketName); err != nil {
		logger.Panicf("ensure bucket error: %v", err)
	}

	srv.bucketName = bucketName

	srv.setupKafka(ctx)
	srv.setupGRPC(ctx)

	return srv
}

func (s *MiningServer) Run(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	if err := s.setupMiningInstanceRegister(ctx); err != nil {
		logger.Panicf("failed to register the mining instance to zookeeper, err: %v", err)
	}

	go s.loopDeviceTaskAndChooseMecToMining(ctx)
}

// loopDeviceTaskAndChooseMecToMining will fetch all the device task managed by the current pod and then iterate on them to
// figure out the mec whose data is ready to start the process of mining.
// Note:
//
//	It is guaranteed by the `done` channel that at most one mining process is launched at the same moment.
func (s *MiningServer) loopDeviceTaskAndChooseMecToMining(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	ticker := time.NewTicker(time.Duration(s.miningInterval) * time.Second)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
		}

		logger.Info(">>>>>  monitor mec task  >>>>>>")

		startSlotID, endSlotID, err := s.computeDeviceSlotSpan(ctx)
		if err != nil {
			logger.Errorf("failed to compute device slot span, err: %v", err)

			continue
		}

		logger.Infof("device slot span is located at [%d, %d)", startSlotID, endSlotID)

		dts, err := s.fetchOwnedDeviceTask(ctx, startSlotID, endSlotID)
		if err != nil {
			logger.Errorf("failed to retrieve all device task, err: %v", err)

			continue
		}

		logger.Infof("fetch %d device task owned by the pod", len(dts))

		for _, dt := range dts {
			lastMiningTime, err := s.getLastMiningTime(ctx, dt.DeviceID, dt.TaskID, dt.UpdatedAt)
			if err != nil {
				logger.Errorf("failed to get last mining time of the mecID: %d, err: %v", dt.DeviceID, err)
				continue
			}

			ready, toTime, err := s.isMecDataReady(ctx, dt, lastMiningTime)
			if err != nil {
				logger.Errorf("failed to check the data of mecID: %d, err: %v", dt.DeviceID, err)
				continue
			}

			if !ready {
				continue
			}

			go s.startMining(ctx, dt, lastMiningTime, toTime)

			<-s.done
		}
	}
}

// computeDeviceSlotSpan calculates the task of device divided by the field `device_slot` to figure out the tasks
// which will be handled by the current mining instance.
//  1. get the count of all active mining instances and the consitent hash space size defined by the `v2x-device`
//     then compute to get the span size as `(hash-space)/count(insntance)`
//  2. get the span index from the podName which looks like `mining-service-1` and compute to get the index span as 1
//  3. compute the span of the device slot managed by the current pod as [left, right), if the index of the podName is
//     any but not the last one, then the span is [index*span, (index+1)*span) and the last's span is [span*index, hash-size)
func (s *MiningServer) computeDeviceSlotSpan(ctx context.Context) (uint64, uint64, error) {
	logger := cmlog.Extract(ctx)

	allPods, err := s.getAllActiveMiningInstance(ctx)
	if err != nil {
		logger.Errorf("compute device slot span failed, err: %v", err)

		return uint64(0), uint64(0), err
	}

	if len(allPods) == 0 {
		return uint64(0), uint64(0), errors.New("zk session may be expired, try it later")
	}

	logger.Infof("pod instances: %v", allPods)

	span := constant.HashSpaceSize / len(allPods)

	podName, err := os.Hostname()
	if err != nil {
		logger.Errorf("compute device slot span failed, err: %v", err)

		return uint64(0), uint64(0), err
	}

	fields := strings.Split(podName, "-")

	idx, err := strconv.Atoi(fields[len(fields)-1])
	if err != nil {
		logger.Errorf("compute device slot span failed, err: %v", err)

		return uint64(0), uint64(0), err
	}

	var startSlotID, endSlotID uint64

	if idx != len(allPods)-1 {
		startSlotID, endSlotID = uint64(span*idx), uint64(span*(idx+1))
	} else {
		startSlotID, endSlotID = uint64(span*(len(allPods)-1)), uint64(constant.HashSpaceSize)
	}

	return startSlotID, endSlotID, nil
}

func (s *MiningServer) isMecDataReady(ctx context.Context, dt *dao.DeviceTask, fromTime int64) (bool, int64, error) {
	reply, err := helper.CheckMecDataDuration(ctx, &v2x_data_api.CheckMecDataDurationRequest{
		MecId:    strconv.FormatUint(dt.DeviceID, 10),
		FromTime: timestamppb.New(cmlib.FromMilliSeconds(fromTime)),
		Size:     int32(s.config.AvgSize),
	})
	if err != nil {
		return false, int64(0), err
	}

	return reply.GetIsSufficient(), cmlib.ToMilliSeconds(reply.GetToTime().AsTime()), nil
}

// startMining launches the pipeline process of the mining.
func (s *MiningServer) startMining(ctx context.Context, dt *dao.DeviceTask, fromTime, toTime int64) {
	logger := cmlog.Extract(ctx)

	startTime := time.Now()
	defer func() {
		logger.Infof("Summary for mecID: %d, average size: %dMB, total time consumed: %s",
			dt.DeviceID, s.config.AvgSize, timeConsumed(startTime))
	}()

	if err := s.pipelineHandleMecMapAndData(ctx, dt, fromTime, toTime); err != nil {
		logger.Errorf("failed to pipeline handle the data of mecID:%d, err: %v", dt.DeviceID, err)
	}
}

// The real process of mining is divided into the following steps. When echo step is finished, the result will
// be updated into the db.
// 1) download the mec map from `v2x-device` and record the task record status into the db.
// 2) download the mec-data from the `v2x-device` between the `from_time` to `to_time`
// 3) pass both mec map and mec data to invoke the `mining“ script to start mining
// 4) pass the mining result generated by step 3) to invoke the `osdtransfer` script to convert the format
// 5) package the converted file and upload them to object storage
//
//nolint:funlen
func (s *MiningServer) pipelineHandleMecMapAndData(ctx context.Context, dt *dao.DeviceTask, fromTime, toTime int64) error {
	logger := cmlog.Extract(ctx)

	var (
		miningStatus MiningStatus
		faultReason  string
		id           uint64
		caseTypeMap  map[string]string
		handleErr    error
	)

	now := time.Now()

	workDir := s.buildMecMiningDirWithTimeSpan(dt.DeviceID, fromTime, toTime)

	logger.Infof(">>>>>>>> mining started, mecID: %d, from_time: %d, to_time: %d", dt.DeviceID, fromTime, toTime)

	defer func() {
		if handleErr == nil {
			miningStatus = Completed
		} else {
			faultReason = handleErr.Error()
			logger.Errorf("failed to pipeline handle mecID: %d, err: %v", dt.DeviceID, handleErr)
		}

		logger.Infof("<7> upload case -> send message phase, mecID: %d, uuid:%d, time consumed: %s", dt.DeviceID, id, timeConsumed(now))

		if len(caseTypeMap) > 0 {
			if err := s.notifyMiningResult(ctx, id, int32(miningStatus), caseTypeMap); err != nil {
				logger.Errorf("failed to send off mining result for mecID: %d, err: %v", dt.DeviceID, err)
			}
		}

		if err := s.updateTaskInfo(ctx, id, miningStatus, faultReason); err != nil {
			logger.Errorf("finally failed to update task info for mecID: %d, err: %v", dt.DeviceID, err)
		}

		if err := s.cleanUpDataFile(ctx, workDir); err != nil {
			logger.Errorf("failed to clean temporary data by mecID: %d", dt.DeviceID)
		}

		s.done <- struct{}{}
	}()

	if id, handleErr = genid.NextID(); handleErr != nil {
		return handleErr
	}

	logger.Infof("<1> mining init phase, mecID: %d, uuid: %d", dt.DeviceID, id)

	if handleErr = s.initDataDir(ctx, workDir); handleErr != nil {
		return handleErr
	}

	if handleErr = s.taskInfoModel.InsertTaskInfo(ctx, &dao.TaskInfo{
		ID:        id,
		DeviceID:  dt.DeviceID,
		TaskID:    dt.TaskID,
		StartTime: fromTime,
		EndTime:   toTime,
		Status:    -1,
		CreatedAt: cmlib.ToMilliSeconds(now),
	}); handleErr != nil {
		return handleErr
	}

	logger.Infof("<2> init -> download map phase, mecID: %d, uuid: %d, time consumed: %s", dt.DeviceID, id, timeConsumed(now))

	miningStatus = Downloading

	if handleErr = s.downloadMecMapOrCreateSymblicLink(ctx, dt.DeviceID, workDir); handleErr != nil {
		return handleErr
	}

	if handleErr = s.updateTaskInfo(ctx, id, miningStatus, ""); handleErr != nil {
		return handleErr
	}

	logger.Infof("<3> download map to download mec data phase, mecID: %d, uuid: %d, time consumed: %s", dt.DeviceID, id, timeConsumed(now))

	mecDataFile := s.buildMecDataDownloadFileName(workDir)
	checkPointFile := s.buildCheckpointFileName(workDir)

	if handleErr = s.downloadMecDataByStream(ctx, dt.DeviceID, fromTime, toTime, checkPointFile, mecDataFile); handleErr != nil {
		return handleErr
	}

	miningStatus = Downloaded

	if handleErr = s.updateTaskInfo(ctx, id, miningStatus, ""); handleErr != nil {
		return handleErr
	}

	hdMapFile := s.buildHDMapSymbolicLinkPath(workDir)

	logger.Infof("<4> download mec data -> run mining phase, mecID: %d, uuid: %d, time consumed: %s", dt.DeviceID, id, timeConsumed(now))

	miningResultPath := s.buildMiningResultFilePath(workDir)

	var v2xMapFile string
	if exist := isExistFile(s.buildMecV2XMapPath(dt.DeviceID)); exist {
		v2xMapFile = s.buildV2XMapSymbolicLinkPath(workDir)
	}

	if handleErr = s.runMiningProgram(ctx, hdMapFile, v2xMapFile, mecDataFile, workDir, miningResultPath); handleErr != nil {
		miningStatus = DigFailed

		return handleErr
	}

	logger.Infof("<5> run mining -> file convert phase, mecID: %d, uuid: %d, time consumed: %s", dt.DeviceID, id, timeConsumed(now))

	// TODO: debug
	if err := s.checkMiningResult(ctx, dt.DeviceID, miningResultPath); os.IsNotExist(err) {
		logger.Infof("mining no case from mecID: %d, from_time: %d, to_time: %d", dt.DeviceID, fromTime, toTime)

		return handleErr
	}

	if handleErr = s.runFileConvertProgram(ctx, 1, miningResultPath, hdMapFile, workDir); handleErr != nil {
		return handleErr
	}

	logger.Infof("<6> file convert -> upload case phase, mecID: %d, uuid: %d, time consumed: %s", dt.DeviceID, id, timeConsumed(now))

	caseDir := s.buildCaseDir(workDir)

	if _, handleErr = os.Stat(caseDir); handleErr != nil {
		logger.Errorf("cann't find zip_case sub-directory, mecID: %d, err: %v", dt.DeviceID, handleErr)

		return handleErr
	}

	if caseTypeMap, handleErr = s.seperateCaseTypeAndNameFromCaseFileName(dt.DeviceID, caseDir); handleErr != nil {
		return handleErr
	}

	if handleErr = s.bulkUploadOSDFilesToOss(ctx, dt.DeviceID, workDir); handleErr != nil {
		return handleErr
	}

	miningStatus = Uploaded

	if handleErr = s.updateTaskInfo(ctx, id, miningStatus, ""); handleErr != nil {
		return handleErr
	}

	return nil
}

// initDataDir firstly cleans the directory including the map directory, the mining result directory,
// the mec data directory and the case convert directory, and secondly make all the directories as empty.
func (s *MiningServer) initDataDir(ctx context.Context, workDir string) error {
	if err := s.cleanUpDataFile(ctx, workDir); err != nil {
		return err
	}

	if err := os.MkdirAll(constant.MiningMapDir, 0755); err != nil {
		return err
	}

	if err := os.MkdirAll(workDir, 0755); err != nil {
		return err
	}

	return nil
}

func (s *MiningServer) cleanUpDataFile(ctx context.Context, workDir string) error {
	if s.retainTemporaryData {
		return nil
	}

	if err := os.RemoveAll(workDir); err != nil {
		return err
	}

	return nil
}

func (s *MiningServer) seperateCaseTypeAndNameFromCaseFileName(mecID uint64, caseResultDir string) (map[string]string, error) {
	dirEntries, err := os.ReadDir(caseResultDir)
	if err != nil {
		return nil, err
	}

	fileNames := make([]string, 0, len(dirEntries))
	for _, d := range dirEntries {
		fileNames = append(fileNames, d.Name())
	}

	caseDetail := make(map[string]string)

	for _, v := range fileNames {
		v = strings.TrimSuffix(v, ".zip")
		fields := strings.Split(v, "_")

		caseDetail[v] = fields[len(fields)-1]
	}

	return caseDetail, nil
}

func (s *MiningServer) buildMecMiningDirWithTimeSpan(mecID uint64, fromTime int64, toTime int64) string {
	return fmt.Sprintf("%s/mec-%d/%d-%d", constant.DataRootDir, mecID, fromTime, toTime)
}

func (s *MiningServer) buildMecMapDir(mecID uint64) string {
	return fmt.Sprintf("%s/%d", constant.MiningMapDir, mecID)
}

func (s *MiningServer) buildMecHDMapPath(mecID uint64) string {
	return fmt.Sprintf("%s/HDMap.json", s.buildMecMapDir(mecID))
}

func (s *MiningServer) buildMecV2XMapPath(mecID uint64) string {
	return fmt.Sprintf("%s/V2XMap.json", s.buildMecMapDir(mecID))
}

func (s *MiningServer) buildHDMapSymbolicLinkPath(workDir string) string {
	return fmt.Sprintf("%s/HDMap.json", workDir)
}

func (s *MiningServer) buildV2XMapSymbolicLinkPath(workDir string) string {
	return fmt.Sprintf("%s/V2XMap.json", workDir)
}

func (s *MiningServer) buildMiningResultFilePath(workDir string) string {
	return fmt.Sprintf("%s/mec-mining-result.jsonlines", workDir)
}

func (s *MiningServer) buildCaseDir(workDir string) string {
	return fmt.Sprintf("%s/zip_case", workDir)
}

func (s *MiningServer) buildHMIDir(workDir string) string {
	return fmt.Sprintf("%s/hmi", workDir)
}

func (s *MiningServer) buildMecDataDownloadFileName(workDir string) string {
	return fmt.Sprintf("%s/mec-raw-data.json", workDir)
}

func (s *MiningServer) runMiningProgram(
	ctx context.Context,
	inputHDMapFile string,
	inputV2XMapFile string,
	inputDataFile string,
	temporaryDir string,
	outputFile string,
) error {
	args := []string{
		"-ih", inputHDMapFile,
		"-it", inputDataFile,
		"-t", temporaryDir,
		"-o", outputFile,
	}

	if inputV2XMapFile != "" {
		args = append([]string{"-iv", inputV2XMapFile}, args...)
	}

	return s.runCmd(ctx, s.miningScriptPath, args...)
}

func (s *MiningServer) runFileConvertProgram(
	ctx context.Context,
	parallel int,
	inputFile string,
	inputMapFile string,
	outputDir string,
) error {
	args := []string{
		"-p", strconv.Itoa(parallel),
		"-i", inputFile,
		"-m", inputMapFile,
		"-o", outputDir,
	}

	return s.runCmd(ctx, s.fileConverterScriptPath, args...)
}

func (s *MiningServer) notifyMiningResult(
	ctx context.Context,
	id uint64,
	status int32,
	caseTypeMap map[string]string,
) error {
	ti, err := s.ensureTaskInfo(ctx, id)
	if err != nil {
		return err
	}

	dr := s.mappingKafkaTaskResult(ti, status, caseTypeMap)

	msg, err := cmpb.Marshal(dr)
	if err != nil {
		return nil
	}

	if err := cmclient.Kafka.SendMessage(ctx, constant.CfgKafkaCaseResultWriterKey, &sarama.ProducerMessage{
		Key:   sarama.StringEncoder(strconv.FormatUint(dr.DeviceId, 10)),
		Value: sarama.ByteEncoder(msg),
	}); err != nil {
		return err
	}

	return nil
}

func (s *MiningServer) downloadMecMapOrCreateSymblicLink(
	ctx context.Context,
	mecID uint64,
	workDir string,
) error {
	mapFile := s.buildMecMapDownloadFileName(mecID)

	defer func() { os.Remove(mapFile) }()

	if _, err := os.Stat(s.buildMecMapDir(mecID)); os.IsNotExist(err) {
		if err := s.downloadMapFromV2XDevice(ctx, mecID, mapFile); err != nil {
			return err
		}

		if err := s.unPackMecMap(mapFile, s.buildMecMapDir(mecID)); err != nil {
			return err
		}
	}

	// 1) create HDMap symbolic link
	if err := os.Symlink(s.buildMecHDMapPath(mecID), s.buildHDMapSymbolicLinkPath(workDir)); err != nil {
		return err
	}

	// 2) create V2XMap symbolic link
	if !isExistFile(s.buildMecV2XMapPath(mecID)) {
		return nil
	}

	return os.Symlink(s.buildMecV2XMapPath(mecID), s.buildV2XMapSymbolicLinkPath(workDir))
}

func (s *MiningServer) unPackMecMap(mapFile string, destDir string) error {
	return tarGzUnzip(mapFile, destDir)
}

func (s *MiningServer) downloadMapFromV2XDevice(
	ctx context.Context,
	mecID uint64,
	mapFile string,
) error {
	ret, err := helper.GetMapPath(ctx, &v2x_device_api.GetMapPathRequest{
		MecNo: strconv.FormatUint(mecID, 10),
	})
	if err != nil {
		return err
	}

	fields := strings.SplitN(ret.GetData().GetPath(), "/", 2)
	if len(fields) != 2 {
		return fmt.Errorf("map path is %s, but it needs to be as the format <bucket>/<object>", ret.GetData().GetPath())
	}

	return cmclient.Minio.FGetObject(ctx, fields[0], fields[1], mapFile)
}

func (s *MiningServer) buildMecMapDownloadFileName(mecID uint64) string {
	return fmt.Sprintf("%s/%d-map.tar.gz", constant.MiningMapDir, mecID)
}

func (s *MiningServer) buildCheckpointFileName(workDir string) string {
	return fmt.Sprintf("%s/.checkpoint", workDir)
}

// download mec's data in the gRPC stream way and copy data into the specified file.
func (s *MiningServer) downloadMecDataByStream(
	ctx context.Context,
	mecID uint64,
	fromTime int64,
	toTime int64,
	checkPointFile string,
	fileName string,
) error {
	logger := cmlog.Extract(ctx)

	mecDataReq := &v2x_data_api.GetMecDataRequest{
		MecId:    strconv.FormatUint(mecID, 10),
		FromTime: timestamppb.New(cmlib.FromMilliSeconds(fromTime)),
		ToTime:   timestamppb.New(cmlib.FromMilliSeconds(toTime)),
		Page: &common.PageWithState{
			Limit: constant.MaxDownloadMecData,
		},
	}

	return backoff.Retry(func() error {
		err := helper.FGetMecDataByStream(ctx, mecDataReq, checkPointFile, fileName)
		if err == nil {
			return nil
		}

		// Note: If and only if the error returned by `helper.FGetMecDataByStream` is `helper.ErrMecDataStream`,
		// it will read the content from the checkpoint file as the next `fromTime` of the mec data. If any other
		// error occurs, it will be marked as `backoff.Permanent(err)` to terminate the retry process.
		if errors.Is(err, helper.ErrMecDataStream) {
			bs, err := os.ReadFile(checkPointFile)
			if err != nil {
				logger.Errorf("downloadMecDataByStream => read checkpoint file failed, err: %v", err)

				return backoff.Permanent(err)
			}

			lastEndTime, err := strconv.ParseInt(string(bs), 10, 64)
			if err != nil {
				logger.Errorf("downloadMecDataByStream => parse checkpoint timestamp failed, err: %v", err)

				return backoff.Permanent(err)
			}

			mecDataReq.FromTime = timestamppb.New(cmlib.FromMilliSeconds(lastEndTime))

			return err
		}

		return backoff.Permanent(err)
	}, s.retry)
}

func (s *MiningServer) bulkUploadCaseToOss(ctx context.Context, mecID uint64, workDir string) error {
	objPrefix := strconv.FormatUint(mecID, 10) + "/zip_case"
	dirPath := s.buildCaseDir(workDir)

	if err := cmclient.Minio.FPutObject(ctx, s.bucketName, objPrefix, dirPath); err != nil {
		return err
	}

	return nil
}

func (s *MiningServer) bulkUploadHMIToOss(ctx context.Context, mecID uint64, workDir string) error {
	objPrefix := strconv.FormatUint(mecID, 10) + "/hmi"
	dirPath := s.buildHMIDir(workDir)

	if err := cmclient.Minio.FPutObject(ctx, s.bucketName, objPrefix, dirPath); err != nil {
		return err
	}

	return nil
}

func (s *MiningServer) bulkUploadOSDFilesToOss(ctx context.Context, mecID uint64, workDir string) error {
	if err := s.bulkUploadCaseToOss(ctx, mecID, workDir); err != nil {
		return err
	}

	if err := s.bulkUploadHMIToOss(ctx, mecID, workDir); err != nil {
		return err
	}

	return nil
}

// https://www.lixueduan.com/posts/go/exex-cmd-timeout/
func (s *MiningServer) runCmd(
	ctx context.Context,
	striptPath string,
	args ...string,
) error {
	logger := cmlog.Extract(ctx)

	cmdCtx, cancel := context.WithTimeout(context.Background(), constant.CommandContextTimeout)
	defer cancel()

	cmd := exec.CommandContext(cmdCtx, striptPath, args...)

	cmd.SysProcAttr = &syscall.SysProcAttr{Setpgid: true}

	go func() {
		<-cmdCtx.Done()

		if cmdCtx.Err() != context.DeadlineExceeded {
			logger.Infof("script process is teminated by itself rather than by context deadline, pid: %d, err: %v", cmd.Process.Pid, cmdCtx.Err())

			return
		}

		logger.Infof("kill process, pid: %d, cmd: %s", cmd.Process.Pid, cmd)

		// TODO: it is equal to call cmd.Cancel() to kill the child process.
		err := syscall.Kill(cmd.Process.Pid, syscall.SIGKILL)
		if err != nil {
			logger.Errorf("kill err: %v", err)
		}
	}()

	logger.Infof("start cmd: %s", cmd)

	if output, err := cmd.CombinedOutput(); err != nil {
		// FIXBUG: If the message of the output is too long, it is hard to read and collected by logging system. Therefore, only the trailing
		// part of the message limited to `constant.MaxPipelineErrMessageLength` is retained.
		if len(output) > constant.MaxPipelineErrMessageLength {
			output = output[len(output)-constant.MaxPipelineErrMessageLength:]
		}

		logger.Errorf("command output: %s, err: %v", string(output), err)

		return wrapError(output)
	}

	return nil
}

func (s *MiningServer) EnsureDeviceTask(
	ctx context.Context,
	mecID uint64,
	taskID uint64,
) (*dao.DeviceTask, error) {
	inUsed := int32(1)

	dt, err := s.deviceTaskModel.GetDeviceTaskByFilter(ctx, model.GetDeviceTaskFilter{
		DeviceID: &auth_filter.UInt64Field{Eq: &mecID},
		TaskID:   &auth_filter.UInt64Field{Eq: &taskID},
		Status:   &auth_filter.Int32Field{Eq: &inUsed},
	})
	if err != nil {
		return nil, err
	}

	if dt == nil {
		return nil, cmerror.NotFound.WithMessage(strconv.FormatUint(mecID, 10))
	}

	return dt, nil
}

func (s *MiningServer) ensureTaskInfo(
	ctx context.Context,
	id uint64,
) (*dao.TaskInfo, error) {
	ti, err := s.taskInfoModel.GetTaskInfoByFilter(ctx, model.GetTaskInfoFilter{
		ID: &auth_filter.UInt64Field{Eq: &id},
	})
	if err != nil {
		return nil, err
	}

	if ti == nil {
		return nil, cmerror.NotFound.WithMessage(strconv.FormatUint(id, 10))
	}

	return ti, nil
}

func (s *MiningServer) getLastMiningTime(
	ctx context.Context,
	mecID uint64,
	taskID uint64,
	defaultValue int64,
) (int64, error) {
	status := int32(Completed)

	tis, err := s.taskInfoModel.FindTaskInfosByFilter(ctx, model.GetTaskInfoFilter{
		DeviceID: &auth_filter.UInt64Field{Eq: &mecID},
		TaskID:   &auth_filter.UInt64Field{Eq: &taskID},
		Status:   &auth_filter.Int32Field{Eq: &status},
	})
	if err != nil {
		return defaultValue, err
	}

	if len(tis) == 0 {
		return defaultValue, nil
	}

	return tis[0].EndTime, nil
}

func (s *MiningServer) updateTaskInfo(
	ctx context.Context,
	id uint64,
	dstStatus MiningStatus,
	faultMsg string,
) error {
	ti, err := s.ensureTaskInfo(ctx, id)
	if err != nil {
		return err
	}

	ti.Status = int32(dstStatus)

	if len(faultMsg) > constant.MaxPipelineErrMessageLength {
		faultMsg = faultMsg[:constant.MaxPipelineErrMessageLength]
	}

	ti.FaultReason = faultMsg

	if err := s.taskInfoModel.UpsertTaskInfo(ctx, []*dao.TaskInfo{ti}); err != nil {
		return err
	}

	return nil
}

func (s *MiningServer) fetchOwnedDeviceTask(
	ctx context.Context,
	startSlotID uint64,
	endSlotID uint64,
) ([]*dao.DeviceTask, error) {
	inUsed := int32(1)
	filter := model.GetDeviceTaskFilter{
		DeviceSlot: &auth_filter.UInt64Field{Gte: &startSlotID, Lt: &endSlotID},
		Status:     &auth_filter.Int32Field{Eq: &inUsed},
	}

	dts, err := s.deviceTaskModel.FindDeviceTasksByFilter(ctx, filter)
	if err != nil {
		return nil, err
	}

	return dts, nil
}

func (s *MiningServer) checkMiningResult(
	ctx context.Context,
	mecID uint64,
	miningResultPath string,
) error {
	logger := cmlog.Extract(ctx)
	// TODO: mining result may be empty
	st, err := os.Stat(miningResultPath)
	if err != nil {
		return err
	}

	logger.Infof("mecID: %d, file: %s, size of the mining result: %d", mecID, miningResultPath, st.Size())

	if st.Size() > (s.config.AvgSize*3)<<20 {
		logger.Infof("@@@@ minning result file: %s is too big @@@@", miningResultPath)
	}

	return nil
}
