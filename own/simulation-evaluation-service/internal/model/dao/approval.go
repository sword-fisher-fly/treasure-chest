package dao

type Approval struct {
	ID        uint64 `gorm:"primaryKey"`
	TaskID    uint64
	Name      string
	Comment   string
	Status    int32
	TenantID  uint64
	CreatedAt int64 `gorm:"autoCreateTime:milli"`
	CreatedBy uint64
	UpdatedAt int64 `gorm:"autoUpdateTime:milli"`
	UpdatedBy uint64
}

func (Approval) TableName() string {
	return "simulation_approval"
}
