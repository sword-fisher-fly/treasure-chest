package service

import (
	"context"
	"encoding/json"
	"time"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
)

type DBEvalConfig struct {
	ID      string `json:"id"`
	Name    string `json:"name"`
	Options []struct {
		ID      string `json:"id"`
		Name    string `json:"name"`
		Checked bool   `json:"checked"`
	} `json:"options"`
}

func (s *_simulationTaskManagerService) GetEvaluationConfig(ctx context.Context, req *sim_eval_api.GetEvaluationConfigRequest) (*sim_eval_api.GetEvaluationConfigReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	filter := model.FindEvalConfigFilter{
		ID: &auth_filter.UInt64Field{Eq: &req.Id},
	}

	ret, err := s.evalConfigModel.GetEvalConfig(ctx, filter)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	var evalConfigs []*DBEvalConfig
	if err := json.Unmarshal(ret.Config, &evalConfigs); err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	reply := &sim_eval_api.GetEvaluationConfigReply{
		Config: &sim_eval_api.EvaluationConfig{
			Sections: make([]*sim_eval_api.EvaluationConfig_Section, len(evalConfigs)),
		},
	}

	for i, c := range evalConfigs {
		reply.Config.Sections[i] = &sim_eval_api.EvaluationConfig_Section{
			Id:    c.ID,
			Name:  c.Name,
			Items: make([]*sim_eval_api.EvaluationConfig_Option, len(c.Options)),
		}

		for j, o := range c.Options {
			reply.Config.Sections[i].Items[j] = &sim_eval_api.EvaluationConfig_Option{
				Id:      o.ID,
				Name:    o.Name,
				Checked: o.Checked,
			}
		}
	}

	return reply, nil
}

func (s *_simulationTaskManagerService) UpdateEvaluationConfig(ctx context.Context, req *sim_eval_api.UpdateEvaluationConfigRequest) (*sim_eval_api.UpdateEvaluationConfigReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	ret, err := s.ensureEvalConfig(ctx, req.GetId())
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	sections := req.GetConfig().GetSections()
	evalConf := make([]*DBEvalConfig, len(sections))

	for i, s := range sections {
		evalConf[i] = &DBEvalConfig{
			ID:   s.Id,
			Name: s.Name,
		}

		for _, o := range s.Items {
			evalConf[i].Options = append(evalConf[i].Options, struct {
				ID      string `json:"id"`
				Name    string `json:"name"`
				Checked bool   `json:"checked"`
			}{
				ID:      o.Id,
				Name:    o.Name,
				Checked: o.Checked,
			})
		}
	}

	data, err := json.Marshal(evalConf)
	if err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	ret.Config = data
	ret.UpdatedAt = time.Now().UnixMilli()

	if err := s.evalConfigModel.UpdateEvalConfigs(ctx, []*dao.EvalConfig{ret}); err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return &sim_eval_api.UpdateEvaluationConfigReply{}, nil
}

func (s *_simulationTaskManagerService) ListEvaluationConfigs(ctx context.Context, req *sim_eval_api.ListEvaluationConfigsRequest) (*sim_eval_api.ListEvaluationConfigsReply, error) {
	panic("not implemented")
}

func (s *_simulationTaskManagerService) NewEvaluationConfig(ctx context.Context, req *sim_eval_api.NewEvaluationConfigRequest) (*sim_eval_api.NewEvaluationConfigReply, error) {
	panic("not implemented")
}
