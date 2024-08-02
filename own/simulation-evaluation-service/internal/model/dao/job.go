package dao

type SimulationJob struct {
	ID          uint64 `gorm:"primaryKey"`
	TaskID      uint64
	CaseID      uint64
	JobName     string
	ServiceName string
	Status      int32
	Desc        string
	CreatedAt   int64 `gorm:"autoCreateTime:milli"`
	CreatedBy   uint64
	UpdatedAt   int64 `gorm:"autoUpdateTime:milli"`
	UpdatedBy   uint64
}

func (SimulationJob) TableName() string {
	return "simulation_job"
}
