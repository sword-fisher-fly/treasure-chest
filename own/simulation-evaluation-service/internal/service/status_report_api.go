package service

import (
	"context"
	"time"

	"gitlab.senseauto.com/beacon/app/common-go/client"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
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
		if err := s.deleteSimulationJobResource(ctx, req.GetTaskId(), req.GetCaseId()); err != nil {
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

func (s *_simulationTaskManagerService) UpdateCaseGenJobStatus(ctx context.Context, req *sim_eval_api.UpdateCaseGenJobStatusRequest) (*sim_eval_api.UpdateCaseGenJobStatusReply, error) {
	logger := cmlog.Extract(ctx)

	logger.Infof("[UpdateCaseGenJobStatus] req: %s", req)

	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	roadCaseGenJob, err := s.ensureRoadCaseGenJob(ctx, 0, req.GetJobId())
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	roadCaseGenJob.UpdatedAt = time.Now().UnixMilli()
	roadCaseGenJob.Status = int32(req.GetStatus())
	roadCaseGenJob.FailReason = req.GetFailReason()
	roadCaseGenJob.LogPath = req.GetLogPath()

	task, err := s.ensureSimulationTaskByTaskID(ctx, roadCaseGenJob.TaskID)
	if err != nil {
		return nil, err
	}

	task.TaskStatus = int32(s.convertRoadCaseGenJobStatuToTaskStatus(req.GetStatus()))
	task.UpdatedAt = time.Now().UnixMilli()

	_, err = client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{task}); err != nil {
			return nil, err
		}

		if err := s.roadCaseGenModel.UpdateRoadSimCaseGenJobs(ctx, []*dao.RoadSimCaseGenJob{roadCaseGenJob}); err != nil {
			return nil, err
		}
		return nil, nil
	})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return &sim_eval_api.UpdateCaseGenJobStatusReply{}, nil
}

// ////////////////////////////////////////////////////
//
//	Internal Methods
//
// ////////////////////////////////////////////////////
func (s *_simulationTaskManagerService) convertRoadCaseGenJobStatuToTaskStatus(status sim_eval_api.UpdateCaseGenJobStatusRequest_CaseGenJobStatus) TaskStatus {
	switch status {
	case sim_eval_api.UpdateCaseGenJobStatusRequest_NOT_STARTED, sim_eval_api.UpdateCaseGenJobStatusRequest_RUNNING:
		return TaskCaseGenerating
	case sim_eval_api.UpdateCaseGenJobStatusRequest_SUCCESS:
		return TaskEvalWaiting
	case sim_eval_api.UpdateCaseGenJobStatusRequest_FAILED:
		return TaskCaseGenerationFailed
	case sim_eval_api.UpdateCaseGenJobStatusRequest_TERMINATED:
		return TaskPaused
	default:
	}

	return TaskCaseGenerating
}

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
