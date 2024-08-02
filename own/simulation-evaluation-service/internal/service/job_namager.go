package service

import (
	"context"
	"crypto/tls"
	"encoding/json"
	"fmt"
	"net/http"
	"strings"
	"time"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	"gitlab.senseauto.com/beacon/app/common-go/client"
	"gitlab.senseauto.com/beacon/app/common-go/lib/genid"
	"gitlab.senseauto.com/beacon/app/common-go/lib/redlock"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	roadcase_gen_api "gitlab.senseauto.com/beacon/app/proto/api/roadcase-gen-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/service/helper"
	corev1 "k8s.io/api/core/v1"
	v1 "k8s.io/apimachinery/pkg/apis/meta/v1"
)

type ExecutionMode int

const (
	Unknown    ExecutionMode = iota
	Sequential               = 1
	Parallel                 = 2
)

const (
	defaultEngineWrapperName = "sim-engine-wrapper"
	defaultGRPCAddress       = "localhost:34567"
)

type _simulationEngineJobManager struct {
	*_baseService

	simModelDomainsMap map[uint64]string
	jobNodeSelector    map[string]string

	mode               ExecutionMode
	maxTaskInParallel  int
	engineWrapperImage string
	externalEngineHost string
	externalModelHost  string
	caseWorkerPool     *Pool
}

func newSimulationEngineJobManager(ctx context.Context, config SimulationTaskConfig) *_simulationEngineJobManager {
	logger := cmlog.Extract(ctx)

	srv := &_simulationEngineJobManager{
		_baseService:       newBase(ctx),
		mode:               ExecutionMode(config.ExecutionMode),
		maxTaskInParallel:  config.MaxTaskInParallel,
		engineWrapperImage: config.EngineWrapperImage,
		externalEngineHost: config.ExternalEngineHost,
		externalModelHost:  config.ExternalModelHost,
		caseWorkerPool:     NewPool(config.WorkerpoolSize), // TODO: Because of the limited GPU resource, it can't run the simulation job in this way.
	}

	if len(config.JobNodeSelector) != 0 {
		srv.jobNodeSelector = make(map[string]string)

		for _, kv := range config.JobNodeSelector {
			fields := strings.SplitN(kv, "/", 2)
			srv.jobNodeSelector[fields[0]] = fields[1]
		}
	}

	domainMap, err := srv.buildSimModelDomainsMap(ctx)
	if err != nil {
		logger.Panic(err)
	}

	srv.simModelDomainsMap = domainMap

	logger.Infof("[SimulationEngineJobManager] run mode: %s", srv.mode)

	return srv
}

func (s *_simulationEngineJobManager) run(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	logger.Info("[SimulationEngineJobManager] start ...")
	//  monitor the `simulation_task` table to fetch the task which ready to be launched.
	go s.loopReadySimulationTask(ctx)

	// retrieve the ready road-test task and start to call the `roadcase_gen_service` to generate road cases.
	go s.loopRoadTaskToGenerateRoadCase(ctx)

	// fetch the road simulation task which has been in `TaskEvalWaiting` status to sync the cases from `roadcase_gen_service`.
	go s.syncRoadCases(ctx)

	// get the unperformed case from the `simulation_task_result` table and launch the simulation engine job to run the case.
	go s.launchJobToPerformSimulation(ctx)

	// check all the running simulation tasks, if all the case in the task have been finished, then the task status will be setas `TaskFinished`.
	go s.checkSimulationTasks(ctx)
}

//nolint:funlen
func (s *_simulationEngineJobManager) syncRoadCases(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	logger.Info("[syncRoadCases-worker] start ...")

	t := time.NewTicker(30 * time.Second)
	defer t.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-t.C:
		}

		evalWaitingStatus := int32(TaskEvalWaiting)
		roadTaskType := int32(TaskTypeRoadTest)

		mutex := redlock.NewMutex(constant.SimulationTaskSyncRoadCaseLockID)

		if err := mutex.Lock(); err != nil {
			logger.Warnf("[syncRoadCases] redlock.NewMutex exec err: %v", err)

			continue
		}

		cancelCurProcess := func(err error) {
			if err != nil {
				logger.Warnf("[syncRoadCases] the current process will be canceled, err: %v", err)
			}

			mutex.Unlock() //nolint:errcheck
		}

		approvalPass := int32(ApprovalPass)

		readyRoadTasks, err := s.taskModel.FindSimulationTasksWithCaseGenJob(ctx, model.FindSimulationTaskFilter{
			TaskStatus:     &auth_filter.Int32Field{Eq: &evalWaitingStatus},
			ApprovalStatus: &auth_filter.Int32Field{Eq: &approvalPass},
			TaskType:       &auth_filter.Int32Field{Eq: &roadTaskType},
		})
		if err != nil {
			cancelCurProcess(err)

			continue
		}

		if len(readyRoadTasks) == 0 {
			logger.Info("[syncRoadCases] no ready road tasks")
			cancelCurProcess(nil)

			continue
		}

		for _, t := range readyRoadTasks {
			ret, err := helper.GetCaseGenJob(ctx, &roadcase_gen_api.GetCaseGenJobRequest{
				Id: t.CaseGenJobID,
			})
			if err != nil {
				cancelCurProcess(err)
				break
			}

			task := t.SimulationTask

			var caseResults []*dao.CaseResult
			if ret.GetJobStatus() == roadcase_gen_api.JobStatus_SUCCESS {
				// sync case detail into the table `simulation_case_result`
				caseResults, err = s.mappingRoadCasesToCaseResults(&task, ret.GetCases())
				if err != nil {
					cancelCurProcess(err)
					break
				}

				task.TaskStatus = int32(TaskRunning)
			}

			// FIXME: it run as a safe guard to make sure the road task marked as the `TaskCaseGenerationFailed` if it fails to generate roadcases.
			if ret.GetJobStatus() == roadcase_gen_api.JobStatus_FAILED {
				task.TaskStatus = int32(TaskCaseGenerationFailed)
			}

			task.UpdatedAt = time.Now().UnixMilli()
			task.IsAnalysized = int32(1)

			var sumTimeCost, sumMileage float64

			for _, c := range ret.GetCases() {
				sumTimeCost += c.GetDuration()
				sumMileage += c.GetMileage()
			}

			task.PredictTimeCost = sumTimeCost
			task.PredictMileage = sumMileage

			if _, err := client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
				if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{&task}); err != nil {
					return nil, err
				}

				if err := s.caseResultModel.UpdateCaseResults(ctx, caseResults); err != nil {
					return nil, err
				}

				return nil, nil
			}); err != nil {
				cancelCurProcess(err)
				break
			}
		}

		cancelCurProcess(nil)
	}
}

func (s *_simulationEngineJobManager) checkSimulationTasks(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	logger.Info("[checkSimulationTasks-worker] start ...")

	t := time.NewTicker(30 * time.Second)
	defer t.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-t.C:
		}

		tasks, err := s.findRunningSimulationTasks(ctx)
		if err != nil {
			logger.Errorf("[checkSimulationTasks] failed to get all running task, err: %v", err)

			continue
		}

		logger.Infof("[checkSimulationTasks] total running tasks: %d", len(tasks))

		for _, t := range tasks {
			ok, err := s.ensureAllCasesFinishedAssociatedWithTaskID(ctx, t.ID)
			if err != nil {
				logger.Errorf("[checkSimulationTasks] failed to ensure all the cases associated with task id finished, err: %v", err)

				continue
			}

			if !ok {
				continue
			}

			logger.Infof("[checkSimulationTasks] all the cases in the task:%d have been finished", t.ID)

			if err := s.changeSimulationTaskStatusFromRunningToFinished(ctx, t.ID); err != nil {
				logger.Errorf("[checkSimulationTasks] failed to change simulation task status, err: %v", err)
			}
		}
	}
}

// loopReadySimulationTask is used to launch the simulation tasks at most `maxTaskInParallel`.
func (s *_simulationEngineJobManager) loopReadySimulationTask(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	logger.Info("[loopReadySimulationTask-worker] start ...")

	t := time.NewTicker(30 * time.Second)
	defer t.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-t.C:
		}

		mutex := redlock.NewMutex(constant.SimulationTaskLockID)

		if err := mutex.Lock(); err != nil {
			logger.Warnf("[loopReadySimulationTask] redlock.NewMutex exec error: %v", err)

			continue
		}

		cancelCurProcess := func(err error) {
			if err != nil {
				logger.Warnf("[loopReadySimulationTask] the current process will be canceled, err: %v", err)
			}

			mutex.Unlock() //nolint:errcheck
		}

		runningStatus := int32(TaskRunning)

		totalRunningTask, err := s.taskModel.CountSimulationTasks(ctx, model.FindSimulationTaskFilter{
			TaskStatus: &auth_filter.Int32Field{Eq: &runningStatus},
		})
		if err != nil {
			cancelCurProcess(err)

			continue
		}

		logger.Infof("[loopReadySimulationTask] current running task: %d", totalRunningTask)

		if totalRunningTask >= int64(s.maxTaskInParallel) {
			cancelCurProcess(nil)

			continue
		}

		now := time.Now().UnixMilli()
		initStatus := int32(TaskInit)
		approvalPass := int32(ApprovalPass)

		readyTasks, err := s.taskModel.FindSimulationTasks(ctx, model.FindSimulationTaskFilter{
			StartTime:      &auth_filter.Int64Field{Lte: &now},
			ApprovalStatus: &auth_filter.Int32Field{Eq: &approvalPass},
			TaskStatus:     &auth_filter.Int32Field{Eq: &initStatus},
			Limit:          int32(s.maxTaskInParallel - int(totalRunningTask)),
		})
		if err != nil {
			cancelCurProcess(err)

			continue
		}

		if len(readyTasks) == 0 {
			cancelCurProcess(nil)

			continue
		}

		for i := range readyTasks {
			if readyTasks[i].TaskType == int32(TaskTypeScenarioTest) {
				readyTasks[i].TaskStatus = int32(TaskRunning)
			}

			if readyTasks[i].TaskType == int32(TaskTypeRoadTest) {
				readyTasks[i].TaskStatus = int32(TaskCaseGenerating)
			}

			readyTasks[i].UpdatedAt = now
		}

		err = s.taskModel.UpdateSimulationTasks(ctx, readyTasks)

		cancelCurProcess(err)
	}
}

// TODO:
func (s *_simulationEngineJobManager) loopRoadTaskToGenerateRoadCase(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	logger.Info("[loopRoadTaskToGenerateRoadCase-worker] start ...")

	t := time.NewTicker(20 * time.Second)
	defer t.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-t.C:
		}

		mutex := redlock.NewMutex(constant.SimulationTaskRoadCaseGenerationLockID)

		if err := mutex.Lock(); err != nil {
			logger.Warnf("[loopRoadTaskToGenerateRoadCase] redlock.NewMutex exec error: %v", err)

			continue
		}

		cancelCurProcess := func(err error) {
			if err != nil {
				logger.Warnf("[loopRoadTaskToGenerateRoadCase] the current process will be canceled, err: %v", err)
			}

			mutex.Unlock() //nolint:errcheck
		}

		caseGeneratingStatus := int32(TaskCaseGenerating)

		caseGeneratingTasks, err := s.taskModel.FindSimulationTasks(ctx, model.FindSimulationTaskFilter{
			TaskStatus: &auth_filter.Int32Field{Eq: &caseGeneratingStatus},
			Limit:      10, // TODO
		})
		if err != nil {
			logger.Errorf("[loopRoadTaskToGenerateRoadCase] failed to find road task, err: %v", err)
			continue
		}

		if len(caseGeneratingTasks) == 0 {
			continue
		}

		now := time.Now().UnixMilli()

		for i, t := range caseGeneratingTasks {
			// call `CreateCaseGenJob` to generate road case
			jobReply, err := helper.CreateCaseGenJob(ctx, &roadcase_gen_api.CreateCaseGenJobRequest{
				StartTime: uint64(t.CaseStartTime),
				EndTime:   uint64(t.CaseEndTime),
				// MinDistance: t.,
				Area: t.Area,
			})
			if err != nil {
				logger.Errorf("[loopRoadTaskToGenerateRoadCase] failed to create case gen job, err: %v", err)
				continue
			}

			id, err := genid.NextID()
			if err != nil {
				continue
			}

			roadCaseGenJob := &dao.RoadSimCaseGenJob{
				ID:           id,
				TaskID:       t.ID,
				CaseGenJobID: jobReply.GetId(),
				Status:       int32(0),
				CreatedAt:    now,
				UpdatedAt:    now,
			}

			caseGeneratingTasks[i].TaskStatus = int32(TaskEvalWaiting)
			caseGeneratingTasks[i].UpdatedAt = time.Now().UnixMilli()

			if _, err := client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
				if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{caseGeneratingTasks[i]}); err != nil {
					return nil, err
				}

				if err := s.roadCaseGenModel.InsertRoadSimCaseGenJobs(ctx, []*dao.RoadSimCaseGenJob{roadCaseGenJob}); err != nil {
					return nil, err
				}

				return nil, nil
			}); err != nil {
				continue
			}
		}

		cancelCurProcess(nil)
	}
}

func (s *_simulationEngineJobManager) launchJobToPerformSimulation(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	logger.Info("[launchJobToPerformSimulation-worker] start ...")

	t := time.NewTicker(20 * time.Second)
	defer t.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-t.C:
		}

		if err := s.executeSimulationCasePeridically(ctx); err != nil {
			logger.Errorf("failed to execute case peridically, err: %v", err)
		}
	}
}

func (s *_simulationEngineJobManager) executeSimulationCasePeridically(ctx context.Context) error {
	logger := cmlog.Extract(ctx)

	curTotalRunningJobCase, err := s.jobModel.CountSimulationJobs(ctx, model.FindSimulationJobFilter{
		Status: &auth_filter.Int32Field{In: &[]int32{int32(JobNotStarted), int32(JobRunning)}},
	})
	if err != nil {
		return err
	}

	// Limit the total number of running job to `maxTaskInParallel+1`.
	if curTotalRunningJobCase > int64(s.maxTaskInParallel) {
		logger.Warn("the total number of running job has reached to the max limit")

		return nil
	}

	task, err := s.getRunningSimulationTask(ctx)
	if err != nil {
		return err
	}

	if task == nil {
		return nil
	}

	// FIXME: To avoid fetching the same simulation task at next loop by updating the `updated_at` field.
	task.UpdatedAt = time.Now().UnixMilli()
	if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{task}); err != nil {
		return err
	}

	if task.TaskType == int32(TaskTypeRoadTest) {
		return s.launchRoadCases(ctx, task)
	}

	return s.launchScenarioCase(ctx, task)
}

func (s *_simulationEngineJobManager) launchScenarioCase(ctx context.Context, t *dao.SimulationTask) error {
	logger := cmlog.Extract(ctx)

	mutex := redlock.NewMutex(buildSimulationTaskCaseLockID(t.ID))
	if err := mutex.Lock(); err != nil {
		logger.Warnf("[launchScenarioCase] redlock(%s) exec error: %v", buildSimulationTaskCaseLockID(t.ID), err)

		return err
	}

	cancelCaseProcess := func(err error) {
		if err != nil {
			logger.Warnf("[launchScenarioCase] cancel case simulation process, err: %v", err)
		}

		mutex.Unlock() //nolint:errcheck
	}

	// TODO: the GPU resource on the vehicle model cluster side is fairly limited.
	readyCases, err := s.findReadyCasesByTaskID(ctx, t.ID, TaskType(t.TaskType), constant.MaxCaseLimit)
	if err != nil {
		cancelCaseProcess(err)

		return err
	}

	if len(readyCases) == 0 {
		cancelCaseProcess(nil)

		return nil
	}

	if err := s.updateScenarioSimulationJobsAndCaseResults(ctx, readyCases); err != nil {
		cancelCaseProcess(err)

		return err
	}

	_, _ = mutex.Unlock()

	taskStyle := s.convertTaskStyleToProto(TaskStyle(t.TaskStyle)).String()
	for _, c := range readyCases {
		if err := s.runScenarioCase(ctx, taskStyle, c, s.mode); err != nil {
			logger.Errorf("[launchScenarioCase] failed to run simulation case in %s, err: %v", s.mode, err)
			continue
		}
	}

	return nil
}

func (s *_simulationEngineJobManager) launchRoadCases(ctx context.Context, t *dao.SimulationTask) error {
	logger := cmlog.Extract(ctx)

	mutex := redlock.NewMutex(buildSimulationTaskCaseLockID(t.ID))
	if err := mutex.Lock(); err != nil {
		logger.Warnf("[launchRoadCases] redlock(%s) exec error: %v", buildSimulationTaskCaseLockID(t.ID), err)

		return err
	}

	cancelCaseProcess := func(err error) {
		if err != nil {
			logger.Warnf("[launchRoadCases] cancel case simulation process, err: %v", err)
		}

		mutex.Unlock() //nolint:errcheck
	}

	// TODO: the GPU resource on the vehicle model cluster side is fairly limited.
	readyCases, err := s.findReadyCasesByTaskID(ctx, t.ID, TaskType(t.TaskType), constant.MaxCaseLimit)
	if err != nil {
		cancelCaseProcess(err)

		return err
	}

	if len(readyCases) == 0 {
		cancelCaseProcess(nil)

		return nil
	}

	if err := s.updateRoadSimulationJobAndCaseResults(ctx, readyCases); err != nil {
		cancelCaseProcess(err)

		return err
	}

	_, _ = mutex.Unlock()

	taskStyle := s.convertTaskStyleToProto(TaskStyle(t.TaskStyle)).String()

	return s.runRoadCases(ctx, taskStyle, readyCases)
}

func (s *_simulationEngineJobManager) runRoadCases(ctx context.Context, taskStyle string, cs []*dao.CaseResult) error {
	job := convertRoadCasesParamToJobParam(s.engineWrapperImage, s.jobNodeSelector, taskStyle, cs)

	return s.createSimulationJobAndService(ctx, job)
}

func (s *_simulationEngineJobManager) runScenarioCase(ctx context.Context, taskStyle string, c *dao.CaseResult, model ExecutionMode) error {
	job := convertScenarioCaseParamToJobParam(s.engineWrapperImage, s.jobNodeSelector, taskStyle, c)

	switch model {
	case Sequential:
		return s.createSimulationJobAndService(ctx, job)
	case Parallel:
		return s.caseWorkerPool.Schedule(func() {
			_ = s.createSimulationJobAndService(ctx, job)
		})
	default:
	}

	return s.createSimulationJobAndService(ctx, job)
}

//nolint:funlen
func (s *_simulationEngineJobManager) createSimulationJobAndService(ctx context.Context, job *JobParam) error {
	logger := cmlog.Extract(ctx)

	startTime := time.Now()

	defer func() {
		logger.Infof("<createSimulationJobAndService> job: %s time consumed: %d ms", job.Name, time.Since(startTime).Milliseconds())
	}()

	srvName := fmt.Sprintf(constant.SimEngineJobServiceFormat, job.ID)

	var handleError error

	defer func() {
		if handleError != nil {
			logger.Warnf("@@ [createSimulationJobAndService] @@, failed to launch a job for the case: %d, err: %v", job.CaseID, handleError)
			_ = s.k8sClient.DeleteJob(ctx, constant.DefaultNamespace, job.Name)
			_ = s.k8sClient.DeleteService(ctx, constant.DefaultNamespace, srvName)
			_ = s.updateLaunchFailedSimulationJobAndCaseResult(ctx, job.ID, handleError.Error())
		}
	}()

	// The following steps will be executed for launching the simulation case.
	// 1) create a simulation job
	// 2) create cluster-ip type service
	// 3) create a watcher for the job
	// 4) send the notification to the model manager to launch an adaptor
	// 5) record the job as running into the table `simulation_job`

	_, err := s.k8sClient.CreateJob(ctx, constant.DefaultNamespace, job.build())
	if err != nil {
		handleError = err

		return err
	}

	logger.Infof("[1]<createSimulationJobAndService> create job: %s, time consumed: %d ms", job.Name, time.Since(startTime).Milliseconds())

	err = s.k8sClient.CreateService(ctx, constant.DefaultNamespace, ServiceParam{
		ID:        job.ID,
		Name:      srvName,
		Namespace: constant.DefaultNamespace,
		Port:      constant.DefaultServiceExposePort,
	}.build())
	if err != nil {
		handleError = err

		return err
	}

	logger.Infof("[2]<createSimulationJobAndService> create service: %s successfully", srvName)

	w, err := s.k8sClient.WatchPod(ctx, constant.DefaultNamespace, v1.ListOptions{
		LabelSelector: fmt.Sprintf("run=%s", buildJobLabel(job.ID)),
	})
	if err != nil {
		handleError = err

		return err
	}

	finished := make(chan struct{})

	// Once receiving finished signal, the `Stop` method will be called to stop the watch channel.
	go func() {
		<-finished
		w.Stop()
	}()

	defer func() {
		finished <- struct{}{}
	}()

	var podStatus corev1.PodStatus

	func() {
		for {
			select {
			case e, ok := <-w.ResultChan():
				if !ok {
					return
				}

				switch t := e.Object.(type) {
				case *corev1.Pod:
					podStatus = t.Status
				default:
				}

				if podStatus.Phase == corev1.PodRunning {
					return
				}
			case <-time.After(30 * time.Second):
				handleError = fmt.Errorf("[createSimulationJobAndService] run job: %s timeout", job.Name)

				return
			}
		}
	}()

	logger.Infof("[3]<createSimulationJobAndService> create watcher and waiting the job: %s, pod status: %s, time consumed: %d ms", job.Name, podStatus.Phase, time.Since(startTime).Milliseconds())

	if podStatus.Phase != corev1.PodRunning {
		return handleError
	}

	// Before sending a notification to remote model manager service, you should make sure that the engine side is ready for accepting the simulation request.
	err = s.notifyModelManagerToLaunchAdaptor(ctx, job)
	if err != nil {
		handleError = err

		return err
	}

	logger.Infof("[4]<createSimulationJobAndService> send notification to the remote model manager, job: %s, time consumed: %d ms", job.Name, time.Since(startTime).Milliseconds())

	err = s.updateSimulationJobAsRunning(ctx, job.ID, job.TaskID, job.CaseID, int32(JobRunning), "")
	if err != nil {
		handleError = err

		return err
	}

	logger.Infof("[5]<createSimulationJobAndService> record the simulation job as running, job: %s", job.Name)

	return nil
}

func (m ExecutionMode) String() string {
	switch m {
	case Sequential:
		return "sequential"
	case Parallel:
		return "parallel"
	default:
		return "unknown"
	}
}

// ///////////////////////////////////////////////
//
//	Private Methods
//
// ///////////////////////////////////////////////
func (s *_simulationEngineJobManager) notifyModelManagerToLaunchAdaptor(ctx context.Context, j *JobParam) error {
	logger := cmlog.Extract(ctx)

	reqURL, err := s.buildCallbackModelURL(&CallbackParam{
		TaskID:     j.TaskID,
		CaseID:     j.CaseID,
		ModelID:    j.ModelID,
		ScenarioID: j.ID,
	})
	if err != nil {
		return err
	}

	logger.Infof("[notifyModelManagerToLaunchAdaptor] send notification to %s", reqURL)

	// skip tls certificate verification
	http.DefaultTransport.(*http.Transport).TLSClientConfig = &tls.Config{InsecureSkipVerify: true} //nolint:gosec

	resp, err := http.Get(reqURL) //nolint:gosec,noctx
	if err != nil {
		return err
	}

	resp.Body.Close()

	return nil
}

func (s *_simulationEngineJobManager) buildCallbackModelURL(params *CallbackParam) (string, error) {
	modelDomain, ok := s.simModelDomainsMap[params.ModelID]

	// TODO: if not exist, use the config specified by `externalModelHost` instead.
	if !ok {
		modelDomain = s.externalModelHost
	}

	return fmt.Sprintf("%s/vehicle-model-service/v1/launch-model?sim_host=%s&task_id=%d&case_id=%d&model_id=%d&scenario_id=%d",
		modelDomain,
		s.externalEngineHost,
		params.TaskID,
		params.CaseID,
		params.ModelID,
		params.ScenarioID,
	), nil
}

func (s *_simulationEngineJobManager) mappingRoadCasesToCaseResults(t *dao.SimulationTask, cs []*roadcase_gen_api.Case) ([]*dao.CaseResult, error) {
	ret := make([]*dao.CaseResult, 0, len(cs))

	for _, c := range cs {
		caseResult, err := s.mappingRoadCaseToCaseResult(t, c)
		if err != nil {
			return nil, err
		}

		ret = append(ret, caseResult)
	}

	return ret, nil
}

func (s *_simulationEngineJobManager) mappingRoadCaseToCaseResult(t *dao.SimulationTask, c *roadcase_gen_api.Case) (*dao.CaseResult, error) {
	id, err := genid.NextID()
	if err != nil {
		return nil, err
	}

	var isTransitive int32
	if c.GetTransitive() {
		isTransitive = 1
	}

	caseTags := []CaseTag{
		{Name: c.GetCross().GetCrossType().String()},
	}

	ctData, _ := json.Marshal(caseTags)
	now := time.Now().UnixMilli()

	caseResult := &dao.CaseResult{
		ID:               id,
		ModelID:          t.ModelID,
		TaskID:           t.ID,
		CaseSeqNo:        int32(c.GetSeqNo()),
		IsTransitiveCase: isTransitive,
		CaseID:           c.GetId(),
		CaseName:         c.GetTag(), // TODO: use the tag as the case name currently.
		CaseTags:         ctData,
		CasePath:         c.GetS3CasePath(),
		CrossID:          c.GetCross().GetCrossNo(),
		CrossName:        c.GetCross().GetCrossName(),
		CrossType:        int32(c.GetCross().GetCrossType()),
		Count:            1, // reserved
		PreCaseDistance:  c.GetMileage(),
		PreCaseTime:      c.GetDuration(),
		Status:           int32(CaseNotStarted),
		TenantID:         t.TenantID,
		CreatedAt:        now,
		CreatedBy:        99,
		UpdatedAt:        now,
		UpdatedBy:        99,
	}

	return caseResult, nil
}
