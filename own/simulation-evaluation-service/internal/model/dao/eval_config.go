package dao

import "gorm.io/datatypes"

type EvalConfig struct {
	ID        uint64 `gorm:"primaryKey"`
	Name      string
	Config    datatypes.JSON
	Status    int32
	TenantID  uint64
	CreatedAt int64 `gorm:"autoCreateTime:milli"`
	CreatedBy uint64
	UpdatedAt int64 `gorm:"autoUpdateTime:milli"`
	UpdatedBy uint64
}

func (EvalConfig) TableName() string {
	return "simulation_evaluation_config"
}
