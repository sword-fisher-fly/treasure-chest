package launchmodel

import (
	"context"

	v1 "gitlab.senseauto.com/beacon/app/vehicle-model-service/api/launchmodel/v1"
)

type ILaunchModelV1 interface {
	LaunchModel(ctx context.Context, req *v1.LaunchVehicleModelReq) (res *v1.LaunchVehicleModelRes, err error)
}
