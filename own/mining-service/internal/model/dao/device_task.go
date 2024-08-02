package dao

type DeviceTask struct {
	ID         uint64 `gorm:"primaryKey"`
	DeviceID   uint64
	TaskID     uint64
	DeviceSlot uint64
	Status     int32
	CreatedAt  int64 `gorm:"autoCreateTime:milli"`
	UpdatedAt  int64 `gorm:"autoUpdateTime:milli"`
}

type DeviceTaskExtra struct {
	DeviceTask
	LastMiningTime int64
}

func (DeviceTask) TableName() string {
	return "device_task"
}
