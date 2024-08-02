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

type ApprovalModel interface {
	GetApproval(context.Context, FindApprovalFilter) (*dao.Approval, error)
	FindApprovals(context.Context, FindApprovalFilter) ([]*dao.Approval, error)
	InsertApprovals(context.Context, []*dao.Approval) error
	UpdateApprovals(context.Context, []*dao.Approval) error
}

type FindApprovalFilter struct {
	ID     *auth_filter.UInt64Field
	TaskID *auth_filter.UInt64Field
	CaseID *auth_filter.UInt64Field
	Status *auth_filter.Int32Field
	Offset int32
	Limit  int32
}

type _approvalModel struct {
	db *gorm.DB
}

func NewApprovalModel() ApprovalModel {
	return &_approvalModel{
		db: cmclient.SQLDB.DB,
	}
}

func (m *_approvalModel) GetApproval(ctx context.Context, filter FindApprovalFilter) (*dao.Approval, error) {
	tx := m.filterApproval(ctx, filter)

	var approval dao.Approval

	result := tx.First(&approval)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &approval, nil
}

func (m *_approvalModel) FindApprovals(ctx context.Context, filter FindApprovalFilter) ([]*dao.Approval, error) {
	tx := m.filterApproval(ctx, filter)

	var approvals []*dao.Approval

	result := tx.Select(m.generateColumns()).Find(&approvals)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return approvals, nil
}

func (m *_approvalModel) InsertApprovals(ctx context.Context, datas []*dao.Approval) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.Approval{})

	return tx.Create(datas).Error
}

func (m *_approvalModel) UpdateApprovals(ctx context.Context, datas []*dao.Approval) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.Approval{})

	return tx.Clauses(clause.OnConflict{UpdateAll: true}).Create(&datas).Error
}

// /////////////////////////////////////////
//
//	internal method
//
// /////////////////////////////////////////
func (m *_approvalModel) filterApproval(ctx context.Context, filter FindApprovalFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.Approval{})

	tx = filter.ID.ToAndWhere(tx, "id")
	tx = filter.TaskID.ToAndWhere(tx, "task_id")
	tx = filter.CaseID.ToAndWhere(tx, "case_id")
	tx = filter.Status.ToAndWhere(tx, "status")

	if filter.Limit != 0 {
		tx = tx.Limit(int(filter.Limit))
	}

	if filter.Offset != 0 {
		tx = tx.Offset(int(filter.Offset))
	}

	return tx
}

func (m *_approvalModel) generateColumns() []string {
	return []string{"simulation_approval.*"}
}
