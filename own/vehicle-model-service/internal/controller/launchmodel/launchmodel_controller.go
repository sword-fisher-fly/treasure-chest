package launchmodel

import (
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/api/launchmodel"
)

type ControllerV1 struct{}

func NewV1() launchmodel.ILaunchModelV1 {
	return &ControllerV1{}
}
