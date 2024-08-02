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

type SimulationJobModel interface {
	GetSimulationJob(context.Context, FindSimulationJobFilter) (*dao.SimulationJob, error)
	FindSimulationJobs(context.Context, FindSimulationJobFilter) ([]*dao.SimulationJob, error)
	CountSimulationJobs(context.Context, FindSimulationJobFilter) (int64, error)
	InsertSimulationJobs(context.Context, []*dao.SimulationJob) error
	UpdateSimulationJobs(context.Context, []*dao.SimulationJob) error
}

type FindSimulationJobFilter struct {
	ID        *auth_filter.UInt64Field
	TaskID    *auth_filter.UInt64Field
	CaseID    *auth_filter.UInt64Field
	Status    *auth_filter.Int32Field
	CreatedAt *auth_filter.Int64Field
	UpdatedAt *auth_filter.Int64Field
	Offset    int32
	Limit     int32
}

type _simulationJobModel struct {
	db *gorm.DB
}

func NewSimulationJobModel() SimulationJobModel {
	return &_simulationJobModel{
		db: cmclient.SQLDB.DB,
	}
}

func (m *_simulationJobModel) GetSimulationJob(ctx context.Context, filter FindSimulationJobFilter) (*dao.SimulationJob, error) {
	tx := m.filterSimulationJob(ctx, filter)

	var job dao.SimulationJob

	result := tx.Order("created_at DESC").First(&job)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &job, nil
}

func (m *_simulationJobModel) FindSimulationJobs(ctx context.Context, filter FindSimulationJobFilter) ([]*dao.SimulationJob, error) {
	var jobs []*dao.SimulationJob

	tx := m.filterSimulationJob(ctx, filter)

	result := tx.Select(m.generateColumns()).Find(&jobs)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return jobs, nil
}

func (m *_simulationJobModel) CountSimulationJobs(ctx context.Context, filter FindSimulationJobFilter) (int64, error) {
	filter.Offset, filter.Limit = 0, 0
	tx := m.filterSimulationJob(ctx, filter)

	var count int64
	result := tx.Select("count(*)").Count(&count)

	return count, result.Error
}

func (m *_simulationJobModel) InsertSimulationJobs(ctx context.Context, datas []*dao.SimulationJob) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationJob{})

	return tx.Create(datas).Error
}

func (m *_simulationJobModel) UpdateSimulationJobs(ctx context.Context, datas []*dao.SimulationJob) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationJob{})

	return tx.Clauses(clause.OnConflict{UpdateAll: true}).Create(&datas).Error
}

// ////////////////////////////////////////////////
//
//	Private Methods
//
// ////////////////////////////////////////////////

func (m *_simulationJobModel) filterSimulationJob(ctx context.Context, filter FindSimulationJobFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationJob{})

	tx = filter.ID.ToAndWhere(tx, "id")
	tx = filter.TaskID.ToAndWhere(tx, "task_id")
	tx = filter.CaseID.ToAndWhere(tx, "case_id")
	tx = filter.Status.ToAndWhere(tx, "status")
	tx = filter.CreatedAt.ToAndWhere(tx, "created_at")
	tx = filter.UpdatedAt.ToAndWhere(tx, "updated_at")

	if filter.Limit != 0 {
		tx = tx.Limit(int(filter.Limit))
	}

	if filter.Offset != 0 {
		tx = tx.Offset(int(filter.Offset))
	}

	return tx
}

func (m *_simulationJobModel) generateColumns() []string {
	return []string{"simulation_job.*"}
}
