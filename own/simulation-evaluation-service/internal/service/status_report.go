package service

import (
	"context"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
)

type CaseReport struct {
	FailType      string
	AvgVelocity   float64
	TotalDistance float64
	TotalTime     float64
}

func (s *_simulationTaskManagerService) UpdateSimEngineStatus(ctx context.Context, req *sim_eval_api.UpdateSimEngineStatusRequest) (*sim_eval_api.UpdateSimEngineStatusResponse, error) {
	logger := cmlog.Extract(ctx)

	logger.Infof("[UpdateSimEngineStatus] req => %s", req)

	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	jobStatus := s.convertSimEngineStatusToJobStatus(req.GetStatus())

	if err := s.updateSimulationCaseJobStatus(ctx, req.GetTaskId(), req.GetCaseId(), jobStatus); err != nil {
		return nil, err
	}

	// BUGFIX:
	if s.isJobCompleted(jobStatus) {
		if err := s.deleteSimulationCaseK8SResource(ctx, req.GetTaskId(), req.GetCaseId()); err != nil {
			return nil, err
		}
	}

	if err := s.updateSimulationJob(ctx, req.GetTaskId(), req.GetCaseId(), jobStatus, ""); err != nil {
		return nil, err
	}

	logger.Infof("[UpdateSimEngineStatus] taskID: %d, caseID: %s successfully", req.GetTaskId(), req.GetCaseId())

	return &sim_eval_api.UpdateSimEngineStatusResponse{}, nil
}

func (s *_simulationTaskManagerService) UpdateCaseResult(ctx context.Context, req *sim_eval_api.UpdateCaseResultRequest) (*sim_eval_api.UpdateCaseResultResponse, error) {
	logger := cmlog.Extract(ctx)

	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	caseStatus := s.convertCaseReportStatusToCaseStatus(req.GetStatus())
	if err := s.updateCaseResultFromEngineWSReport(ctx, req.GetTaskId(), req.GetCaseId(), caseStatus, req.GetFailedReason().GetMessage(), req.GetSimulationReport(), req.GetCaseReport()); err != nil {
		return nil, err
	}

	logger.Infof("[UpdateCaseResult] taskID: %d, caseID: %d, caseStatus: %d", req.GetTaskId(), req.GetCaseId(), caseStatus)

	return &sim_eval_api.UpdateCaseResultResponse{}, nil
}

// ////////////////////////////////////////////////////
//
//	Internal Methods
//
// ////////////////////////////////////////////////////
func (s *_simulationTaskManagerService) convertCaseReportStatusToCaseStatus(status sim_eval_api.UpdateCaseResultRequest_CaseResultStatus) CaseStatus {
	var ret CaseStatus

	switch status {
	case sim_eval_api.UpdateCaseResultRequest_SUCCESS:
		ret = CasePass
	case sim_eval_api.UpdateCaseResultRequest_FAILED, sim_eval_api.UpdateCaseResultRequest_TERMINATED:
		ret = CaseNotPass
	default:
		ret = CaseUnknown
	}

	return ret
}

func (s *_simulationTaskManagerService) convertSimEngineStatusToJobStatus(status sim_eval_api.UpdateSimEngineStatusRequest_SimEngineStatus) JobStatus {
	var ret JobStatus

	switch status {
	case sim_eval_api.UpdateSimEngineStatusRequest_READY:
		ret = JobNotStarted
	case sim_eval_api.UpdateSimEngineStatusRequest_STARTED:
		ret = JobRunning
	case sim_eval_api.UpdateSimEngineStatusRequest_SUCCESS:
		ret = JobSuccess
	case sim_eval_api.UpdateSimEngineStatusRequest_FAILED:
		ret = JobFail
	case sim_eval_api.UpdateSimEngineStatusRequest_TERMINATED:
		ret = JobTerminated
	default:
		ret = JobRunning
	}

	return ret
}

func (s *_simulationTaskManagerService) isJobCompleted(status JobStatus) bool {
	return status == JobSuccess || status == JobFail || status == JobTerminated
}

func (s *_simulationTaskManagerService) deleteSimulationCaseK8SResource(ctx context.Context, taskID, caseID uint64) error {
	job, err := s.ensureSimulationJob(ctx, model.FindSimulationJobFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
		CaseID: &auth_filter.UInt64Field{Eq: &caseID},
	})
	if err != nil {
		return err
	}

	return s.deleteJobResource(ctx, job)
}

func (s *_simulationTaskManagerService) deleteJobResource(ctx context.Context, job *dao.SimulationJob) error {
	// TODO: the pod resource created by the job will terminate automatically when the production is completely ready.
	_ = s.jobManager.k8sClient.DeleteJob(ctx, constant.DefaultNamespace, job.JobName)

	_ = s.jobManager.k8sClient.DeleteService(ctx, constant.DefaultNamespace, job.ServiceName)

	return nil
}
