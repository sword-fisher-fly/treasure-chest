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

type VehicleModelDomainModel interface {
	GetVehicleModelDomain(context.Context, FindVehicleModelDomainFilter) (*dao.Domain, error)
	FindVehicleModelDomains(context.Context, FindVehicleModelDomainFilter) ([]*dao.Domain, error)
	CountVehicleModelDomains(context.Context, FindVehicleModelDomainFilter) (int64, error)
	InsertVehicleModelDomains(context.Context, []*dao.Domain) error
}

type FindVehicleModelDomainFilter struct {
	ID       *auth_filter.UInt64Field
	Company  *auth_filter.StringField
	ModelID  *auth_filter.UInt64Field
	Status   *auth_filter.Int32Field
	TenantID *auth_filter.UInt64Field
	Offset   int32
	Limit    int32
}

type _vehicleModelDomainModel struct {
	db *gorm.DB
}

func NewVehicleModelDomainModel() VehicleModelDomainModel {
	return &_vehicleModelDomainModel{
		db: cmclient.SQLDB.DB,
	}
}

func (m *_vehicleModelDomainModel) GetVehicleModelDomain(ctx context.Context, filter FindVehicleModelDomainFilter) (*dao.Domain, error) {
	tx := m.filterDomain(ctx, filter)

	var domain dao.Domain

	result := tx.First(&domain)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &domain, nil
}

func (m *_vehicleModelDomainModel) FindVehicleModelDomains(ctx context.Context, filter FindVehicleModelDomainFilter) ([]*dao.Domain, error) {
	var domains []*dao.Domain

	tx := m.filterDomain(ctx, filter)

	result := tx.Select(m.generateColumns()).Find(&domains)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return domains, nil
}

func (m *_vehicleModelDomainModel) CountVehicleModelDomains(ctx context.Context, filter FindVehicleModelDomainFilter) (int64, error) {
	filter.Offset, filter.Limit = 0, 0
	tx := m.filterDomain(ctx, filter)

	var count int64
	result := tx.Select("count(*)").Count(&count)

	return count, result.Error
}

func (m *_vehicleModelDomainModel) InsertVehicleModelDomains(ctx context.Context, datas []*dao.Domain) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.Domain{})

	return tx.Create(datas).Error
}

func (m *_vehicleModelDomainModel) UpdateVehicleModelDomains(ctx context.Context, datas []*dao.Domain) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.Domain{})

	// return tx.Model(&dao.Domain{}).Save(datas).Error

	return tx.Clauses(clause.OnConflict{UpdateAll: true}).Create(&datas).Error
}

// ////////////////////////////////////////////////
//
//	Private Methods
//
// ////////////////////////////////////////////////

func (m *_vehicleModelDomainModel) filterDomain(ctx context.Context, filter FindVehicleModelDomainFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.Domain{})

	tx = filter.ID.ToAndWhere(tx, "id")
	tx = filter.Company.ToAndWhere(tx, "company")
	tx = filter.ModelID.ToAndWhere(tx, "model_id")
	tx = filter.Status.ToAndWhere(tx, "status")
	tx = filter.TenantID.ToAndWhere(tx, "tenant_id")

	if filter.Limit != 0 {
		tx = tx.Limit(int(filter.Limit))
	}

	if filter.Offset != 0 {
		tx = tx.Offset(int(filter.Offset))
	}

	return tx
}

func (m *_vehicleModelDomainModel) generateColumns() []string {
	return []string{"vehicle_model_domain.*"}
}
