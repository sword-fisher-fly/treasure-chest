package dao

type Domain struct {
	ID        uint64 `gorm:"primaryKey"`
	Company   string
	ModelID   uint64
	Domain    string
	Status    int32
	TenantID  uint64
	CreatedAt int64 `gorm:"autoCreateTime:milli"`
	CreatedBy uint64
	UpdatedAt int64 `gorm:"autoUpdateTime:milli"`
	UpdatedBy uint64
}

func (Domain) TableName() string {
	return "vehicle_model_domain"
}
