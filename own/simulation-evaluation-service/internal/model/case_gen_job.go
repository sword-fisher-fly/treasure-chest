//nolint:dupl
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

type RoadSimCaseGenJobModel interface {
	GetRoadSimCaseGenJob(context.Context, FindRoadSimCaseGenJobFilter) (*dao.RoadSimCaseGenJob, error)
	FindRoadSimCaseGenJobs(context.Context, FindRoadSimCaseGenJobFilter) ([]*dao.RoadSimCaseGenJob, error)
	InsertRoadSimCaseGenJobs(context.Context, []*dao.RoadSimCaseGenJob) error
	UpdateRoadSimCaseGenJobs(context.Context, []*dao.RoadSimCaseGenJob) error
}

type FindRoadSimCaseGenJobFilter struct {
	TaskID       *auth_filter.UInt64Field
	CaseGenJobID *auth_filter.UInt64Field
	Status       *auth_filter.Int32Field
	Offset       int32
	Limit        int32
}

type _roadSimCaseGenJob struct {
	db *gorm.DB
}

func NewRoadSimCaseGenJobModel() RoadSimCaseGenJobModel {
	return &_roadSimCaseGenJob{db: cmclient.SQLDB.DB}
}

func (r *_roadSimCaseGenJob) GetRoadSimCaseGenJob(ctx context.Context, filter FindRoadSimCaseGenJobFilter) (*dao.RoadSimCaseGenJob, error) {
	tx := r.filterRoadSimCaseGenJob(ctx, filter)

	var roadSimCaseJobResult dao.RoadSimCaseGenJob

	result := tx.First(&roadSimCaseJobResult)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &roadSimCaseJobResult, nil
}

func (r *_roadSimCaseGenJob) FindRoadSimCaseGenJobs(ctx context.Context, filter FindRoadSimCaseGenJobFilter) ([]*dao.RoadSimCaseGenJob, error) {
	tx := r.filterRoadSimCaseGenJob(ctx, filter)

	var roadSimCaseJobResults []*dao.RoadSimCaseGenJob

	result := tx.Select(r.generateColumns()).Find(&roadSimCaseJobResults)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return roadSimCaseJobResults, nil
}

func (r *_roadSimCaseGenJob) InsertRoadSimCaseGenJobs(ctx context.Context, datas []*dao.RoadSimCaseGenJob) error {
	tx := cmclient.SQLDB.Extract(ctx, r.db).Model(&dao.RoadSimCaseGenJob{})

	return tx.Create(datas).Error
}

func (r *_roadSimCaseGenJob) UpdateRoadSimCaseGenJobs(ctx context.Context, datas []*dao.RoadSimCaseGenJob) error {
	tx := cmclient.SQLDB.Extract(ctx, r.db).Model(&dao.RoadSimCaseGenJob{})

	return tx.Clauses(clause.OnConflict{UpdateAll: true}).Create(&datas).Error
}

// ////////////////////////////////////////////
//
// internal Methods
//
// ////////////////////////////////////////////
func (r *_roadSimCaseGenJob) filterRoadSimCaseGenJob(ctx context.Context, filter FindRoadSimCaseGenJobFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, r.db).Model(&dao.RoadSimCaseGenJob{})

	tx = filter.TaskID.ToAndWhere(tx, "task_id")
	tx = filter.CaseGenJobID.ToAndWhere(tx, "case_gen_job_id")
	tx = filter.Status.ToAndWhere(tx, "status")

	if filter.Limit != 0 {
		tx = tx.Limit(int(filter.Limit))
	}

	if filter.Offset != 0 {
		tx = tx.Offset(int(filter.Offset))
	}

	return tx
}

func (r *_roadSimCaseGenJob) generateColumns() []string {
	return []string{"road_sim_case_gen_job.*"}
}
