package dao

type TaskInfo struct {
	ID          uint64 `gorm:"primaryKey"`
	DeviceID    uint64
	TaskID      uint64
	StartTime   int64
	EndTime     int64
	Status      int32
	Progress    float64
	Path        string
	FaultReason string
	CreatedAt   int64 `gorm:"autoCreateTime:milli"`
	UpdatedAt   int64 `gorm:"autoUpdateTime:milli"`
}

func (TaskInfo) TableName() string {
	return "task_info"
}
