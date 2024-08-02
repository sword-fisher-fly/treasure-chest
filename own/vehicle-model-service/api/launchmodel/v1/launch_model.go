package v1

import (
	"github.com/gogf/gf/v2/frame/g"
)

type LaunchVehicleModelReq struct {
	g.Meta     `path:"/launch-model" tags:"LaunchModel" method:"get" summary:"get launch model"`
	SimHost    string `v:"required"`
	TaskID     string `v:"required"`
	CaseID     string `v:"required"`
	ModelID    string `v:"required"`
	ScenarioID string
}

type LaunchVehicleModelRes struct {
	Ok         bool   `json:"ok"`
	SimHost    string `json:"sim_host"`
	TaskID     string `json:"task_id"`
	CaseID     string `json:"case_id"`
	ModelID    string `json:"model_id"`
	ScenarioID string `json:"sceranio_id"`
}
