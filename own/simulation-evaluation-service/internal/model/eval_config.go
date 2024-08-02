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

type EvalConfigModel interface {
	GetEvalConfig(context.Context, FindEvalConfigFilter) (*dao.EvalConfig, error)
	FindEvalConfigs(context.Context, FindEvalConfigFilter) ([]*dao.EvalConfig, error)
	InsertEvalConfigs(context.Context, []*dao.EvalConfig) error
	UpdateEvalConfigs(context.Context, []*dao.EvalConfig) error
}

type FindEvalConfigFilter struct {
	ID     *auth_filter.UInt64Field
	Offset int32
	Limit  int32
}

type _evalConfigModel struct {
	db *gorm.DB
}

func NewEvalConfigModel() EvalConfigModel {
	return &_evalConfigModel{
		db: cmclient.SQLDB.DB,
	}
}

func (m *_evalConfigModel) GetEvalConfig(ctx context.Context, filter FindEvalConfigFilter) (*dao.EvalConfig, error) {
	tx := m.filterEvalConfig(ctx, filter)

	var evalConfig dao.EvalConfig

	result := tx.First(&evalConfig)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &evalConfig, nil
}

func (m *_evalConfigModel) FindEvalConfigs(ctx context.Context, filter FindEvalConfigFilter) ([]*dao.EvalConfig, error) {
	tx := m.filterEvalConfig(ctx, filter)

	var evalConfigs []*dao.EvalConfig

	result := tx.Select(m.generateColumns()).Find(&evalConfigs)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return evalConfigs, nil
}

func (m *_evalConfigModel) InsertEvalConfigs(ctx context.Context, datas []*dao.EvalConfig) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.EvalConfig{})

	return tx.Create(datas).Error
}

func (m *_evalConfigModel) UpdateEvalConfigs(ctx context.Context, datas []*dao.EvalConfig) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.EvalConfig{})

	return tx.Clauses(clause.OnConflict{UpdateAll: true}).Create(&datas).Error
}

//////////////////////////////////////////
//
//  internal methods
//
//////////////////////////////////////////

func (m *_evalConfigModel) filterEvalConfig(ctx context.Context, filter FindEvalConfigFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.EvalConfig{})

	tx = filter.ID.ToAndWhere(tx, "id")

	if filter.Limit != 0 {
		tx = tx.Limit(int(filter.Limit))
	}

	if filter.Offset != 0 {
		tx = tx.Offset(int(filter.Offset))
	}

	return tx
}

func (m *_evalConfigModel) generateColumns() []string {
	return []string{"simulation_evaluation_config.*"}
}
