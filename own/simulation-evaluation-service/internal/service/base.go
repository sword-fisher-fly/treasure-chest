package service

import (
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"sync"
	"time"

	cmauth "gitlab.senseauto.com/beacon/app/common-go/auth"
	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	"gitlab.senseauto.com/beacon/app/common-go/client"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	"gitlab.senseauto.com/beacon/app/common-go/lib/genid"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	simcase_business_api "gitlab.senseauto.com/beacon/app/proto/api/simcase-business-service/v1"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/service/k8s"
)

var (
	baseOnce     sync.Once
	baseInstance *_baseService
)

type _baseService struct {
	taskModel        model.SimulationTaskModel
	domainModel      model.VehicleModelDomainModel
	caseResultModel  model.CaseResultModel
	jobModel         model.SimulationJobModel
	roadCaseGenModel model.RoadSimCaseGenJobModel
	evalConfigModel  model.EvalConfigModel
	caseEvalModel    model.CaseEvalModel
	approvalModel    model.ApprovalModel

	k8sClient *k8s.K8SClient
	enforcer  *cmauth.Enforce
}

func newBase(ctx context.Context) *_baseService {
	baseOnce.Do(func() {
		baseInstance = newBaseInstance(ctx)
	})

	return baseInstance
}

func newBaseInstance(ctx context.Context) *_baseService {
	logger := cmlog.Extract(ctx)

	k8sClient, err := k8s.NewK8SClient(ctx)
	if err != nil {
		logger.Panic(err)
	}

	return &_baseService{
		taskModel:        model.NewSimulationTaskModel(),
		domainModel:      model.NewVehicleModelDomainModel(),
		caseResultModel:  model.NewCaseResultModel(),
		jobModel:         model.NewSimulationJobModel(),
		roadCaseGenModel: model.NewRoadSimCaseGenJobModel(),
		evalConfigModel:  model.NewEvalConfigModel(),
		caseEvalModel:    model.NewCaseEvalModel(),
		approvalModel:    model.NewApprovalModel(),

		k8sClient: k8sClient,
		enforcer: cmauth.NewEnforce().
			WithGRPCAuthKey(constant.CfgGRPCAuthKey),
	}
}

func (s *_baseService) mappingCaseResultFromSimcaseBusiness(taskID uint64, tenantID uint64, modelID uint64, c *simcase_business_api.Case) (*dao.CaseResult, error) {
	id, err := genid.NextID()
	if err != nil {
		return nil, err
	}

	tags, err := json.Marshal(c.Tags)
	if err != nil {
		return nil, err
	}

	now := time.Now().UnixMilli()

	return &dao.CaseResult{
		ID:              id,
		ModelID:         modelID,
		TaskID:          taskID,
		CaseID:          c.GetId(),
		CaseName:        c.GetName(),
		CaseTags:        tags,
		CasePath:        c.GetOssPath(),
		DeviceID:        c.GetDeviceId(),
		CrossName:       c.GetDeviceName(),
		PreCaseDistance: c.GetMileage(),  // unit: meter
		PreCaseTime:     c.GetDuration(), // unit: second
		CaseTime:        float64(0),
		CaseDistance:    float64(0),
		HmiPath:         "",
		LogPath:         "",
		Result:          "",
		Status:          int32(0),
		TenantID:        tenantID,
		Count:           1, // reserved field
		CreatedAt:       now,
		CreatedBy:       uint64(99),
		UpdatedAt:       now,
		UpdatedBy:       uint64(99),
	}, nil
}

func (s *_baseService) updateCaseResultFromEngineWSReport(
	ctx context.Context,
	taskID uint64,
	caseID uint64,
	status CaseStatus,
	failReason string,
	simReport string,
	caseReport *sim_eval_api.UpdateCaseResultRequest_CaseReport,
) error {
	return s.updateCaseResult(ctx, &dao.CaseResult{
		Status:       int32(status),
		CaseDistance: caseReport.GetTotalDistance(),
		CaseTime:     caseReport.GetTotalTime(),
		CaseFailType: caseReport.GetFailType(),
		Result:       failReason,
		Report:       simReport,
	}, model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
		CaseID: &auth_filter.UInt64Field{Eq: &caseID},
	})
}

func (s *_baseService) updateCaseResult(ctx context.Context, newCaseResult *dao.CaseResult, filter model.FindCaseResultFilter) error {
	if newCaseResult == nil {
		return errors.New("case result can not be nil")
	}

	caseResult, err := s.ensureCaseResult(ctx, filter)
	if err != nil {
		return err
	}

	if newCaseResult.HmiPath != "" {
		caseResult.HmiPath = newCaseResult.HmiPath
	}

	if newCaseResult.LogPath != "" {
		caseResult.LogPath = newCaseResult.LogPath
	}

	if newCaseResult.Result != "" {
		caseResult.Result = newCaseResult.Result
	}

	if newCaseResult.Report != "" {
		caseResult.Report = newCaseResult.Report
	}

	if newCaseResult.CaseDistance > 0.0 {
		caseResult.CaseDistance = newCaseResult.CaseDistance
	}

	if newCaseResult.CaseTime > 0.0 {
		caseResult.CaseTime = newCaseResult.CaseTime
	}

	if newCaseResult.CaseFailType != "" {
		caseResult.CaseFailType = newCaseResult.CaseFailType
	}

	if newCaseResult.Status != 0 {
		caseResult.Status = newCaseResult.Status
	}

	caseResult.UpdatedAt = time.Now().UnixMilli()

	return s.caseResultModel.UpdateCaseResults(ctx, []*dao.CaseResult{caseResult})
}

func (s *_baseService) ensureCaseResult(ctx context.Context, filter model.FindCaseResultFilter) (*dao.CaseResult, error) {
	ret, err := s.caseResultModel.GetCaseResult(ctx, filter)
	if err != nil {
		return nil, err
	}

	if ret == nil {
		return nil, cmerror.NotFound
	}

	return ret, nil
}

func (s *_baseService) updateLaunchFailedSimulationJobAndCaseResult(ctx context.Context, id uint64, failReason string) error {
	_, err := client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		retCase, err := s.ensureCaseResult(ctx, model.FindCaseResultFilter{
			ID: &auth_filter.UInt64Field{Eq: &id},
		})
		if err != nil {
			return nil, err
		}

		now := time.Now().UnixMilli()
		retCase.UpdatedAt = now
		retCase.JobStatus = int32(JobLaunchFaild)
		retCase.Status = int32(CaseUnknown)

		if err = s.caseResultModel.UpdateCaseResults(ctx, []*dao.CaseResult{retCase}); err != nil {
			return nil, err
		}

		retJob, err := s.ensureSimulationJob(ctx, model.FindSimulationJobFilter{
			ID: &auth_filter.UInt64Field{Eq: &id},
		})
		if err != nil {
			return nil, err
		}

		retJob.Status = int32(JobLaunchFaild)
		retJob.Desc = "launch failed: " + failReason
		retJob.UpdatedAt = now

		if err := s.jobModel.InsertSimulationJobs(ctx, []*dao.SimulationJob{retJob}); err != nil {
			return nil, err
		}

		return nil, nil
	})

	return err
}

func (s *_baseService) getRunningSimulationTask(ctx context.Context) (*dao.SimulationTask, error) {
	runningStatus := int32(TaskRunning)
	isAnalysized := int32(1)

	now := time.Now().UnixMilli()

	task, err := s.taskModel.GetSimulationTask(ctx, model.FindSimulationTaskFilter{
		TaskStatus:   &auth_filter.Int32Field{In: &[]int32{runningStatus}},
		StartTime:    &auth_filter.Int64Field{Lte: &now},
		IsAnalysized: &auth_filter.Int32Field{Eq: &isAnalysized},
	})
	if err != nil {
		return nil, err
	}

	return task, nil
}

func (s *_baseService) findRunningSimulationTasks(ctx context.Context) ([]*dao.SimulationTask, error) {
	runningStatus := int32(TaskRunning)

	now := time.Now().UnixMilli()
	isAnalysized := int32(1)

	tasks, err := s.taskModel.FindSimulationTasks(ctx, model.FindSimulationTaskFilter{
		TaskStatus:   &auth_filter.Int32Field{In: &[]int32{runningStatus}},
		StartTime:    &auth_filter.Int64Field{Lte: &now},
		IsAnalysized: &auth_filter.Int32Field{Eq: &isAnalysized},
		Limit:        constant.MaxPageLimit,
	})
	if err != nil {
		return nil, err
	}

	return tasks, nil
}

func (s *_baseService) buildSimModelDomainsMap(ctx context.Context) (map[uint64]string, error) {
	domains, err := s.domainModel.FindVehicleModelDomains(ctx, model.FindVehicleModelDomainFilter{
		Limit: constant.MaxPageLimit,
	})
	if err != nil {
		return nil, err
	}

	ret := make(map[uint64]string, len(domains))
	for _, d := range domains {
		ret[d.ModelID] = d.Domain
	}

	return ret, nil
}

func (s *_baseService) ensureAllCasesFinishedAssociatedWithTaskID(ctx context.Context, taskID uint64) (bool, error) {
	totalNotCompletedCase, err := s.caseResultModel.CountCaseResults(ctx, model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
		Status: &auth_filter.Int32Field{In: &[]int32{int32(CaseNotStarted), int32(CaseStarted)}},
	})
	if err != nil {
		return false, err
	}

	if totalNotCompletedCase > 0 {
		return false, nil
	}

	return true, nil
}

func (s *_baseService) ensureSimulationTaskByTaskID(ctx context.Context, taskID uint64) (*dao.SimulationTask, error) {
	return s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{ID: &auth_filter.UInt64Field{Eq: &taskID}})
}

func (s *_baseService) ensureSimulationTask(ctx context.Context, filter model.FindSimulationTaskFilter) (*dao.SimulationTask, error) {
	task, err := s.taskModel.GetSimulationTask(ctx, filter)
	if err != nil {
		return nil, err
	}

	if task == nil {
		return nil, cmerror.NotFound
	}

	return task, nil
}

func (s *_baseService) changeSimulationTaskStatusFromRunningToFinished(ctx context.Context, taskID uint64) error {
	task, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{
		ID: &auth_filter.UInt64Field{Eq: &taskID},
	})
	if err != nil {
		return err
	}

	now := time.Now().UnixMilli()
	task.TaskStatus = int32(TaskFinished)
	task.UpdatedAt = now
	task.EndTime = now

	return s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{task})
}

func (s *_baseService) findUnPredictedScenarioTask(ctx context.Context) ([]*dao.SimulationTask, error) {
	expirationTime := time.Now().UnixMilli() - constant.DefaultTaskPredictionExpiration.Milliseconds()
	isAnalysized := int32(0)
	taskType := int32(TaskTypeScenarioTest)

	tasks, err := s.taskModel.FindSimulationTasks(ctx, model.FindSimulationTaskFilter{
		TaskType:     &auth_filter.Int32Field{Eq: &taskType},
		IsAnalysized: &auth_filter.Int32Field{Eq: &isAnalysized},
		CreatedAt:    &auth_filter.Int64Field{Lt: &expirationTime},
		Limit:        constant.MaxPageLimit,
	})
	if err != nil {
		return nil, err
	}

	return tasks, nil
}

func (s *_baseService) findCaseResultsByTaskID(ctx context.Context, taskID uint64) ([]*dao.CaseResult, error) {
	caseResults, err := s.caseResultModel.FindCaseResults(ctx, model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
	})
	if err != nil {
		return nil, err
	}

	if len(caseResults) == 0 {
		return nil, cmerror.NotFound
	}

	return caseResults, nil
}

func (s *_baseService) findReadyCasesByTaskID(
	ctx context.Context,
	taskID uint64,
	taskType TaskType,
	maxCount int32,
) ([]*dao.CaseResult, error) {
	status := int32(CaseNotStarted)

	filter := model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
		Status: &auth_filter.Int32Field{Eq: &status},
	}

	if taskType == TaskTypeScenarioTest {
		if maxCount != 0 {
			filter.Limit = maxCount
		}
	}

	caseResults, err := s.caseResultModel.FindCaseResults(ctx, filter)
	if err != nil {
		return nil, err
	}

	return caseResults, nil
}

func (s *_baseService) updateSimulationCasesToRunning(ctx context.Context, cs []*dao.CaseResult, withLog bool) error {
	now := time.Now().UnixMilli()

	for i := range cs {
		cs[i].Status = int32(CaseStarted)

		caseName := getCaseNameFromCasePath(cs[i].CasePath)
		cs[i].HmiPath = buildHMIS3Path(cs[i].TaskID, cs[i].CaseID, caseName)
		cs[i].StartedTime = now
		cs[i].UpdatedAt = now

		if withLog {
			cs[i].LogPath = buildLogS3Path(cs[i].TaskID, cs[i].CaseID, caseName)
		}
	}

	return s.caseResultModel.UpdateCaseResults(ctx, cs)
}

func (s *_baseService) updateScenarioCasesToRunning(ctx context.Context, cs []*dao.CaseResult) error {
	return s.updateSimulationCasesToRunning(ctx, cs, true)
}

func (s *_baseService) updateRoadCasesToRunning(ctx context.Context, cs []*dao.CaseResult) error {
	return s.updateSimulationCasesToRunning(ctx, cs, false)
}

func (s *_baseService) buildRoadSimulationJob(
	ctx context.Context,
	id uint64,
	taskID uint64,
	status int32,
	desc string,
) *dao.SimulationJob {
	return s.buildSimulationJob(ctx, id, taskID, 0, status, desc)
}

func (s *_baseService) buildScenarioSimulationJob(
	ctx context.Context,
	id uint64, // reference `id` in the table `simulation_case_result`
	taskID uint64,
	caseID uint64,
	status int32,
	desc string,
) *dao.SimulationJob {
	return s.buildSimulationJob(ctx, id, taskID, caseID, status, desc)
}

func (s *_baseService) buildSimulationJob(
	ctx context.Context,
	id uint64,
	taskID uint64,
	caseID uint64,
	status int32,
	desc string,
) *dao.SimulationJob {
	now := time.Now().UnixMilli()
	jobName := buildJobName(id)
	srvName := fmt.Sprintf(constant.SimEngineJobServiceFormat, id)

	return &dao.SimulationJob{
		ID:          id,
		TaskID:      taskID,
		CaseID:      caseID,
		JobName:     jobName,
		ServiceName: srvName,
		Status:      status,
		Desc:        desc,
		CreatedAt:   now,
		CreatedBy:   99,
		UpdatedAt:   now,
		UpdatedBy:   99,
	}
}

func (s *_baseService) insertScenarioSimulationJobs(ctx context.Context, cs []*dao.CaseResult) error {
	jobs := make([]*dao.SimulationJob, 0, len(cs))

	for _, c := range cs {
		jobs = append(jobs, s.buildScenarioSimulationJob(ctx, c.ID, c.TaskID, c.CaseID, int32(JobNotStarted), ""))
	}

	return s.jobModel.InsertSimulationJobs(ctx, jobs)
}

func (s *_baseService) insertRoadSimulationJob(ctx context.Context, taskID uint64) error {
	id, err := genid.NextID()
	if err != nil {
		return err
	}

	job := s.buildRoadSimulationJob(ctx, id, taskID, int32(JobNotStarted), "")

	return s.jobModel.InsertSimulationJobs(ctx, []*dao.SimulationJob{job})
}

func (s *_baseService) updateRoadSimulationJobAndCaseResults(ctx context.Context, cs []*dao.CaseResult) error {
	_, err := client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		if err := s.updateRoadCasesToRunning(ctx, cs); err != nil {
			return nil, err
		}

		if err := s.insertRoadSimulationJob(ctx, cs[0].TaskID); err != nil {
			return nil, err
		}

		return nil, nil
	})

	return err
}

func (s *_baseService) updateScenarioSimulationJobsAndCaseResults(ctx context.Context, cs []*dao.CaseResult) error {
	_, err := client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		if err := s.updateScenarioCasesToRunning(ctx, cs); err != nil {
			return nil, err
		}

		if err := s.insertScenarioSimulationJobs(ctx, cs); err != nil {
			return nil, err
		}

		return nil, nil
	})

	return err
}

// FIXME: duplicate PRIMARY key `id` error
func (s *_baseService) updateSimulationJobAsRunning(
	ctx context.Context,
	id uint64,
	taskID uint64,
	caseID uint64,
	status int32,
	desc string,
) error {
	ret, err := s.ensureSimulationJob(ctx, model.FindSimulationJobFilter{
		ID: &auth_filter.UInt64Field{Eq: &id},
	})

	if err != nil && !errors.Is(err, cmerror.NotFound) {
		return err
	}

	if ret != nil {
		return nil
	}

	job := s.buildSimulationJob(ctx, id, taskID, caseID, status, desc)

	return s.jobModel.UpdateSimulationJobs(ctx, []*dao.SimulationJob{job})
}

func (s *_baseService) ensureSimulationJob(ctx context.Context, filter model.FindSimulationJobFilter) (*dao.SimulationJob, error) {
	job, err := s.jobModel.GetSimulationJob(ctx, filter)
	if err != nil {
		return nil, err
	}

	if job == nil {
		return nil, cmerror.NotFound
	}

	return job, nil
}

func (s *_baseService) updateSimulationJob(
	ctx context.Context,
	taskID uint64,
	caseID uint64,
	status JobStatus,
	desc string,
) error {
	filter := model.FindSimulationJobFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
		CaseID: &auth_filter.UInt64Field{Eq: &caseID},
	}

	job, err := s.ensureSimulationJob(ctx, filter)
	if err != nil {
		return err
	}

	job.Status = int32(status)

	if status == JobSuccess || status == JobFail || status == JobTerminated {
		job.Status = int32(JobDeleted)
	}

	if desc != "" {
		job.Desc = desc
	}

	job.UpdatedAt = time.Now().UnixMilli()

	return s.jobModel.UpdateSimulationJobs(ctx, []*dao.SimulationJob{job})
}

func (s *_baseService) updateSimulationCaseJobStatus(
	ctx context.Context,
	taskID uint64,
	caseID uint64,
	status JobStatus,
) error {
	caseResult, err := s.ensureCaseResult(ctx, model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
		CaseID: &auth_filter.UInt64Field{Eq: &caseID},
	})
	if err != nil {
		return err
	}

	now := time.Now().UnixMilli()
	caseResult.JobStatus = int32(status)
	caseResult.UpdatedAt = now

	if status == JobSuccess || status == JobFail || status == JobTerminated {
		caseResult.FinishedTime = now
	}

	if status == JobFail || status == JobTerminated {
		caseResult.Status = int32(CaseUnknown)
	}

	return s.caseResultModel.UpdateCaseResults(ctx, []*dao.CaseResult{caseResult})
}

func (s *_baseService) findExpiredJobs(ctx context.Context, timeout time.Duration) ([]*dao.SimulationJob, error) {
	if timeout == 0 {
		timeout = constant.DefaultJobResourceExpiration
	}

	expirationTime := time.Now().UnixMilli() - timeout.Milliseconds()

	jobs, err := s.jobModel.FindSimulationJobs(ctx, model.FindSimulationJobFilter{
		Status:    &auth_filter.Int32Field{In: &[]int32{int32(JobNotStarted), int32(JobRunning), int32(JobSuccess), int32(JobFail), int32(JobTerminated)}},
		UpdatedAt: &auth_filter.Int64Field{Lt: &expirationTime},
		Limit:     constant.MaxPageLimit,
	})
	if err != nil {
		return nil, err
	}

	return jobs, nil
}

func (s *_baseService) cleanExpiredRoadSimulationJobsAndCaseResults(ctx context.Context, jobs []*dao.SimulationJob, taskIDs []uint64) error {
	_, err := client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		if err := s.markSimulationJobsAsDeleted(ctx, jobs); err != nil {
			return nil, err
		}

		if err := s.markRoadCaseResultsAsExpired(ctx, taskIDs); err != nil {
			return nil, err
		}
		return nil, nil
	})

	return err
}

func (s *_baseService) cleanExpiredScenarioSimulationJobsAndCaseResults(ctx context.Context, jobs []*dao.SimulationJob, jobIDs []uint64) error {
	_, err := client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		if err := s.markSimulationJobsAsDeleted(ctx, jobs); err != nil {
			return nil, err
		}

		if err := s.markScenarioCaseResultsAsExpired(ctx, jobIDs); err != nil {
			return nil, err
		}

		return nil, nil
	})

	return err
}

func (s *_baseService) markSimulationJobsAsDeleted(ctx context.Context, jobs []*dao.SimulationJob) error {
	now := time.Now().UnixMilli()

	for _, j := range jobs {
		j.Status = int32(JobDeleted)
		j.Desc = "due to exceeding the job expiration"
		j.UpdatedAt = now
	}

	return s.jobModel.UpdateSimulationJobs(ctx, jobs)
}

func (s *_baseService) markScenarioCaseResultsAsExpired(ctx context.Context, ids []uint64) error {
	return s.markCaseResultsAsExpired(ctx, model.FindCaseResultFilter{ID: &auth_filter.UInt64Field{In: &ids}})
}

func (s *_baseService) markRoadCaseResultsAsExpired(ctx context.Context, taskID []uint64) error {
	return s.markCaseResultsAsExpired(ctx, model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{In: &taskID},
		Status: &auth_filter.Int32Field{NotIn: &[]int32{int32(CasePass), int32(CaseNotPass)}},
	})
}

func (s *_baseService) markCaseResultsAsExpired(ctx context.Context, filter model.FindCaseResultFilter) error {
	caseResults, err := s.caseResultModel.FindCaseResults(ctx, filter)
	if err != nil {
		return err
	}

	now := time.Now().UnixMilli()

	for i := range caseResults {
		caseResults[i].UpdatedAt = now
		caseResults[i].FinishedTime = now
		caseResults[i].JobStatus = int32(JobExpired) // it is equal to be marked as expired
		caseResults[i].Status = int32(CaseUnknown)
	}

	return s.caseResultModel.UpdateCaseResults(ctx, caseResults)
}

func (s *_baseService) deleteCaseResultsByTaskID(ctx context.Context, taskID uint64) error {
	return s.caseResultModel.DeleteCaseResults(ctx, model.FindCaseResultFilter{TaskID: &auth_filter.UInt64Field{Eq: &taskID}})
}

func (s *_baseService) deleteCaseResultsByCaseIDs(ctx context.Context, caseIDs []uint64) error {
	return s.caseResultModel.DeleteCaseResults(ctx, model.FindCaseResultFilter{CaseID: &auth_filter.UInt64Field{In: &caseIDs}})
}

func (s *_baseService) releaseCaseResultResources(ctx context.Context, cs []*dao.CaseResult) error {
	if len(cs) == 0 {
		return nil
	}

	ossPaths := make([]string, 0, 2*len(cs))
	caseIDs := make([]uint64, 0, len(cs))

	for _, c := range cs {
		ossPaths = append(ossPaths, c.HmiPath, c.LogPath)
		caseIDs = append(caseIDs, c.CaseID)
	}

	_ = deleteOssResources(ctx, ossPaths)

	// physically delete case result data from the database.
	if err := s.deleteCaseResultsByCaseIDs(ctx, caseIDs); err != nil {
		return err
	}

	return nil
}

func (s *_baseService) softDeleteCaseResultsByTaskID(ctx context.Context, taskID uint64) error {
	caseResults, err := s.caseResultModel.FindCaseResults(ctx, model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
	})
	if err != nil {
		return err
	}

	if len(caseResults) == 0 {
		return nil
	}

	now := time.Now().UnixMilli()

	for i := range caseResults {
		caseResults[i].Status = int32(-1)
		caseResults[i].UpdatedAt = now
	}

	return s.caseResultModel.UpdateCaseResults(ctx, caseResults)
}

func (s *_baseService) findDeletedCaseResults(ctx context.Context) ([]*dao.CaseResult, error) {
	deletedStatus := int32(-1)
	expiredTime := time.Now().UnixMilli() - constant.DefaultCaseResultExpiration.Milliseconds()

	return s.caseResultModel.FindCaseResults(ctx, model.FindCaseResultFilter{
		Status:    &auth_filter.Int32Field{Eq: &deletedStatus},
		UpdatedAt: &auth_filter.Int64Field{Lte: &expiredTime},
		Limit:     constant.MaxPageLimit,
	})
}

func (s *_baseService) ensureRoadCaseGenJob(ctx context.Context, taskID uint64, caseGenJobID uint64) (*dao.RoadSimCaseGenJob, error) {
	filter := model.FindRoadSimCaseGenJobFilter{}

	if taskID != 0 {
		filter.TaskID = &auth_filter.UInt64Field{Eq: &taskID}
	}

	if caseGenJobID != 0 {
		filter.CaseGenJobID = &auth_filter.UInt64Field{Eq: &caseGenJobID}
	}

	ret, err := s.roadCaseGenModel.GetRoadSimCaseGenJob(ctx, filter)
	if err != nil {
		return nil, err
	}

	if ret == nil {
		return nil, cmerror.NotFound
	}

	return ret, nil
}

func (s *_baseService) ensureEvalConfig(ctx context.Context, id uint64) (*dao.EvalConfig, error) {
	ret, err := s.evalConfigModel.GetEvalConfig(ctx, model.FindEvalConfigFilter{
		ID: &auth_filter.UInt64Field{Eq: &id},
	})
	if err != nil {
		return nil, err
	}

	if ret == nil {
		return nil, cmerror.NotFound
	}

	return ret, nil
}

func (s *_baseService) convertTaskTypeFromProto(taskType sim_eval_api.SimulationTask_TaskType) TaskType {
	switch taskType {
	case sim_eval_api.SimulationTask_TASK_TYPE_ROAD_TEST:
		return TaskTypeRoadTest
	case sim_eval_api.SimulationTask_TASK_TYPE_SCENARIO_TEST:
		return TaskTypeScenarioTest
	default:
		return TaskTypeUnknown
	}
}

func (s *_baseService) convertTaskTypeToProto(taskType TaskType) sim_eval_api.SimulationTask_TaskType {
	switch taskType {
	case TaskTypeRoadTest:
		return sim_eval_api.SimulationTask_TASK_TYPE_ROAD_TEST
	case TaskTypeScenarioTest:
		return sim_eval_api.SimulationTask_TASK_TYPE_SCENARIO_TEST
	default:
		return sim_eval_api.SimulationTask_TASK_TYPE_UNKNOWN
	}
}

func (s *_baseService) convertApprovalStatusToProto(status ApprovalStatus) sim_eval_api.ApprovedStatus {
	switch status {
	case UnApproved:
		return sim_eval_api.ApprovedStatus_UNAPPROVED
	case ApprovalPass:
		return sim_eval_api.ApprovedStatus_PASS
	case ApprovalNotPass:
		return sim_eval_api.ApprovedStatus_NOT_PASS
	default:
	}

	return sim_eval_api.ApprovedStatus_UNAPPROVED
}

func (s *_baseService) convertTaskStatusToProto(taskStatus TaskStatus) sim_eval_api.ListSimulationTasksRequest_TaskStatus {
	switch taskStatus {
	case TaskInit:
		return sim_eval_api.ListSimulationTasksRequest_INIT
	case TaskCaseGenerating:
		return sim_eval_api.ListSimulationTasksRequest_CASE_GENERATING
	case TaskEvalWaiting:
		return sim_eval_api.ListSimulationTasksRequest_EVAL_WAITING
	case TaskRunning:
		return sim_eval_api.ListSimulationTasksRequest_RUNNING
	case TaskFinished:
		return sim_eval_api.ListSimulationTasksRequest_FINISHED
	case TaskPaused:
		return sim_eval_api.ListSimulationTasksRequest_TERMINATED
	default:
		return sim_eval_api.ListSimulationTasksRequest_INIT
	}
}

func (s *_baseService) convertTaskStyleToProto(taskStyle TaskStyle) sim_eval_api.SimulationTask_TaskStyle {
	switch taskStyle {
	case TaskStyleClose:
		return sim_eval_api.SimulationTask_CLOSE
	case TaskStyleBalance:
		return sim_eval_api.SimulationTask_BALANCE
	case TaskStyleConsertive:
		return sim_eval_api.SimulationTask_CONSERTIVE
	case TaskStyleRadical:
		return sim_eval_api.SimulationTask_RADICAL
	default:
		return sim_eval_api.SimulationTask_CLOSE
	}
}

func (s *_baseService) deleteSimulationJobResource(ctx context.Context, taskID, caseID uint64) error {
	job, err := s.ensureSimulationJob(ctx, model.FindSimulationJobFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
		CaseID: &auth_filter.UInt64Field{Eq: &caseID},
	})
	if err != nil {
		return err
	}

	return s.deleteJobResource(ctx, job)
}

func (s *_baseService) deleteJobResource(ctx context.Context, job *dao.SimulationJob) error {
	// TODO: the pod resource created by the job will terminate automatically when the production is completely ready.
	_ = s.k8sClient.DeleteJob(ctx, constant.DefaultNamespace, job.JobName)

	_ = s.k8sClient.DeleteService(ctx, constant.DefaultNamespace, job.ServiceName)

	return nil
}

func (s *_baseService) deleteJobResources(ctx context.Context, jobs []*dao.SimulationJob) error {
	for _, job := range jobs {
		if err := s.deleteJobResource(ctx, job); err != nil {
			return err
		}
	}

	return nil
}
