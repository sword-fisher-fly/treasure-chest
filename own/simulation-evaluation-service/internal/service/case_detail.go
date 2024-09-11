package service

import (
	"context"
	"encoding/json"
	"math"
	"strings"
	"time"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	common_api "gitlab.senseauto.com/beacon/app/proto/api/common"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
)

func (s *_simulationTaskManagerService) ListScenarioDataSources(ctx context.Context, req *sim_eval_api.ListScenarioDataSourcesRequest) (*sim_eval_api.ListScenarioDataSourcesReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	crossNames, err := s.caseResultModel.FindScenarioSourcesByTaskID(ctx, model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &req.Id},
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

	filter := model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &req.Id},
		Offset: req.GetPage().GetOffset(),
		Limit:  req.GetPage().GetLimit(),
	}

	if req.GetScenarioDataSource() != "" {
		filter.CrossName = &auth_filter.StringField{Eq: &req.ScenarioDataSource}
	}

	var caseStatuses []int32

	for _, cs := range req.GetSimCaseResults() {
		switch cs {
		case sim_eval_api.SimulationCaseDetail_PASS:
			caseStatuses = append(caseStatuses, int32(CasePass))
		case sim_eval_api.SimulationCaseDetail_NOT_PASS:
			caseStatuses = append(caseStatuses, int32(CaseNotPass))
		default: // unknown
			caseStatuses = append(caseStatuses, int32(CaseNotStarted), int32(CaseStarted), int32(CaseUnknown))
		}
	}

	var jobStatuses []int32

	for _, js := range req.GetSimJobStatuses() {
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

	for _, c := range caseResults {
		caseRet, err := s.mappingCaseResultFromDatabase(c)
		if err != nil {
			return nil, cmerror.InternalServerError.WithError(err)
		}

		ret = append(ret, caseRet)
	}

	return &sim_eval_api.ListSimulationCaseResultsReply{
		Items: ret,
		Page:  page,
	}, nil
}

//////////////////////////////////////////
//
//  Private Method
//
//////////////////////////////////////////

func (s *_simulationTaskManagerService) mappingCaseResultFromDatabase(c *dao.CaseResult) (*sim_eval_api.SimulationCaseDetail, error) {
	scenarioTag, err := s.parseScenarioTag(c)
	if err != nil {
		return nil, err
	}

	return &sim_eval_api.SimulationCaseDetail{
		Id:           c.ID,
		ScenarioName: c.CaseName,
		// ScenarioType:       c.ScenarioType, // how to define it?
		ScenarioTag:        scenarioTag,
		SimCaseResult:      s.mappingCaseResultToProto(CaseStatus(c.Status)),
		SimJobStatus:       s.mappingJobStatusToProto(JobStatus(c.JobStatus)),
		ScenarioDataSource: c.CrossName,
		CostTime:           s.calculateCaseJobExecutionTime(c),
		Mileage:            c.CaseDistance,
		HmiPath:            c.HmiPath,
		LogPath:            c.LogPath,
	}, nil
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
