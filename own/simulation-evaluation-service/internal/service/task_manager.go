package service

import (
	"context"
	"encoding/json"
	"time"

	"gitlab.senseauto.com/beacon/app/common-go/client"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	"gitlab.senseauto.com/beacon/app/common-go/lib/redlock"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/proto/api/common"
	simcase_business_api "gitlab.senseauto.com/beacon/app/proto/api/simcase-business-service/v1"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/service/helper"
)

type SimulationTaskConfig struct {
	ExecutionMode      int      `mapstructure:"execution_mode"`
	JobNodeSelector    []string `mapstructure:"job_node_selector"`
	WorkerpoolSize     int      `mapstructure:"worker_pool_size"`
	MaxTaskInParallel  int      `mapstructure:"max_task_in_parallel"`
	JobExpiration      int      `mapstructure:"job_expiration"`
	EngineWrapperImage string   `mapstructure:"engine_wrapper_image"`
	ExternalEngineHost string   `mapstructure:"engine_host"`
	ExternalModelHost  string   `mapstructure:"model_host"`
}

type _simulationTaskManagerService struct {
	sim_eval_api.UnimplementedSimuEvalServiceServer
	*_baseService
	recycler *_resourceRecycler
	config   SimulationTaskConfig

	syncTaskCh   chan *dao.SimulationTask
	deleteTaskCh chan *dao.SimulationTask

	jobManager *_simulationEngineJobManager
}

func NewSimulationTaskManager(ctx context.Context) sim_eval_api.SimuEvalServiceServer {
	logger := cmlog.Extract(ctx)

	var simTaskConfig SimulationTaskConfig

	if err := cmconfig.Global().UnmarshalKey(constant.CfgSimulationManager, &simTaskConfig); err != nil {
		logger.Panic(err)
	}

	srv := &_simulationTaskManagerService{
		_baseService: newBase(ctx),
		recycler:     newResourceRecycler(ctx),
		config:       simTaskConfig,
		jobManager:   newSimulationEngineJobManager(ctx, simTaskConfig),
		syncTaskCh:   make(chan *dao.SimulationTask, constant.DefaultTaskChannelSize),
		deleteTaskCh: make(chan *dao.SimulationTask, constant.DefaultTaskChannelSize),
	}

	srv.run(ctx)

	logger.Infof("simulation manager config: %+v", simTaskConfig)

	return srv
}

func (s *_simulationTaskManagerService) run(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	defer func() {
		if err := recover(); err != nil {
			logger.Errorf("[SimulationTaskManagerService] recover err: %v", err)
		}
	}()

	s.jobManager.run(ctx)
	s.recycler.run(ctx)

	// Sync the time cost of the scenario simulation task from the `sim_case_business` service, via sending the request with the `case_group_ids` parameter
	go s.syncScenarioCaseAndTaskPrediction(ctx)

	// Delete the object storage resource used by the simulation task.
	go s.releaseOssResource(ctx)

	// TODO:Run as a guarder to clean the job resources which have not been released automatically when the simulation process has finished.
	go s.loopCleanExpiredJobResource(ctx)

	// Make sure that the road simulation task is evaluated in time cost and mileage.
	go s.loopMonitorUnPredictedScenarioTask(ctx)
}

func (s *_simulationTaskManagerService) releaseOssResource(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	logger.Info("[releaseOssResource-worker] start ...")

	for {
		select {
		case <-ctx.Done():
			return
		case t, ok := <-s.deleteTaskCh:
			if !ok {
				return
			}

			if t.LogPath != "" {
				_ = deleteOssResource(ctx, t.LogPath)
			}

			caseResults, err := s.findCaseResultsByTaskID(ctx, t.ID)
			if err != nil {
				logger.Warnf("[releaseOssResource] failed to find the case results of the task(%d), err: %v", t.ID, err)
				continue
			}

			if err := s.releaseCaseResultResources(ctx, caseResults); err != nil {
				logger.Warnf("[releaseOssResource] failed to release resources used by the case results, err: %v", err)
			}
		}
	}
}

func (s *_simulationTaskManagerService) loopCleanExpiredJobResource(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	t := time.NewTicker(1 * time.Minute)
	defer t.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-t.C:
		}

		if err := s.cleanExpiredJobResource(ctx, time.Duration(s.config.JobExpiration)*time.Minute); err != nil {
			logger.Errorf("failed to clean up job resource which has expired, err: %v", err)
		}
	}
}

func (s *_simulationTaskManagerService) loopMonitorUnPredictedScenarioTask(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	t := time.NewTicker(1 * time.Minute)
	defer t.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-t.C:
		}

		if err := s.findAndUpdateUnpredictedScenarioTasks(ctx); err != nil {
			logger.Errorf("[loopMonitorUnPredictedScenarioTask] failed to find the unpredicted tasks and update them with time cost and mileage, err: %v", err)
		}
	}
}

func (s *_simulationTaskManagerService) syncScenarioCaseAndTaskPrediction(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	logger.Info("[syncScenarioCaseAndTaskPrediction-worker] start ...")

	for {
		select {
		case <-ctx.Done():
			return
		case t, ok := <-s.syncTaskCh:
			if !ok {
				return
			}

			err := s.syncScenarioCaseAndCalculateTaskTimeCost(ctx, t)
			if err != nil {
				logger.Errorf("[syncTaskPrediction] failed to the time cost of evaluate simulation task, err: %v", err)
				continue
			}
		}
	}
}

// TODO: how to distinguish the scenario simulation job and the road simulation job?
// the difference between of them is as the following:
// 1) the road simulation task is launched as one job with the parameter `CASE_LIST` of all the cases generated from the `roadcase_gen_service`;
// 2) the scenario simulation task is launched as multiple jobs which are passed with both the parameter `TASK_ID` and `CASE_ID` separately.
func (s *_simulationTaskManagerService) cleanExpiredJobResource(ctx context.Context, timeout time.Duration) error {
	logger := cmlog.Extract(ctx)

	mutex := redlock.NewMutex(constant.SimulationJobLockID)
	if err := mutex.Lock(); err != nil {
		logger.Warnf("redlock(%s) exec error: %v", constant.SimulationJobLockID, err)

		return err
	}

	cancelJobProcess := func(err error) {
		if err != nil {
			logger.Warnf("cancel simulation job clean process, err: %v", err)
		}

		mutex.Unlock() //nolint:errcheck
	}

	logger.Infof("[cleanExpiredJobResource] timeout: %fm", timeout.Minutes())

	jobs, err := s.findExpiredJobs(ctx, timeout)
	if err != nil {
		cancelJobProcess(err)

		return err
	}

	if len(jobs) == 0 {
		cancelJobProcess(nil)

		return nil
	}

	logger.Infof("[cleanExpiredJobResource] total %d job's resource will be cleaned", len(jobs))

	scenarioJobs := make([]*dao.SimulationJob, 0, len(jobs))
	roadJobs := make([]*dao.SimulationJob, 0, len(jobs))

	scenarioJobIDs := make([]uint64, 0, len(jobs))
	roadJobIDs := make([]uint64, 0, len(jobs))

	for _, j := range jobs {
		if j.ID != j.TaskID {
			scenarioJobs = append(scenarioJobs, j)
			scenarioJobIDs = append(scenarioJobIDs, j.ID)
		} else {
			roadJobs = append(roadJobs, j)
			roadJobIDs = append(roadJobIDs, j.ID)
		}
	}

	if len(scenarioJobs) > 0 {
		if err := s.cleanScenarioJobResource(ctx, scenarioJobs, scenarioJobIDs); err != nil {
			cancelJobProcess(err)

			return err
		}
	}

	if len(roadJobs) > 0 {
		if err := s.cleanRoadJobResource(ctx, roadJobs, roadJobIDs); err != nil {
			cancelJobProcess(err)

			return err
		}
	}

	cancelJobProcess(nil)

	return nil
}

func (s *_simulationTaskManagerService) cleanScenarioJobResource(ctx context.Context, jobs []*dao.SimulationJob, jobIDs []uint64) error {
	logger := cmlog.Extract(ctx)

	if err := s.deleteJobResources(ctx, jobs); err != nil {
		logger.Errorf("[cleanScenarioJobResource] failed to delete job resource, err: %v", err)
	}

	if err := s.cleanExpiredScenarioSimulationJobsAndCaseResults(ctx, jobs, jobIDs); err != nil {
		logger.Errorf("[cleanScenarioJobResource] failed to mark jobs and case results as deleted, err: %v", err)
	}

	return nil
}

func (s *_simulationTaskManagerService) cleanRoadJobResource(ctx context.Context, jobs []*dao.SimulationJob, taskIDs []uint64) error {
	logger := cmlog.Extract(ctx)

	if err := s.deleteJobResources(ctx, jobs); err != nil {
		logger.Errorf("[cleanRoadJobResource] failed to delete job resource, err: %v", err)
	}

	if err := s.cleanExpiredRoadSimulationJobsAndCaseResults(ctx, jobs, taskIDs); err != nil {
		logger.Errorf("[cleanRoadJobResource] failed to mark jobs and case results as deleted, err: %v", err)
	}

	return nil
}

func (s *_simulationTaskManagerService) findAndUpdateUnpredictedScenarioTasks(ctx context.Context) error {
	logger := cmlog.Extract(ctx)

	mutex := redlock.NewMutex(constant.SimulationTaskPredictionLockerID)
	if err := mutex.Lock(); err != nil {
		logger.Warnf("[findAndUpdateUnpredictedScenarioTasks] exec error: %v", err)

		return err
	}

	cancelUnpredictedTaskProcess := func(err error) {
		if err != nil {
			logger.Infof("[findAndUpdateUnpredictedScenarioTasks] cancel unpredicted task process, err: %v", err)
		}

		mutex.Unlock() //nolint:errcheck
	}

	tasks, err := s.findUnPredictedScenarioTask(ctx)
	if err != nil {
		cancelUnpredictedTaskProcess(err)

		return err
	}

	if len(tasks) == 0 {
		cancelUnpredictedTaskProcess(nil)

		return nil
	}

	// TODO: the below code should be refactored to be implemented in a db transaction.
	for i := range tasks {
		if err := s.syncScenarioCaseAndCalculateTaskTimeCost(ctx, tasks[i]); err != nil {
			cancelUnpredictedTaskProcess(err)

			return err
		}
	}

	return nil
}

func (s *_simulationTaskManagerService) syncScenarioCaseAndCalculateTaskTimeCost(ctx context.Context, t *dao.SimulationTask) error {
	caseGroupIDs := []uint64{}
	if err := json.Unmarshal(t.CaseGroupIDs, &caseGroupIDs); err != nil {
		return err
	}

	var (
		sumTimeCost float64
		sumMileage  float64
	)

	for _, cID := range caseGroupIDs {
		res, err := helper.GetCaseGroup(ctx, &simcase_business_api.GetCaseGroupRequest{
			Id: cID,
		})
		if err != nil {
			return err
		}

		sumTimeCost += res.GetItem().GetDuration()
		sumMileage += res.GetItem().GetMileage()
	}

	var totalCaseCount int32

	// 1) get the total number of cases in the case_group_ids set
	reply, err := helper.GetCasesByCaseGroupIDs(ctx, &simcase_business_api.ListCasesRequest{
		Opts: &simcase_business_api.ListCasesRequest_QueryOptions{
			CaseGroupIds: caseGroupIDs,
			GroupFilter:  simcase_business_api.ListCasesRequest_TYPE_SELECTED,
		},
		Page: &common.Page{
			Offset: 0,
			Limit:  constant.MaxPageLimit,
		},
	})
	if err != nil {
		return err
	}

	ret := make([]*dao.CaseResult, 0, reply.GetPage().GetTotal())

	// 2) retrieve all the cases in the simulation task associated with `case_group_ids`
	var curOffset, times int32
Loop:
	for {
		reply, err := helper.GetCasesByCaseGroupIDs(ctx, &simcase_business_api.ListCasesRequest{
			Opts: &simcase_business_api.ListCasesRequest_QueryOptions{
				CaseGroupIds: caseGroupIDs,
				GroupFilter:  simcase_business_api.ListCasesRequest_TYPE_SELECTED,
			},
			Page: &common.Page{
				Offset: curOffset,
				Limit:  constant.MaxPageLimit,
			},
		})
		if err != nil {
			return err
		}

		for _, c := range reply.GetItems() {
			caseResult, err := s.mappingCaseResultFromSimcaseBusiness(t.ID, t.TenantID, t.ModelID, c)
			if err != nil {
				return err
			}

			ret = append(ret, caseResult)
		}

		times++
		curOffset = constant.MaxPageLimit * times
		totalCaseCount = reply.GetPage().GetTotal()

		if curOffset >= reply.GetPage().GetTotal() {
			break Loop
		}
	}

	t.TotalCaseCount = totalCaseCount
	t.PredictTimeCost = sumTimeCost
	t.PredictMileage = sumMileage
	t.UpdatedAt = time.Now().UnixMilli()
	t.IsAnalysized = 1

	if _, err = client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		if err := s.caseResultModel.InsertCaseResults(ctx, ret); err != nil {
			return nil, err
		}

		if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{t}); err != nil {
			return nil, err
		}

		return nil, nil
	}); err != nil {
		return err
	}

	return nil
}
