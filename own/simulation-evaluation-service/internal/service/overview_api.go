package service

import (
	"context"
	"encoding/json"
	"fmt"

	"gitlab.senseauto.com/beacon/app/common-go/auth"
	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmlib "gitlab.senseauto.com/beacon/app/common-go/lib"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	common_api "gitlab.senseauto.com/beacon/app/proto/api/common"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	v2x_device_api "gitlab.senseauto.com/beacon/app/proto/api/v2x-device/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/service/helper"
	"google.golang.org/protobuf/types/known/timestamppb"
)

func (s *_simulationTaskManagerService) AnalysizeSimulationTask(ctx context.Context, req *sim_eval_api.AnalysizeSimulationTaskRequest) (*sim_eval_api.AnalysizeSimulationTaskReply, error) {
	logger := cmlog.Extract(ctx)

	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	task, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{
		ID:       &auth_filter.UInt64Field{Eq: &req.Id},
		TenantID: &auth_filter.UInt64Field{Eq: &userInfo.TenantID},
	})
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	totalCount, err := s.caseResultModel.CountCaseResults(ctx, model.FindCaseResultFilter{TaskID: &auth_filter.UInt64Field{Eq: &task.ID}})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	page := &common_api.Page{
		Offset: req.GetPage().GetOffset(),
		Limit:  req.GetPage().GetLimit(),
		Total:  int32(totalCount),
	}

	logger.Debugf("[AnalysizeSimulationTask] road test task: %v", task.TaskType)

	if task.TaskType == int32(TaskTypeRoadTest) {
		return s.analysizeRoadTestSimulationTask(ctx, task.ID, page)
	}

	return s.analysizeScenarioSimulationTask(ctx, task.ID, page)
}

// Deprecated: use the API defined in the `simcase_business_service` instead.
func (s *_simulationTaskManagerService) OverviewScenarioPrediction(ctx context.Context, req *sim_eval_api.OverviewScenarioPredictionRequest) (*sim_eval_api.OverviewScenarioPredictionReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	return &sim_eval_api.OverviewScenarioPredictionReply{
		PredictedTotalTime:    float64(0),
		PredictedTotalMileage: float64(0),
	}, nil
}

func (s *_simulationTaskManagerService) CheckVehicleModelSimulationTask(ctx context.Context, req *sim_eval_api.CheckVehicleModelSimulationTaskRequest) (*sim_eval_api.CheckVehicleModelSimulationTaskReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	// FIXME: no `tenant_id` scope limitation.
	modelTaskMap, err := s.taskModel.CheckVehicleModelSimulationTask(ctx, req.GetModelIds())
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return &sim_eval_api.CheckVehicleModelSimulationTaskReply{
		ModelTaskExistMap: modelTaskMap,
	}, nil
}

func (s *_simulationTaskManagerService) GetPresignedHMIURL(ctx context.Context, req *sim_eval_api.GetPresignedHMIURLRequest) (*sim_eval_api.GetPresignedHMIURLReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	ret, err := s.ensureHmiPath(ctx, req.GetHmiPath(), userInfo.TenantID)
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	preSignedURL, err := preSignURL(ctx, req.GetHmiPath())
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	return &sim_eval_api.GetPresignedHMIURLReply{
		Item: &sim_eval_api.DownloadFileInfo{
			Name:         ret.CaseName,
			Path:         req.GetHmiPath(),
			PreSignedUrl: preSignedURL,
			ModifiedTime: timestamppb.New(cmlib.FromMilliSeconds(ret.UpdatedAt)),
			FileType:     "file",
		},
	}, nil
}

func (s *_simulationTaskManagerService) GetPresignedLogURL(ctx context.Context, req *sim_eval_api.GetPresignedLogURLRequest) (*sim_eval_api.GetPresignedLogURLReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	name, updateAt, err := s.ensureLogPath(ctx, req.GetLogPath(), req.GetTaskType(), userInfo.TenantID)
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	logURL, err := preSignURL(ctx, req.GetLogPath())
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	return &sim_eval_api.GetPresignedLogURLReply{
		Item: &sim_eval_api.DownloadFileInfo{
			Name:         name,
			Path:         req.GetLogPath(),
			PreSignedUrl: logURL,
			ModifiedTime: timestamppb.New(cmlib.FromMilliSeconds(updateAt)),
			FileType:     "file",
		},
	}, nil
}

func (s *_simulationTaskManagerService) AggregateSimulationTaskStatistic(ctx context.Context, req *sim_eval_api.AggregateSimulationTaskStatisticRequest) (*sim_eval_api.AggregateSimulationTaskStatisticReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	// FIXME: does it need to implement the `tenant_id` scope limitation?
	ret, err := s.taskModel.AggregateSimulationTask(ctx)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return ret, nil
}

func (s *_simulationTaskManagerService) CheckCaseGroupIDsInUse(ctx context.Context, req *sim_eval_api.CheckCaseGroupIDsInUseRequest) (*sim_eval_api.CheckCaseGroupIDsInUseReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	// FIXME: does it need to implement the `tenant_id` scope limitation?
	if len(req.GetCaseGroupIds()) == 0 {
		return nil, errEmptyCaseGroupIDs
	}

	caseGroupIDMap, err := s.taskModel.CheckCasegroupsInUse(ctx, req.GetCaseGroupIds())
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return &sim_eval_api.CheckCaseGroupIDsInUseReply{
		CaseGroupResult: caseGroupIDMap,
	}, nil
}

func (s *_simulationTaskManagerService) GetSummaryCaseUsage(ctx context.Context, req *sim_eval_api.GetSummaryCaseUsageRequest) (*sim_eval_api.GetSummaryCaseUsageReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	// FIXME: does it need to implement the `tenant_id` scope limitation?
	if len(req.GetCaseIds()) == 0 {
		return nil, errEmptyCaseIDs
	}

	caseIDMap, err := s.caseResultModel.SummaryCaseResultCount(ctx, req.GetCaseIds())
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return &sim_eval_api.GetSummaryCaseUsageReply{
		CaseResult: caseIDMap,
	}, nil
}

// //////////////////////////////////////////////
//
//	Internal Methods
//
// //////////////////////////////////////////////
func (s *_simulationTaskManagerService) analysizeScenarioSimulationTask(ctx context.Context, taskID uint64, page *common_api.Page) (*sim_eval_api.AnalysizeSimulationTaskReply, error) {
	ret, err := s.caseResultModel.SummaryCaseResultsByDeviceID(ctx, model.FindCaseResultFilter{TaskID: &auth_filter.UInt64Field{Eq: &taskID}})
	if err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	if len(ret) == 0 {
		return &sim_eval_api.AnalysizeSimulationTaskReply{
			TaskType: sim_eval_api.SimulationTask_TASK_TYPE_SCENARIO_TEST,
			Page:     page,
		}, nil
	}

	// TODO:
	mecNos := make([]string, 0, len(ret))
	deviceIDs := make([]uint64, 0, len(ret))

	for k := range ret {
		mecNos = append(mecNos, fmt.Sprintf("%d", k))
		deviceIDs = append(deviceIDs, k)
	}

	mecRes, err := helper.ListMecs(ctx, &v2x_device_api.ListMecRequest{
		MecNos:   mecNos,
		PageNum:  int32(1),
		PageSize: int32(len(mecNos)),
	})
	if err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	mecPostions := make(map[string]*common_api.Position, len(mecNos))
	for _, m := range mecRes.GetData().GetMecs() {
		mecPostions[m.MecNo] = &common_api.Position{
			Latitude:  m.Latitude,
			Longitude: m.Longitude,
		}
	}

	caseFailMap, err := s.caseResultModel.SummaryFailCaseByDeviceID(ctx, model.FindCaseResultFilter{
		TaskID:   &auth_filter.UInt64Field{Eq: &taskID},
		DeviceID: &auth_filter.UInt64Field{In: &deviceIDs},
	})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	items := make([]*sim_eval_api.AnalysizeSimulationTaskReply_DataSourceInfo, 0, len(ret))

	for k, v := range ret {
		position := mecPostions[fmt.Sprintf("%d", v.DeviceID)]

		item := &sim_eval_api.AnalysizeSimulationTaskReply_DataSourceInfo{
			DeviceId:         k,
			CrossName:        v.CrossName,
			Position:         position,
			TotalCase:        s.convertToUInt64Ptr(v.TotalCaseCount),
			TotalSuccessCase: s.convertToUInt64Ptr(v.TotalSuccessCase),
			TotalFailCase:    s.convertToUInt64Ptr(v.TotalFailCase),
			TotalUnreadyCase: s.convertToUInt64Ptr(v.TotalReadyCase),
			TotalRunningCase: s.convertToUInt64Ptr(v.TotalRunningCase),
		}

		if caseFailMap != nil {
			item.CaseFailSum = caseFailMap[k]
		}

		items = append(items, item)
	}

	return &sim_eval_api.AnalysizeSimulationTaskReply{
		Items:    items,
		TaskType: sim_eval_api.SimulationTask_TASK_TYPE_SCENARIO_TEST,
		Page:     page,
	}, nil
}

func (s *_simulationTaskManagerService) analysizeRoadTestSimulationTask(ctx context.Context, taskID uint64, page *common_api.Page) (*sim_eval_api.AnalysizeSimulationTaskReply, error) {
	caseResults, err := s.caseResultModel.FindCaseResults(ctx, model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &taskID},
	})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	positionMap, err := s.getCasePositions(ctx, TaskTypeRoadTest, caseResults)
	if err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	items := make([]*sim_eval_api.AnalysizeSimulationTaskReply_DataSourceInfo, 0, len(caseResults))

	for _, c := range caseResults {
		isTransitive := c.IsTransitiveCase == 1

		item := &sim_eval_api.AnalysizeSimulationTaskReply_DataSourceInfo{
			DeviceId:     c.DeviceID,
			CrossId:      c.CrossID,
			CrossName:    c.CrossName,
			CrossType:    v2x_device_api.CrossType(c.CrossType),
			Position:     positionMap[c.CrossID],
			IsTransitive: &isTransitive,
		}

		if c.Result != "" && c.Result != "success" {
			reason := c.Result
			item.FailedReason = &reason
		}

		var tags []*CaseTag
		if err := json.Unmarshal(c.CaseTags, &tags); err != nil {
			return nil, cmerror.InternalServerError.WithError(err)
		}

		for _, t := range tags {
			item.Tags = append(item.Tags, t.Name)
		}

		items = append(items, item)
	}

	return &sim_eval_api.AnalysizeSimulationTaskReply{
		Items:    items,
		TaskType: sim_eval_api.SimulationTask_TASK_TYPE_ROAD_TEST,
		Page:     page,
	}, nil
}

func (s *_simulationTaskManagerService) convertToUInt64Ptr(v int32) *uint64 {
	if v < 0 {
		return nil
	}

	ret := uint64(v)

	return &ret
}

func (s *_simulationTaskManagerService) ensureLogPath(ctx context.Context, logPath string, taskType sim_eval_api.SimulationTask_TaskType, tenantID uint64) (string, int64, error) {
	if logPath == "" {
		return "", 0, errLogPathEmpty
	}

	if taskType == sim_eval_api.SimulationTask_TASK_TYPE_ROAD_TEST {
		ret, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{
			LogPath:  &auth_filter.StringField{Eq: &logPath},
			TenantID: &auth_filter.UInt64Field{Eq: &tenantID},
		})
		if err != nil {
			return "", 0, err
		}

		return ret.Name, ret.UpdatedAt, nil
	}

	ret, err := s.ensureCaseResult(ctx, model.FindCaseResultFilter{
		LogPath:  &auth_filter.StringField{Eq: &logPath},
		TenantID: &auth_filter.UInt64Field{Eq: &tenantID},
	})
	if err != nil {
		return "", 0, err
	}

	return ret.CaseName, ret.UpdatedAt, nil
}

func (s *_simulationTaskManagerService) ensureHmiPath(ctx context.Context, hmiPath string, tenantID uint64) (*dao.CaseResult, error) {
	if hmiPath == "" {
		return nil, cmerror.BadRequest.WithMessage("empty hmi_path")
	}

	return s.ensureCaseResult(ctx, model.FindCaseResultFilter{
		HmiPath:  &auth_filter.StringField{Eq: &hmiPath},
		TenantID: &auth_filter.UInt64Field{Eq: &tenantID},
	})
}

func (s *_simulationTaskManagerService) ensureCaseResult(ctx context.Context, filter model.FindCaseResultFilter) (*dao.CaseResult, error) {
	rets, err := s.caseResultModel.FindCaseResults(ctx, filter)
	if err != nil {
		return nil, err
	}

	if len(rets) == 0 {
		return nil, cmerror.NotFound
	}

	return rets[0], nil
}

// func (s *_simulationTaskManagerService) ensureSimulationTask(ctx context.Context, filter model.FindSimulationTaskFilter) (*dao.SimulationTask, error) {
// 	rets, err := s.taskModel.FindSimulationTasks(ctx, filter)
// 	if err != nil {
// 		return nil, err
// 	}

// 	if len(rets) == 0 {
// 		return nil, cmerror.NotFound
// 	}

// 	return rets[0], nil
// }
