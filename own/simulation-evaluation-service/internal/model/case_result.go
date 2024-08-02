package model

import (
	"context"
	"errors"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gorm.io/gorm"
	"gorm.io/gorm/clause"
)

type CaseResultModel interface {
	GetCaseResult(context.Context, FindCaseResultFilter) (*dao.CaseResult, error)
	FindCaseResults(context.Context, FindCaseResultFilter) ([]*dao.CaseResult, error)
	CountCaseResults(context.Context, FindCaseResultFilter) (int64, error)
	InsertCaseResults(context.Context, []*dao.CaseResult) error
	UpdateCaseResults(context.Context, []*dao.CaseResult) error
	DeleteCaseResults(context.Context, FindCaseResultFilter) error

	FindScenarioSourcesByTaskID(context.Context, FindCaseResultFilter) ([]string, error)

	SummaryCaseResultsByTaskID(context.Context, FindCaseResultFilter) (map[uint64]*SummaryCaseResult, error)
	SummaryCaseResultsByDeviceID(context.Context, FindCaseResultFilter) (map[uint64]*SummaryCaseResult, error)
	SummaryFailCaseByDeviceID(context.Context, FindCaseResultFilter) (map[uint64]map[string]int32, error)
	SummaryTaskRemainTime(context.Context, FindCaseResultFilter) (map[uint64]float64, error)
	SummaryCaseResultCount(context.Context, []uint64) (map[uint64]uint64, error)
}

type SummaryCaseResult struct {
	TaskID              uint64
	DeviceID            uint64
	CrossName           string
	TotalCaseCount      int32
	TotalReadyCase      int32
	TotalRunningCase    int32
	TotalFailCase       int32
	TotalSuccessCase    int32
	TotalTerminatedCase int32
}

type SummaryCaseFail struct {
	TaskID       uint64
	DeviceID     uint64
	CrossName    string
	CaseFailType string
	Cnt          int32
}

type FindCaseResultFilter struct {
	ID        *auth_filter.UInt64Field
	CaseID    *auth_filter.UInt64Field
	DeviceID  *auth_filter.UInt64Field
	CrossID   *auth_filter.UInt64Field
	TaskID    *auth_filter.UInt64Field
	HmiPath   *auth_filter.StringField
	LogPath   *auth_filter.StringField
	CrossName *auth_filter.StringField
	Status    *auth_filter.Int32Field
	JobStatus *auth_filter.Int32Field
	TenantID  *auth_filter.UInt64Field
	UpdatedAt *auth_filter.Int64Field
	Offset    int32
	Limit     int32
}

type _caseResultModel struct {
	db *gorm.DB
}

func NewCaseResultModel() CaseResultModel {
	return &_caseResultModel{
		db: cmclient.SQLDB.DB,
	}
}

func (m *_caseResultModel) GetCaseResult(ctx context.Context, filter FindCaseResultFilter) (*dao.CaseResult, error) {
	tx := m.fitlerCaseResult(ctx, filter)

	var caseResult dao.CaseResult

	result := tx.First(&caseResult)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &caseResult, nil
}

func (m *_caseResultModel) FindCaseResults(ctx context.Context, filter FindCaseResultFilter) ([]*dao.CaseResult, error) {
	tx := m.fitlerCaseResult(ctx, filter)

	var caseResults []*dao.CaseResult

	result := tx.Select(m.generateColumns()).Find(&caseResults)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return caseResults, nil
}

func (m *_caseResultModel) CountCaseResults(ctx context.Context, filter FindCaseResultFilter) (int64, error) {
	filter.Offset, filter.Limit = 0, 0
	tx := m.fitlerCaseResult(ctx, filter)

	var count int64
	result := tx.Select("count(*)").Count(&count)

	return count, result.Error
}

func (m *_caseResultModel) InsertCaseResults(ctx context.Context, datas []*dao.CaseResult) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	return tx.Create(datas).Error
}

func (m *_caseResultModel) UpdateCaseResults(ctx context.Context, datas []*dao.CaseResult) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	return tx.Clauses(clause.OnConflict{UpdateAll: true}).Create(&datas).Error
}

func (m *_caseResultModel) DeleteCaseResults(ctx context.Context, filter FindCaseResultFilter) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	tx = filter.TaskID.ToAndWhere(tx, "task_id")

	return tx.Delete(&dao.CaseResult{}).Error
}

func (m *_caseResultModel) FindScenarioSourcesByTaskID(ctx context.Context, filter FindCaseResultFilter) ([]string, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	var crossNames []string

	tx = filter.TaskID.ToAndWhere(tx, "task_id")

	result := tx.Select("DISTINCT(cross_name)").Find(&crossNames)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return crossNames, nil
}

/*
仿真case结果状态 0. 未开始 1. 开始 2. 已通过(成功) 3. 未通过(失败)
Example:
SELECT task_id, COUNT(1) as total_case_count, --- 任务的总case数
SUM(CASE WHEN status=0 THEN 1 ELSE 0 END) as total_ready_case,
SUM(CASE WHEN status=1 THEN 1 ELSE 0 END) as total_running_case,
SUM(CASE WHEN status=2 THEN 1 ELSE 0 END) as total_success_case,
SUM(CASE WHEN status=3 THEN 1 ELSE 0 END) as total_fail_case
FROM simulation_case_result GROUP BY task_id
*/
func (m *_caseResultModel) SummaryCaseResultsByTaskID(ctx context.Context, filter FindCaseResultFilter) (map[uint64]*SummaryCaseResult, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	var summary []*SummaryCaseResult

	query := `task_id, device_id, cross_name, COUNT(1) as total_case_count,
SUM(CASE WHEN status=0 THEN 1 ELSE 0 END) as total_ready_case,
SUM(CASE WHEN status=1 THEN 1 ELSE 0 END) as total_running_case, 
SUM(CASE WHEN status=2 THEN 1 ELSE 0 END) as total_success_case,
SUM(CASE WHEN status=3 THEN 1 ELSE 0 END) as total_fail_case
`

	tx = filter.TaskID.ToAndWhere(tx, "task_id")
	result := tx.Select(query).Group("task_id").Find(&summary)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	ret := make(map[uint64]*SummaryCaseResult, len(summary))
	for _, s := range summary {
		ret[s.TaskID] = &SummaryCaseResult{
			TaskID:           s.TaskID,
			TotalCaseCount:   s.TotalCaseCount,
			TotalSuccessCase: s.TotalSuccessCase,
			TotalFailCase:    s.TotalFailCase,
			TotalReadyCase:   s.TotalReadyCase,
			TotalRunningCase: s.TotalRunningCase,
		}
	}

	return ret, nil
}

func (m *_caseResultModel) SummaryCaseResultsByDeviceID(ctx context.Context, filter FindCaseResultFilter) (map[uint64]*SummaryCaseResult, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	var summary []*SummaryCaseResult

	query := `task_id, device_id, cross_name, COUNT(1) as total_case_count,
SUM(CASE WHEN status=0 THEN 1 ELSE 0 END) as total_ready_case,
SUM(CASE WHEN status=1 THEN 1 ELSE 0 END) as total_running_case,
SUM(CASE WHEN status=2 THEN 1 ELSE 0 END) as total_success_case,
SUM(CASE WHEN status BETWEEN 3 AND 4 THEN 1 ELSE 0 END) as total_fail_case
`

	tx = filter.TaskID.ToAndWhere(tx, "task_id")
	result := tx.Select(query).Group("device_id").Find(&summary)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	ret := make(map[uint64]*SummaryCaseResult, len(summary))
	for _, s := range summary {
		ret[s.DeviceID] = &SummaryCaseResult{
			DeviceID:         s.DeviceID,
			CrossName:        s.CrossName,
			TotalCaseCount:   s.TotalCaseCount,
			TotalReadyCase:   s.TotalReadyCase,
			TotalRunningCase: s.TotalRunningCase,
			TotalSuccessCase: s.TotalSuccessCase,
			TotalFailCase:    s.TotalFailCase,
			// TotalTerminatedCase: s.TotalTerminatedCase,
		}
	}

	return ret, nil
}

// Example:
/*
SELECT task_id, device_id, cross_name, case_fail_type, count(case_fail_type) as cnt FROM `simulation_case_result` WHERE task_id = 174463406990951325 AND device_id IN (246332525499265024,244980633011630080) group by device_id, case_fail_type order by device_id;
*/

func (m *_caseResultModel) SummaryFailCaseByDeviceID(ctx context.Context, filter FindCaseResultFilter) (map[uint64]map[string]int32, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	var summary []*SummaryCaseFail

	query := `task_id, device_id, cross_name, case_fail_type, COUNT(case_fail_type) as cnt`

	tx = filter.TaskID.ToAndWhere(tx, "task_id")
	tx = filter.DeviceID.ToAndWhere(tx, "device_id")

	result := tx.Select(query).Group("device_id,case_fail_type").Order("device_id").Find(&summary)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	caseFailMap := make(map[uint64]map[string]int32, len(summary))

	for _, s := range summary {
		if s.CaseFailType == "" {
			continue
		}

		if _, ok := caseFailMap[s.DeviceID]; !ok {
			caseFailMap[s.DeviceID] = make(map[string]int32)
			caseFailMap[s.DeviceID][s.CaseFailType] = s.Cnt
		}

		caseFailMap[s.DeviceID][s.CaseFailType] = s.Cnt
	}

	return caseFailMap, nil
}

func (m *_caseResultModel) SummaryTaskRemainTime(ctx context.Context, filter FindCaseResultFilter) (map[uint64]float64, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	type TaskRemainTime struct {
		TaskID          uint64
		TotalRemainTime float64
	}

	var taskRemainTimes []*TaskRemainTime

	query := `task_id, sum(pre_case_time) as total_remain_time`

	tx = filter.TaskID.ToAndWhere(tx, "task_id")
	tx = filter.Status.ToAndWhere(tx, "status")

	result := tx.Select(query).Group("task_id").Find(&taskRemainTimes)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	ret := make(map[uint64]float64, len(taskRemainTimes))

	for _, t := range taskRemainTimes {
		ret[t.TaskID] = t.TotalRemainTime
	}

	return ret, nil
}

func (m *_caseResultModel) SummaryCaseResultCount(ctx context.Context, caseIDs []uint64) (map[uint64]uint64, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	type CaseCount struct {
		CaseID uint64
		Count  uint64
	}

	var caseCounts []*CaseCount

	result := tx.Select(`case_id, COUNT(1) as count`).Where("case_id IN (?)", caseIDs).Find(&caseCounts)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	caseCountMap := make(map[uint64]uint64)
	for _, c := range caseCounts {
		caseCountMap[c.CaseID] = c.Count
	}

	return caseCountMap, nil
}

//////////////////////////////////////////////
//
//    Private Methods
//
/////////////////////////////////////////////

func (m *_caseResultModel) fitlerCaseResult(ctx context.Context, filter FindCaseResultFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseResult{})

	tx = filter.ID.ToAndWhere(tx, "id")
	tx = filter.CaseID.ToAndWhere(tx, "case_id")
	tx = filter.DeviceID.ToAndWhere(tx, "device_id")
	tx = filter.TaskID.ToAndWhere(tx, "task_id")
	tx = filter.HmiPath.ToAndWhere(tx, "hmi_path")
	tx = filter.LogPath.ToAndWhere(tx, "log_path")
	tx = filter.Status.ToAndWhere(tx, "status")
	tx = filter.JobStatus.ToAndWhere(tx, "job_status")
	tx = filter.CrossName.ToAndWhere(tx, "cross_name")
	tx = filter.TenantID.ToAndWhere(tx, "tenant_id")
	tx = filter.UpdatedAt.ToAndWhere(tx, "updated_at")

	if filter.Limit != 0 {
		tx = tx.Limit(int(filter.Limit))
	}

	if filter.Offset != 0 {
		tx = tx.Offset(int(filter.Offset))
	}

	return tx
}

func (m *_caseResultModel) generateColumns() []string {
	return []string{"simulation_case_result.*"}
}
