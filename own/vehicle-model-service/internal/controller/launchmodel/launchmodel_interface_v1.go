package launchmodel

import (
	"context"

	"github.com/gogf/gf/v2/frame/g"
	v1 "gitlab.senseauto.com/beacon/app/vehicle-model-service/api/launchmodel/v1"
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/model/entity"
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/service"
)

func (c *ControllerV1) LaunchModel(ctx context.Context, req *v1.LaunchVehicleModelReq) (res *v1.LaunchVehicleModelRes, err error) {
	// g.RequestFromCtx(ctx).Response.Write(&v1.LaunchVehicleModelRes{Ok: true})
	res = &v1.LaunchVehicleModelRes{
		Ok:         true,
		SimHost:    req.SimHost,
		TaskID:     req.TaskID,
		CaseID:     req.CaseID,
		ModelID:    req.ModelID,
		ScenarioID: req.ScenarioID,
	}

	err = service.Adaptor().StartAdaptor(ctx, &entity.AdaptorParam{
		SimHost:    req.SimHost,
		TaskID:     req.TaskID,
		CaseID:     req.CaseID,
		ModelID:    req.ModelID,
		ScenarioID: req.ScenarioID,
	})

	if err != nil {
		g.Log().Line().Errorf(ctx, "failed to start adaptor instance for %s:%s:%s", req.TaskID, req.CaseID, req.ModelID)

		return nil, err
	}

	g.Log().Line().Infof(ctx, "Launch adaptor instance for scenarioId:%s:taskId:%s:caseId:%s successfully", req.ScenarioID, req.TaskID, req.CaseID)

	return res, nil
}
