package service

import (
	"context"
	"encoding/json"
	"time"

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
	JobNodeSelector    []string `mapstructure:"job_node_selector"`
	ExecutionMode      int      `mapstructure:"execution_mode"`
	WorkerpoolSize     int      `mapstructure:"worker_pool_size"`
	MaxTaskInParallel  int      `mapstructure:"max_task_in_parallel"`
	JobExpiration      int      `mapstructure:"job_expiration"`
	EngineWSImage      string   `mapstructure:"engine_ws_image"`
	EngineImage        string   `mapstructure:"engine_image"`
	ExternalEngineHost string   `mapstructure:"engine_host"`
	ExternalModelHost  string   `mapstructure:"model_host"`
}

type _simulationTaskManagerService struct {
	sim_eval_api.UnimplementedSimuEvalServiceServer
	*_baseService
	config SimulationTaskConfig

	taskCh     chan *dao.SimulationTask
	jobManager *_simulationEngineJobManager
}

func NewSimulationTaskManager(ctx context.Context) sim_eval_api.SimuEvalServiceServer {
	logger := cmlog.Extract(ctx)

	var simTaskConfig SimulationTaskConfig

	if err := cmconfig.Global().UnmarshalKey(constant.CfgSimulationManager, &simTaskConfig); err != nil {
		logger.Panic(err)
	}

	logger.Infof("simulation manager config: %+v", simTaskConfig)

	srv := &_simulationTaskManagerService{
		_baseService: newBase(ctx),
		config:       simTaskConfig,
		jobManager:   newSimulationEngineJobManager(ctx, simTaskConfig),
		taskCh:       make(chan *dao.SimulationTask, constant.DefaultTaskChannelSize),
	}

	srv.run(ctx)

	return srv
}

func (s *_simulationTaskManagerService) run(ctx context.Context) {
	s.jobManager.run(ctx)

	// Sync the time cost of the simulation task from the `sim_case_business` service, via sending the request with the `case_group_ids` parameter
	go s.syncCaseAndTaskPrediction(ctx)

	// Run as a guarder to clean the job resources which have not been released automatically when the simulation processes are terminated.
	go s.loopCleanExpiredJobResource(ctx)

	// Make sure that the simulation task is evaluated in time cost and mileage.
	go s.loopMonitorUnPredictedTask(ctx)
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

func (s *_simulationTaskManagerService) loopMonitorUnPredictedTask(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	t := time.NewTicker(1 * time.Minute)
	defer t.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-t.C:
		}

		if err := s.findAndUpdateUnpredictedTasks(ctx); err != nil {
			logger.Errorf("failed to find the unpredicted tasks and update them with time cost and mileage, err: %v", err)
		}
	}
}

func (s *_simulationTaskManagerService) syncCaseAndTaskPrediction(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	for {
		select {
		case <-ctx.Done():
			return
		case t, ok := <-s.taskCh:
			if !ok {
				return
			}

			task, err := s.syncCaseAndCalculateTaskTimeCost(ctx, t)
			if err != nil {
				logger.Errorf("[syncTaskPrediction] failed to the time cost of evaluate simulation task, err: %v", err)
				continue
			}

			if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{task}); err != nil {
				logger.Errorf("[syncTaskPrediction] failed to update simulation task, err: %v", err)
			}
		}
	}
}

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
		logger.Info("[cleanExpiredJobResource] no expired job")

		return nil
	}

	logger.Infof("[cleanExpiredJobResource] total %d job's resource will be cleaned", len(jobs))

	jobIDs := make([]uint64, 0, len(jobs))

	for _, j := range jobs {
		jobIDs = append(jobIDs, j.ID)

		if err := s.deleteJobResource(ctx, j); err != nil {
			logger.Errorf("[cleanExpiredJobResource] failed to delete job: %s resource, err: %v", j.JobName, err)
		}
	}

	if err := s.cleanExpiredSimulationJobsAndCaseResults(ctx, jobs, jobIDs); err != nil {
		logger.Errorf("[cleanExpiredJobResource] failed to clean expired jobs and case results, err: %v", err)
	}

	cancelJobProcess(nil)

	return nil
}

func (s *_simulationTaskManagerService) findAndUpdateUnpredictedTasks(ctx context.Context) error {
	logger := cmlog.Extract(ctx)

	mutex := redlock.NewMutex(constant.SimulationTaskPredictionLockerID)
	if err := mutex.Lock(); err != nil {
		logger.Warnf("redlock(%s) exec error: %v", constant.SimulationTaskPredictionLockerID, err)

		return err
	}

	cancelUnpredictedTaskProcess := func(err error) {
		if err != nil {
			logger.Infof("cancel unpredicted task process, err: %v", err)
		}

		mutex.Unlock() //nolint:errcheck
	}

	tasks, err := s.findUnPredictedTask(ctx)
	if err != nil {
		cancelUnpredictedTaskProcess(err)

		return err
	}

	if len(tasks) == 0 {
		cancelUnpredictedTaskProcess(nil)

		return nil
	}

	evalTasks := make([]*dao.SimulationTask, 0, len(tasks))

	for i := range tasks {
		ret, err := s.syncCaseAndCalculateTaskTimeCost(ctx, tasks[i])
		if err != nil {
			cancelUnpredictedTaskProcess(err)

			return err
		}

		evalTasks = append(evalTasks, ret)
	}

	if err := s.taskModel.UpdateSimulationTasks(ctx, evalTasks); err != nil {
		cancelUnpredictedTaskProcess(err)

		return err
	}

	return nil
}

func (s *_simulationTaskManagerService) syncCaseAndCalculateTaskTimeCost(ctx context.Context, t *dao.SimulationTask) (*dao.SimulationTask, error) {
	caseGroupIDs := []uint64{}
	if err := json.Unmarshal(t.CaseGroupIDs, &caseGroupIDs); err != nil {
		return nil, err
	}

	var sumTimeCost float64

	for _, cID := range caseGroupIDs {
		res, err := helper.GetCaseGroup(ctx, &simcase_business_api.GetCaseGroupRequest{
			Id: cID,
		})
		if err != nil {
			return nil, err
		}

		sumTimeCost += res.GetItem().GetDuration()
	}

	var totalCaseCount int32

	// 1) retrieve all the cases in the simulation task associated with `case_group_ids`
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
			return nil, err
		}

		ret := make([]*dao.CaseResult, 0, len(reply.GetItems()))
		for _, c := range reply.GetItems() {
			caseResult, err := s.mappingCaseResultFromSimcaseBusiness(t.ID, t.TenantID, t.ModelID, c)
			if err != nil {
				return nil, err
			}

			ret = append(ret, caseResult)
		}

		// 2) record the relationship of the case information and the simulation task into the table `simulation_case_result`
		if err := s.caseResultModel.InsertCaseResults(ctx, ret); err != nil {
			return nil, err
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
	t.UpdatedAt = time.Now().UnixMilli()
	t.IsAnalysized = 1

	return t, nil
}
