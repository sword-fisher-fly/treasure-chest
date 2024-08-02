package dao

type RoadSimCaseGenJob struct {
	ID           uint64 `gorm:"primaryKey"`
	TaskID       uint64
	CaseGenJobID uint64
	Status       int32
	FailReason   string
	LogPath      string
	CreatedAt    int64 `gorm:"autoCreateTime:milli"`
	UpdatedAt    int64 `gorm:"autoUpdateTime:milli"`
}

func (RoadSimCaseGenJob) TableName() string {
	return "road_sim_case_gen_job"
}
