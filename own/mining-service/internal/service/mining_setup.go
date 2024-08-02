package service

import (
	"context"
	"strconv"
	"time"

	"github.com/Shopify/sarama"
	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	client_grpc "gitlab.senseauto.com/beacon/app/common-go/client/grpc"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmlib "gitlab.senseauto.com/beacon/app/common-go/lib"
	"gitlab.senseauto.com/beacon/app/common-go/lib/genid"
	cmpb "gitlab.senseauto.com/beacon/app/common-go/lib/pb"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/model"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/model/dao"
	sim_case_api "gitlab.senseauto.com/beacon/app/proto/api/simcase-business-service/v1"
	"google.golang.org/protobuf/types/known/timestamppb"
)

type MiningStatus int32

const (
	Downloading MiningStatus = iota
	Downloaded
	Notified
	Digged
	Uploaded
	Completed
	DigFailed
)

func (s *MiningServer) setupKafka(ctx context.Context) {
	cmclient.Kafka.RunReaderRoutine(ctx, constant.CfgKafkaDeviceTaskReaderKey, nil,
		func(msg *sarama.ConsumerMessage) (bool, error) {
			dt := &sim_case_api.DigTaskNotifyMessage{}
			if err := cmpb.Unmarshal(msg.Value, dt); err != nil {
				return true, err
			}

			items, err := s.mappingKafkaDeviceTasks(dt)
			if err != nil {
				return true, err
			}

			if err := s.deviceTaskModel.UpsertDeviceTask(ctx, items); err != nil {
				return true, err
			}

			return true, nil
		},
	)
}

func (s *MiningServer) setupGRPC(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	dataCfg := client_grpc.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgGRPCDataKey, &dataCfg); err != nil {
		logger.Panic(err)
	}

	deviceCfg := client_grpc.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgGRPCDeviceKey, &deviceCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.GRPC.Global(ctx, map[string]client_grpc.Config{
		constant.CfgGRPCDataKey:   dataCfg,
		constant.CfgGRPCDeviceKey: deviceCfg,
	})
}

func (s *MiningServer) mappingKafkaDeviceTask(di *sim_case_api.DeviceInfo) (*dao.DeviceTask, error) {
	id, err := genid.NextID()
	if err != nil {
		return nil, err
	}

	return &dao.DeviceTask{
		ID:         id,
		DeviceID:   di.GetDeviceId(),
		TaskID:     di.GetTaskId(),
		DeviceSlot: di.GetDeviceSlot(),
		Status:     int32(di.GetStatus()),
		CreatedAt:  cmlib.ToMilliSeconds(di.GetCreatedAt().AsTime()),
		UpdatedAt:  cmlib.ToMilliSeconds(time.Now()),
	}, nil
}

func (s *MiningServer) mappingKafkaDeviceTasks(dt *sim_case_api.DigTaskNotifyMessage) ([]*dao.DeviceTask, error) {
	ret := make([]*dao.DeviceTask, 0, len(dt.GetItems()))

	for _, dt := range dt.GetItems() {
		res, err := s.checkDeviceTask(dt)
		if err != nil {
			return nil, err
		}

		if res != nil {
			res.DeviceSlot = dt.GetDeviceSlot()
			res.Status = int32(dt.GetStatus())
			ret = append(ret, res)

			continue
		}

		v, err := s.mappingKafkaDeviceTask(dt)
		if err != nil {
			return nil, err
		}

		ret = append(ret, v)
	}

	return ret, nil
}

func (s *MiningServer) mappingKafkaTaskResult(
	ds *dao.TaskInfo,
	status int32,
	caseTypeMap map[string]string,
) *sim_case_api.DigResultNotifyMessage {
	taskTimestamp := timestamppb.Now()

	mecID := strconv.FormatUint(ds.DeviceID, 10)

	caseDetails := make([]*sim_case_api.DigResultNotifyMessage_CaseDetail, 0, len(caseTypeMap))
	for k, v := range caseTypeMap {
		caseDetails = append(caseDetails, &sim_case_api.DigResultNotifyMessage_CaseDetail{
			HmiPath:  "/" + s.bucketName + "/" + mecID + "/hmi/" + k + ".hmi.zip",
			OssPath:  "/" + s.bucketName + "/" + mecID + "/zip_case/" + k + ".zip",
			TypeCode: v,
		})
	}

	return &sim_case_api.DigResultNotifyMessage{
		DeviceId:    ds.DeviceID,
		TaskId:      ds.TaskID,
		CaseDetails: caseDetails,
		Status:      s.convertTaskStatus(status),
		GenerateAt:  taskTimestamp,
		CreatedAt:   taskTimestamp,
	}
}

func (s *MiningServer) convertTaskStatus(status int32) sim_case_api.DigResultNotifyMessage_Status {
	if MiningStatus(status) == Completed {
		return sim_case_api.DigResultNotifyMessage_STATUS_SUCCESS
	}

	return sim_case_api.DigResultNotifyMessage_STATUS_ABNORMAL
}

func (s *MiningServer) checkDeviceTask(dt *sim_case_api.DeviceInfo) (*dao.DeviceTask, error) {
	return s.deviceTaskModel.GetDeviceTaskByFilter(context.Background(), model.GetDeviceTaskFilter{
		DeviceID: &auth_filter.UInt64Field{Eq: &dt.DeviceId},
		TaskID:   &auth_filter.UInt64Field{Eq: &dt.TaskId},
	})
}
