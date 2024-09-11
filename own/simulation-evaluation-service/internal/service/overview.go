package service

import (
	"context"
	"fmt"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmlib "gitlab.senseauto.com/beacon/app/common-go/lib"
	"gitlab.senseauto.com/beacon/app/proto/api/common"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	v2x_device_api "gitlab.senseauto.com/beacon/app/proto/api/v2x-device/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/service/helper"
	"google.golang.org/protobuf/types/known/timestamppb"
)

func (s *_simulationTaskManagerService) AnalysizeSimulationTask(ctx context.Context, req *sim_eval_api.AnalysizeSimulationTaskRequest) (*sim_eval_api.AnalysizeSimulationTaskReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	task, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{ID: &auth_filter.UInt64Field{Eq: &req.Id}})
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	page := &common.Page{
		Offset: req.GetPage().GetOffset(),
		Limit:  req.GetPage().GetLimit(),
	}

	ret, err := s.caseResultModel.SummaryCaseResultsByDeviceID(ctx, model.FindCaseResultFilter{TaskID: &auth_filter.UInt64Field{Eq: &task.ID}})
	if err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	if len(ret) == 0 {
		return &sim_eval_api.AnalysizeSimulationTaskReply{
			Page: page,
		}, nil
	}

	page.Total = int32(len(ret))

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

	mecPostions := make(map[string]*common.Position, len(mecNos))
	for _, m := range mecRes.GetData().GetMecs() {
		mecPostions[m.MecNo] = &common.Position{
			Latitude:  m.Latitude,
			Longitude: m.Longitude,
		}
	}

	caseFailMap, err := s.caseResultModel.SummaryFailCaseByDeviceID(ctx, model.FindCaseResultFilter{
		TaskID:   &auth_filter.UInt64Field{Eq: &task.ID},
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
			TotalCase:        uint64(v.TotalCaseCount),
			TotalSuccessCase: uint64(v.TotalSuccessCase),
			TotalFailCase:    uint64(v.TotalFailCase),
			TotalUnreadyCase: uint64(v.TotalReadyCase),
			TotalRunningCase: uint64(v.TotalRunningCase),
		}

		if caseFailMap != nil {
			item.CaseFailSum = caseFailMap[k]
		}

		items = append(items, item)
	}

	return &sim_eval_api.AnalysizeSimulationTaskReply{
		Items: items,
		Page:  page,
	}, nil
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

	ret, err := s.ensureHmiPath(ctx, req.GetHmiPath())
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

	ret, err := s.ensureLogPath(ctx, req.GetLogPath())
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	logURL, err := preSignURL(ctx, req.GetLogPath())
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	return &sim_eval_api.GetPresignedLogURLReply{
		Item: &sim_eval_api.DownloadFileInfo{
			Name:         ret.CaseName,
			Path:         req.GetLogPath(),
			PreSignedUrl: logURL,
			ModifiedTime: timestamppb.New(cmlib.FromMilliSeconds(ret.UpdatedAt)),
			FileType:     "file",
		},
	}, nil
}

func (s *_simulationTaskManagerService) AggregateSimulationTaskStatistic(ctx context.Context, req *sim_eval_api.AggregateSimulationTaskStatisticRequest) (*sim_eval_api.AggregateSimulationTaskStatisticReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	ret, err := s.taskModel.AggregateSimulationTask(ctx)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return ret, nil
}

// //////////////////////////////////////////////
//
//	Internal Methods
//
// //////////////////////////////////////////////

func (s *_simulationTaskManagerService) ensureLogPath(ctx context.Context, logPath string) (*dao.CaseResult, error) {
	if logPath == "" {
		return nil, cmerror.BadRequest.WithMessage("empty log_path")
	}

	return s.ensureCaseResult(ctx, model.FindCaseResultFilter{LogPath: &auth_filter.StringField{Eq: &logPath}})
}

func (s *_simulationTaskManagerService) ensureHmiPath(ctx context.Context, hmiPath string) (*dao.CaseResult, error) {
	if hmiPath == "" {
		return nil, cmerror.BadRequest.WithMessage("empty hmi_path")
	}

	return s.ensureCaseResult(ctx, model.FindCaseResultFilter{HmiPath: &auth_filter.StringField{Eq: &hmiPath}})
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
