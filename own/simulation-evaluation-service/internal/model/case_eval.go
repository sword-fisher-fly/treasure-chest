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

type CaseEvalModel interface {
	GetCaseEval(context.Context, FindCaseEvalFilter) (*dao.CaseEval, error)
	FindCaseEvals(context.Context, FindCaseEvalFilter) ([]*dao.CaseEval, error)
	InsertCaseEvals(context.Context, []*dao.CaseEval) error
	UpdateCaseEvals(context.Context, []*dao.CaseEval) error
}

type FindCaseEvalFilter struct {
	ID     *auth_filter.UInt64Field
	TaskID *auth_filter.UInt64Field
	CaseID *auth_filter.UInt64Field
	Offset int32
	Limit  int32
}

type _caseEvalModel struct {
	db *gorm.DB
}

func NewCaseEvalModel() CaseEvalModel {
	return &_caseEvalModel{
		db: cmclient.SQLDB.DB,
	}
}

func (m *_caseEvalModel) GetCaseEval(ctx context.Context, filter FindCaseEvalFilter) (*dao.CaseEval, error) {
	tx := m.filterCaseEval(ctx, filter)

	var caseEval dao.CaseEval

	result := tx.First(&caseEval)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &caseEval, nil
}

func (m *_caseEvalModel) FindCaseEvals(ctx context.Context, filter FindCaseEvalFilter) ([]*dao.CaseEval, error) {
	tx := m.filterCaseEval(ctx, filter)

	var caseEvals []*dao.CaseEval

	result := tx.Select(m.generateColumns()).Find(&caseEvals)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return caseEvals, nil
}

func (m *_caseEvalModel) InsertCaseEvals(ctx context.Context, datas []*dao.CaseEval) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseEval{})

	return tx.Create(datas).Error
}

func (m *_caseEvalModel) UpdateCaseEvals(ctx context.Context, datas []*dao.CaseEval) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseEval{})

	return tx.Clauses(clause.OnConflict{UpdateAll: true}).Create(&datas).Error
}

// //////////////////////////////////////////
//
// internal methods
//
// //////////////////////////////////////////
func (m *_caseEvalModel) filterCaseEval(ctx context.Context, filter FindCaseEvalFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.CaseEval{})

	tx = filter.ID.ToAndWhere(tx, "id")
	tx = filter.TaskID.ToAndWhere(tx, "task_id")
	tx = filter.CaseID.ToAndWhere(tx, "case_id")

	if filter.Limit != 0 {
		tx = tx.Limit(int(filter.Limit))
	}

	if filter.Offset != 0 {
		tx = tx.Offset(int(filter.Offset))
	}

	return tx
}

func (m *_caseEvalModel) generateColumns() []string {
	return []string{"simulation_case_evaluation.*"}
}
