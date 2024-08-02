package dao

import "gorm.io/datatypes"

type SimulationTask struct {
	ID              uint64 `gorm:"primaryKey"`
	Name            string
	TaskType        int32
	TaskStyle       int32
	ModelID         uint64
	StartTime       int64
	EndTime         int64
	EnvArguments    datatypes.JSON
	RegisterHost    string
	TaskStatus      int32
	CaseGroupIDs    datatypes.JSON
	TotalCaseCount  int32
	PredictMileage  float64
	PredictTimeCost float64
	AreaName        string
	Area            string
	CaseStartTime   int64
	CaseEndTime     int64
	LogPath         string
	Count           int32
	Desc            string
	IsAnalysized    int32
	ApprovalStatus  int32
	TenantID        uint64
	CreatedAt       int64 `gorm:"autoCreateTime:milli"`
	CreatedBy       uint64
	UpdatedAt       int64 `gorm:"autoUpdateTime:milli"`
	UpdatedBy       uint64
}

type SimulationTaskExtra struct {
	SimulationTask
	CaseGenJobID uint64
}

type SimulationTaskSummary struct {
	TotalModels   int32
	TotalCompany  int32
	TotalTasks    int32
	TaskHistogram map[string]int32
}

func (SimulationTask) TableName() string {
	return "simulation_task"
}
