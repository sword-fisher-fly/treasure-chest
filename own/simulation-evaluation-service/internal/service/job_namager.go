package service

import (
	"context"
	"crypto/tls"
	"fmt"
	"net/http"
	"strings"
	"time"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	"gitlab.senseauto.com/beacon/app/common-go/lib/redlock"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/service/k8s"
	corev1 "k8s.io/api/core/v1"
	v1 "k8s.io/apimachinery/pkg/apis/meta/v1"
)

type ExecutionMode int

const (
	Unknown    ExecutionMode = iota
	Sequential               = 1
	Parallel                 = 2
)

type _simulationEngineJobManager struct {
	*_baseService
	k8sClient *k8s.K8SClient

	taskDone           chan struct{}
	simModelDomainsMap map[uint64]string
	jobNodeSelector    map[string]string

	mode               ExecutionMode
	maxTaskInParallel  int
	engineImage        string
	engineWSImage      string
	externalEngineHost string
	externalModelHost  string
	caseWorkerPool     *Pool
}

func newSimulationEngineJobManager(ctx context.Context, config SimulationTaskConfig) *_simulationEngineJobManager {
	logger := cmlog.Extract(ctx)

	k8sClient, err := k8s.NewK8SClient(ctx)
	if err != nil {
		logger.Panic(err)
	}

	srv := &_simulationEngineJobManager{
		_baseService:       newBase(ctx),
		k8sClient:          k8sClient,
		taskDone:           make(chan struct{}, 1),
		mode:               ExecutionMode(config.ExecutionMode),
		maxTaskInParallel:  config.MaxTaskInParallel,
		engineImage:        config.EngineImage,
		engineWSImage:      config.EngineWSImage,
		externalEngineHost: config.ExternalEngineHost,
		externalModelHost:  config.ExternalModelHost,
		caseWorkerPool:     NewPool(config.WorkerpoolSize), // TODO: Because of the limited GPU resource, it can't run the simulation job in the way.
	}

	if len(config.JobNodeSelector) != 0 {
		for _, kv := range config.JobNodeSelector {
			fields := strings.SplitN(kv, "=", 2)
			srv.jobNodeSelector = map[string]string{
				fields[0]: fields[1],
			}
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
	// 1) monitor the `simulation_task` table to fetch the task ready to launch
	// 2) get the unperformed case from the `simulation_task_result` table and launch the simulation engine job to run the case
	// 3) check all the running simulation tasks, if all the case in the task is finished, then mark the task status as `TaskFinished`.
	go s.loopReadySimulationTask(ctx)

	go s.launchJobToPerformSimulation(ctx)

	go s.checkSimulationTasks(ctx)
}

func (s *_simulationEngineJobManager) checkSimulationTasks(ctx context.Context) {
	logger := cmlog.Extract(ctx)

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

// loopReadySimulationTask is designed to launch the simulation tasks at most `maxTaskInParallel` items.
func (s *_simulationEngineJobManager) loopReadySimulationTask(ctx context.Context) {
	logger := cmlog.Extract(ctx)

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
			logger.Warnf("redlock.NewMutex exec error: %v", err)

			continue
		}

		cancelCurProcess := func(err error) {
			if err != nil {
				logger.Warnf("the current process will be canceled, err: %v", err)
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

		logger.Infof("loopReadySimulationTask, current running task: %d", totalRunningTask)

		if totalRunningTask >= int64(s.maxTaskInParallel) {
			cancelCurProcess(nil)

			continue
		}

		now := time.Now().UnixMilli()
		initStatus := int32(TaskInit)

		readyTasks, err := s.taskModel.FindSimulationTasks(ctx, model.FindSimulationTaskFilter{
			StartTime:  &auth_filter.Int64Field{Lte: &now},
			TaskStatus: &auth_filter.Int32Field{Eq: &initStatus},
			Limit:      int32(s.maxTaskInParallel - int(totalRunningTask)),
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
			readyTasks[i].TaskStatus = int32(TaskRunning)
			readyTasks[i].UpdatedAt = time.Now().UnixMilli()
		}

		err = s.taskModel.UpdateSimulationTasks(ctx, readyTasks)

		cancelCurProcess(err)
	}
}

func (s *_simulationEngineJobManager) launchJobToPerformSimulation(ctx context.Context) {
	logger := cmlog.Extract(ctx)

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

	if curTotalRunningJobCase > int64(s.maxTaskInParallel) {
		logger.Warn("the total number of running cases has reached to the max limit")

		return nil
	}

	task, err := s.getRunningSimulationTask(ctx)

	if err != nil {
		return err
	}

	if task == nil {
		logger.Info("====    no running simulation task is found    ====")

		return nil
	}

	// TODO: To avoid fetching the same simulation task by updating the `updated_at` field.
	task.UpdatedAt = time.Now().UnixMilli()
	if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{task}); err != nil {
		return err
	}

	mutex := redlock.NewMutex(buildSimulationTaskCaseLockID(task.ID))
	if err := mutex.Lock(); err != nil {
		logger.Warnf("redlock(%s) exec error: %v", buildSimulationTaskCaseLockID(task.ID), err)

		return err
	}

	cancelCaseProcess := func(err error) {
		if err != nil {
			logger.Warnf("cancel case simulation process, err: %v", err)
		}

		mutex.Unlock() //nolint:errcheck
	}

	// TODO: the GPU resource on the vehicle model cluster side is fairly limited.
	readyCases, err := s.findReadyCasesByTaskID(ctx, task.ID, constant.MaxCaseLimit)
	if err != nil {
		cancelCaseProcess(err)

		return err
	}

	if len(readyCases) == 0 {
		cancelCaseProcess(nil)

		return nil
	}

	if err := s.updateSimulationJobsAndCaseResults(ctx, readyCases); err != nil {
		cancelCaseProcess(err)

		return err
	}

	_, _ = mutex.Unlock()

	for _, c := range readyCases {
		if err := s.runSimulationCase(ctx, c, s.mode); err != nil {
			logger.Errorf("failed to run simulation case in %s, err: %v", s.mode, err)
			continue
		}
	}

	return nil
}

func (s *_simulationEngineJobManager) runSimulationCase(ctx context.Context, c *dao.CaseResult, model ExecutionMode) error {
	job := s.convertSimulationCaseParamToJobParam(c)

	switch model {
	case Sequential:
		return s.createSimulationJobAndRouteResources(ctx, job)
	case Parallel:
		return s.caseWorkerPool.Schedule(func() {
			_ = s.createSimulationJobAndRouteResources(ctx, job)
		})
	default:
	}

	return s.createSimulationJobAndRouteResources(ctx, job)
}

func (s *_simulationEngineJobManager) convertSimulationCaseParamToJobParam(c *dao.CaseResult) *JobParam {
	const (
		defaultEngineWSName = "engine-ws"
		defaultEngineName   = "sim-engine"

		defaultGRPCAddress = "localhost:34567"

		// TODO: the fileName is too simple to identify the different case and it should be replaced by the real case name.
		defaultCasePath   = "/tmp/sim/case.zip"
		defaultLogPath    = "/tmp/sim/log.txt"
		defaultHMIPath    = "/tmp/sim/hmi.zip"
		defaultResultPath = "/tmp/sim/result.txt"
	)

	filePrefix := s.getCaseNameFromCasePath(c.CasePath)

	hmiS3Path := s.buildHMIS3Path(c.TaskID, c.CaseID, filePrefix)
	logS3Path := s.buildLogS3Path(c.TaskID, c.CaseID, filePrefix)

	return &JobParam{
		ID:           c.ID, // called as `scenario_id`, referencing the `id` field in the table `simulation_case_result`
		Name:         buildJobName(c.ID),
		Namespace:    constant.DefaultNamespace,
		TaskID:       c.TaskID,
		CaseID:       c.CaseID,
		ModelID:      c.ModelID,
		NodeSelector: s.jobNodeSelector,
		Containers: []*ContainerParam{
			{
				Name:  defaultEngineWSName,
				Image: s.engineWSImage,
				Envs: []string{
					fmt.Sprintf("GRPC_ADDRESS=%s", defaultGRPCAddress),
					fmt.Sprintf("CASE_S3_PATH=%s", c.CasePath),
					fmt.Sprintf("HMI_S3_PATH=%s", hmiS3Path),
					fmt.Sprintf("LOG_S3_PATH=%s", logS3Path),
					fmt.Sprintf("CASE_PATH=%s", defaultCasePath),
					fmt.Sprintf("LOG_PATH=%s", defaultLogPath),
					fmt.Sprintf("HMI_PATH=%s", defaultHMIPath),
					fmt.Sprintf("RESULT_PATH=%s", defaultResultPath),
					fmt.Sprintf("TASK_ID=%d", c.TaskID),
					fmt.Sprintf("CASE_ID=%d", c.CaseID),
				},
			},
			{
				Name:    defaultEngineName,
				Image:   s.engineImage,
				Command: []string{"bash"},
				Args:    []string{"start.sh"},
				Envs: []string{
					fmt.Sprintf("CASE_PATH=%s", defaultCasePath),
					fmt.Sprintf("LOG_PATH=%s", defaultLogPath),
					fmt.Sprintf("HMI_PATH=%s", defaultHMIPath),
					fmt.Sprintf("RESULT_PATH=%s", defaultResultPath),
				},
			},
		},
	}
}

//nolint:funlen
func (s *_simulationEngineJobManager) createSimulationJobAndRouteResources(ctx context.Context, job *JobParam) error {
	logger := cmlog.Extract(ctx)

	startTime := time.Now()

	defer func() {
		logger.Infof("<createSimulationJobAndRouteResources> time consumed: %d ms", time.Since(startTime).Milliseconds())
	}()

	srvName := fmt.Sprintf(constant.SimEngineJobServiceFormat, job.ID)

	var handleError error

	defer func() {
		if handleError != nil {
			logger.Warnf("@@ [createSimulationJobAndRouteResources] @@, failed to launch a job for the case: %d, err: %v", job.CaseID, handleError)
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

	logger.Infof("[1]<createSimulationJobAndRouteResources> create job: %s, time consumed: %d ms", job.Name, time.Since(startTime).Milliseconds())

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

	logger.Infof("[2]<createSimulationJobAndRouteResources> create service: %s successfully", srvName)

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
				handleError = fmt.Errorf("[createSimulationJobAndRouteResources] run job: %s timeout", job.Name)

				return
			}
		}
	}()

	logger.Infof("[3]<createSimulationJobAndRouteResources> create watcher and waiting the job: %s, pod status: %s, time consumed: %d ms", job.Name, podStatus.Phase, time.Since(startTime).Milliseconds())

	if podStatus.Phase != corev1.PodRunning {
		return handleError
	}

	// Before sending a notification to remote model manager service, you should make sure that the engine side is ready for accepting the simulation request.
	err = s.notifyModelManagerToLaunchAdaptor(ctx, job)
	if err != nil {
		handleError = err

		return err
	}

	logger.Infof("[4]<createSimulationJobAndRouteResources> send notification to the remote model manager, job: %s, time consumed: %d ms", job.Name, time.Since(startTime).Milliseconds())

	err = s.updateSimulationJobAsRunning(ctx, job.ID, job.TaskID, job.CaseID, int32(JobRunning), "")
	if err != nil {
		handleError = err

		return err
	}

	logger.Infof("[5]<createSimulationJobAndRouteResources> record the simulation job as running, job: %s", job.Name)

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
