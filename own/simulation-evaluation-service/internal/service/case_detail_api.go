package service

import (
	"context"
	"encoding/json"
	"fmt"
	"math"
	"strconv"
	"strings"
	"time"

	"gitlab.senseauto.com/beacon/app/common-go/auth"
	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	common_api "gitlab.senseauto.com/beacon/app/proto/api/common"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	v2x_device_api "gitlab.senseauto.com/beacon/app/proto/api/v2x-device/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/service/helper"
)

func (s *_simulationTaskManagerService) ListScenarioDataSources(ctx context.Context, req *sim_eval_api.ListScenarioDataSourcesRequest) (*sim_eval_api.ListScenarioDataSourcesReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	crossNames, err := s.caseResultModel.FindScenarioSourcesByTaskID(ctx, model.FindCaseResultFilter{
		TaskID:   &auth_filter.UInt64Field{Eq: &req.Id},
		TenantID: &auth_filter.UInt64Field{Eq: &userInfo.TenantID},
	})

	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return &sim_eval_api.ListScenarioDataSourcesReply{
		CrossNames: crossNames,
	}, nil
}

func (s *_simulationTaskManagerService) ListSimulationCaseResults(ctx context.Context, req *sim_eval_api.ListSimulationCaseResultsRequest) (*sim_eval_api.ListSimulationCaseResultsReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	deletedTaskStatus := int32(-1)

	task, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{
		ID:         &auth_filter.UInt64Field{Eq: &req.Id},
		TaskStatus: &auth_filter.Int32Field{NotIn: &[]int32{deletedTaskStatus}},
	})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	filter := model.FindCaseResultFilter{
		TaskID:   &auth_filter.UInt64Field{Eq: &req.Id},
		TenantID: &auth_filter.UInt64Field{Eq: &userInfo.TenantID},
		Offset:   req.GetPage().GetOffset(),
		Limit:    req.GetPage().GetLimit(),
	}

	if req.GetScenarioDataSource() != "" {
		filter.CrossName = &auth_filter.StringField{Eq: &req.ScenarioDataSource}
	}

	caseStatuses := s.convertCaseStatuses(req.GetSimCaseResults())
	jobStatuses := s.convertJobStatuses(req.GetSimJobStatuses())

	if len(caseStatuses) > 0 {
		filter.Status = &auth_filter.Int32Field{In: &caseStatuses}
	}

	if len(jobStatuses) > 0 {
		filter.JobStatus = &auth_filter.Int32Field{In: &jobStatuses}
	}

	count, err := s.caseResultModel.CountCaseResults(ctx, filter)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	page := &common_api.Page{
		Offset: req.GetPage().GetOffset(),
		Limit:  req.GetPage().GetLimit(),
		Total:  int32(count),
	}

	caseResults, err := s.caseResultModel.FindCaseResults(ctx, filter)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	ret := make([]*sim_eval_api.SimulationCaseDetail, 0, len(caseResults))

	casePositionMap, err := s.getCasePositions(ctx, TaskType(task.TaskType), caseResults)
	if err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	for _, c := range caseResults {
		caseRet, err := s.mappingCaseResultFromDatabase(c)
		if err != nil {
			return nil, cmerror.InternalServerError.WithError(err)
		}

		if task.TaskType == int32(TaskTypeRoadTest) {
			if v, ok := casePositionMap[c.ID]; ok {
				caseRet.Position = v
			}
		}

		ret = append(ret, caseRet)
	}

	return &sim_eval_api.ListSimulationCaseResultsReply{
		Items: ret,
		Page:  page,
	}, nil
}

func (s *_simulationTaskManagerService) GetCaseResultEvaluation(ctx context.Context, req *sim_eval_api.GetCaseResultEvaluationRequest) (*sim_eval_api.GetCaseResultEvaluationReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	filter := model.FindCaseEvalFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &req.TaskId},
		CaseID: &auth_filter.UInt64Field{Eq: &req.CaseId},
	}

	ret, err := s.caseEvalModel.GetCaseEval(ctx, filter)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	// TODO: if the case has not been evaluated, then execute the `matrix` script to evaluate it.
	// if ret == nil {

	// }

	return &sim_eval_api.GetCaseResultEvaluationReply{
		EvalResult: ret.Comment,
	}, nil
}

// ////////////////////////////////////////
//
//	Private Method
//
// ////////////////////////////////////////
func (s *_simulationTaskManagerService) getCasePositions(ctx context.Context, taskType TaskType, cs []*dao.CaseResult) (map[uint64]*common_api.Position, error) {
	positionMap := make(map[uint64]*common_api.Position)

	if len(cs) == 0 {
		return positionMap, nil
	}

	if taskType == TaskTypeScenarioTest {
		mecNos := make([]string, 0, len(cs))

		for _, c := range cs {
			mecNos = append(mecNos, fmt.Sprintf("%d", c.DeviceID))
		}

		mecRes, err := helper.ListMecs(ctx, &v2x_device_api.ListMecRequest{
			MecNos:   mecNos,
			PageNum:  int32(1),
			PageSize: int32(len(mecNos)),
		})
		if err != nil {
			return nil, err
		}

		for _, m := range mecRes.GetData().GetMecs() {
			mecNo, err := strconv.ParseUint(m.MecNo, 10, 64)
			if err != nil {
				return nil, err
			}

			positionMap[mecNo] = &common_api.Position{
				Latitude:  m.Latitude,
				Longitude: m.Longitude,
			}
		}

		return positionMap, nil
	}

	// TODO:
	ret, err := helper.ListCrosses(ctx, &v2x_device_api.ListCrossRequest{
		PageNum:  int32(1),
		PageSize: constant.MaxPageLimit,
	})
	if err != nil {
		return nil, err
	}

	for _, c := range ret.Data.GetCrossList() {
		crossID, err := strconv.ParseUint(c.CrossNo, 10, 64)
		if err != nil {
			return nil, err
		}

		positionMap[crossID] = &common_api.Position{
			Latitude:  c.Latitude,
			Longitude: c.Longitude,
		}
	}

	return positionMap, nil
}

func (s *_simulationTaskManagerService) convertCaseStatuses(crs []sim_eval_api.SimulationCaseDetail_CaseResult) []int32 {
	var caseStatuses []int32

	for _, cs := range crs {
		switch cs {
		case sim_eval_api.SimulationCaseDetail_PASS:
			caseStatuses = append(caseStatuses, int32(CasePass))
		case sim_eval_api.SimulationCaseDetail_NOT_PASS:
			caseStatuses = append(caseStatuses, int32(CaseNotPass))
		default: // unknown
			caseStatuses = append(caseStatuses, int32(CaseNotStarted), int32(CaseStarted), int32(CaseUnknown))
		}
	}

	return caseStatuses
}

func (s *_simulationTaskManagerService) convertJobStatuses(statues []sim_eval_api.SimulationCaseDetail_JobStatus) []int32 {
	var jobStatuses []int32

	for _, js := range statues {
		switch js {
		case sim_eval_api.SimulationCaseDetail_UNSTARTED:
			jobStatuses = append(jobStatuses, int32(JobNotStarted))
		case sim_eval_api.SimulationCaseDetail_RUNNING:
			jobStatuses = append(jobStatuses, int32(JobRunning))
		case sim_eval_api.SimulationCaseDetail_SUCCESS:
			jobStatuses = append(jobStatuses, int32(JobSuccess))
		case sim_eval_api.SimulationCaseDetail_FAIL:
			jobStatuses = append(jobStatuses, int32(JobFail))
		case sim_eval_api.SimulationCaseDetail_TERMINATED:
			jobStatuses = append(jobStatuses, int32(JobTerminated))
		default:
		}
	}

	return jobStatuses
}

func (s *_simulationTaskManagerService) mappingCaseResultFromDatabase(c *dao.CaseResult) (*sim_eval_api.SimulationCaseDetail, error) {
	scenarioTag, err := s.parseScenarioTag(c)
	if err != nil {
		return nil, err
	}

	caseDetail := &sim_eval_api.SimulationCaseDetail{
		Id:           c.ID,
		ScenarioName: &c.CaseName,
		// ScenarioType:       c.ScenarioType, // how to define it?
		ScenarioTag:        scenarioTag,
		SimCaseResult:      s.mappingCaseResultToProto(CaseStatus(c.Status)),
		SimJobStatus:       s.mappingJobStatusToProto(JobStatus(c.JobStatus)),
		ScenarioDataSource: c.CrossName,
		CostTime:           s.calculateCaseJobExecutionTime(c),
		Mileage:            c.CaseDistance,
		HmiPath:            c.HmiPath,
		LogPath:            &c.LogPath,
	}

	if c.CaseName != "" {
		caseDetail.ScenarioName = &c.CaseName
	}

	if c.LogPath != "" {
		caseDetail.LogPath = &c.LogPath
	}

	if c.IsTransitiveCase == 1 {
		isTransitiveCase := true
		caseDetail.IsTransitive = &isTransitiveCase
	}

	return caseDetail, nil
}

func (s *_simulationTaskManagerService) parseScenarioTag(c *dao.CaseResult) (string, error) {
	var caseTags []*CaseTag

	if err := json.Unmarshal(c.CaseTags, &caseTags); err != nil {
		return "", err
	}

	var names []string

	namesMap := make(map[string]struct{})

	for _, c := range caseTags {
		if _, ok := namesMap[c.Name]; !ok {
			names = append(names, c.Name)
			continue
		}

		namesMap[c.Desc] = struct{}{}
	}

	scenarioTag := strings.Join(names, "|")

	// To avoid the concatenate `scenarioTag` to be too long.
	if len(scenarioTag) > constant.MaxScenarioTagSize {
		scenarioTag = scenarioTag[:constant.MaxScenarioTagSize]
	}

	return scenarioTag, nil
}

func (s *_simulationTaskManagerService) calculateCaseJobExecutionTime(c *dao.CaseResult) uint64 {
	if c.StartedTime > 0 && c.FinishedTime > 0 {
		return uint64(c.FinishedTime-c.StartedTime) / 1000
	}

	if c.StartedTime > 0 {
		return uint64(time.Now().UnixMilli()-c.StartedTime) / 1000
	}

	return uint64(math.Ceil(c.PreCaseTime))
}
