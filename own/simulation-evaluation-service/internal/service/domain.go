package service

import (
	"context"
	"net"
	"net/url"
	"time"

	"gitlab.senseauto.com/beacon/app/common-go/auth"
	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	common_api "gitlab.senseauto.com/beacon/app/proto/api/common"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
)

type CallbackParam struct {
	TaskID     uint64
	CaseID     uint64
	ModelID    uint64
	ScenarioID uint64
}

// Experimental: use the `model_host` value specified in the config file as the model domain for all the companies.
func (s *_simulationTaskManagerService) ListVehicleModelCloudDomains(ctx context.Context, req *sim_eval_api.ListVehicleModelCloudDomainsRequest) (*sim_eval_api.ListVehicleModelCloudDomainsReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	page := &common_api.Page{
		Offset: req.GetPage().GetOffset(),
		Limit:  req.GetPage().GetLimit(),
		Total:  int32(1),
	}

	ret := []*sim_eval_api.ListVehicleModelCloudDomainsReply_VehicleModelCloudDomain{
		{
			RegisterHost: s.config.ExternalModelHost,
		},
	}

	return &sim_eval_api.ListVehicleModelCloudDomainsReply{
		Items: ret,
		Page:  page,
	}, nil
}

// TODO: hardcode the model domain specified as `model_host` in the config file for every vehicle model.
func (s *_simulationTaskManagerService) GetVehicleModelCloudDomain(ctx context.Context, req *sim_eval_api.GetVehicleModelCloudDomainRequest) (*sim_eval_api.GetVehicleModelCloudDomainReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, err
	}

	return &sim_eval_api.GetVehicleModelCloudDomainReply{
		Id:           req.GetId(),
		Company:      "",
		TenantId:     userInfo.TenantID,
		RegisterHost: s.config.ExternalModelHost,
	}, nil
}

// func (s *_simulationTaskManagerService) ListVehicleModelCloudDomains(ctx context.Context, req *sim_eval_api.ListVehicleModelCloudDomainsRequest) (*sim_eval_api.ListVehicleModelCloudDomainsReply, error) {
// 	_, err := s.enforcer.Enforce(ctx, req)
// 	if err != nil {
// 		return nil, err
// 	}

// 	userInfo, err := auth.ExtractUserInfoHeader(ctx)
// 	if err != nil {
// 		return nil, err
// 	}

// 	filter := model.FindVehicleModelDomainFilter{
// 		TenantID: &auth_filter.UInt64Field{Eq: &userInfo.TenantID},
// 		Offset:   req.GetPage().GetOffset(),
// 		Limit:    req.GetPage().GetLimit(),
// 	}

// 	count, err := s.domainModel.CountVehicleModelDomains(ctx, filter)
// 	if err != nil {
// 		return nil, cmerror.BadRequest.WithError(err)
// 	}

// 	page := &common_api.Page{
// 		Offset: req.GetPage().GetOffset(),
// 		Limit:  req.GetPage().GetLimit(),
// 		Total:  int32(count),
// 	}

// 	domains, err := s.domainModel.FindVehicleModelDomains(ctx, filter)
// 	if err != nil {
// 		return nil, cmerror.BadRequest.WithError(err)
// 	}

// 	ret := make([]*sim_eval_api.ListVehicleModelCloudDomainsReply_VehicleModelCloudDomain, 0, len(domains))
// 	for _, d := range domains {
// 		ret = append(ret, s.mappingVehicleModelDomains(d))
// 	}

// 	return &sim_eval_api.ListVehicleModelCloudDomainsReply{
// 		Items: ret,
// 		Page:  page,
// 	}, nil
// }

// func (s *_simulationTaskManagerService) GetVehicleModelCloudDomain(ctx context.Context, req *sim_eval_api.GetVehicleModelCloudDomainRequest) (*sim_eval_api.GetVehicleModelCloudDomainReply, error) {
// 	_, err := s.enforcer.Enforce(ctx, req)
// 	if err != nil {
// 		return nil, err
// 	}

// 	model, err := s.ensureVehicleModel(ctx, req.GetId())
// 	if err != nil {
// 		return nil, cmerror.ErrAccessMySQL.WithError(err)
// 	}

// 	return &sim_eval_api.GetVehicleModelCloudDomainReply{
// 		Id:           model.ID,
// 		Company:      model.Company,
// 		TenantId:     model.TenantID,
// 		RegisterHost: model.Domain,
// 	}, nil
// }

func (s *_simulationTaskManagerService) IsVehicleModelCloudAvaliable(ctx context.Context, req *sim_eval_api.IsVehicleModelCloudAvaliableRequest) (*sim_eval_api.IsVehicleModelCloudAvaliableReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	remoteHostURL, err := url.Parse(req.GetDomain())
	if err != nil {
		return nil, err
	}

	conn, err := net.DialTimeout("tcp", remoteHostURL.Host, 3*time.Second)
	if err != nil {
		return nil, err
	}

	conn.Close()

	return &sim_eval_api.IsVehicleModelCloudAvaliableReply{IsConnected: true}, nil
}

//////////////////////////////////////////////
//
//  Internal Methods
//
//////////////////////////////////////////////

//nolint:unused
func (s *_simulationTaskManagerService) mappingVehicleModelDomains(m *dao.Domain) *sim_eval_api.ListVehicleModelCloudDomainsReply_VehicleModelCloudDomain {
	return &sim_eval_api.ListVehicleModelCloudDomainsReply_VehicleModelCloudDomain{
		Id:           m.ID,
		Company:      m.Company,
		TenantId:     m.TenantID,
		RegisterHost: m.Domain,
	}
}

//nolint:unused
func (s *_simulationTaskManagerService) ensureVehicleModel(ctx context.Context, id uint64) (*dao.Domain, error) {
	vehicleModel, err := s.domainModel.GetVehicleModelDomain(ctx, model.FindVehicleModelDomainFilter{
		ModelID: &auth_filter.UInt64Field{Eq: &id},
	})
	if err != nil {
		return nil, err
	}

	if vehicleModel == nil {
		return nil, cmerror.NotFound
	}

	return vehicleModel, nil
}
