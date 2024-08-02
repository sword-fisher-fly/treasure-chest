package dao

type CaseEval struct {
	ID        uint64 `gorm:"primaryKey"`
	TaskID    uint64
	CaseID    uint64
	Comment   string
	TenantID  uint64
	CreatedAt int64 `gorm:"autoCreateTime:milli"`
	CreatedBy uint64
	UpdatedAt int64 `gorm:"autoUpdateTime:milli"`
	UpdatedBy uint64
}

func (CaseEval) TableName() string {
	return "simulation_case_evaluation"
}
