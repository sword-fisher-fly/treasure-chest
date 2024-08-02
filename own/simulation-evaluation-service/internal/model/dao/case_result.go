package dao

import "gorm.io/datatypes"

type CaseResult struct {
	ID               uint64 `gorm:"primaryKey"`
	ModelID          uint64
	TaskID           uint64
	CaseSeqNo        int32
	IsTransitiveCase int32
	CaseID           uint64
	CaseName         string
	CaseTags         datatypes.JSON
	CasePath         string
	DeviceID         uint64
	CrossID          uint64
	CrossName        string
	CrossType        int32
	Count            uint64
	PreCaseDistance  float64
	PreCaseTime      float64
	CaseDistance     float64
	CaseTime         float64
	CaseFailType     string
	HmiPath          string
	LogPath          string
	Result           string
	Report           string
	Status           int32
	JobStatus        int32
	StartedTime      int64
	FinishedTime     int64
	TenantID         uint64
	CreatedAt        int64 `gorm:"autoCreateTime:milli"`
	CreatedBy        uint64
	UpdatedAt        int64 `gorm:"autoUpdateTime:milli"`
	UpdatedBy        uint64
}

func (CaseResult) TableName() string {
	return "simulation_case_result"
}
