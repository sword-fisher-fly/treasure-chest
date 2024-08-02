package model

import (
	"context"
	"errors"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/model/dao"
	"gorm.io/gorm"
)

type DeviceTaskModel interface {
	GetDeviceTaskByFilter(context.Context, GetDeviceTaskFilter) (*dao.DeviceTask, error)
	FindDeviceTasksByFilter(context.Context, GetDeviceTaskFilter) ([]*dao.DeviceTask, error)
	FindDeviceTaskExtrasByFilter(context.Context, GetDeviceTaskFilter) ([]*dao.DeviceTaskExtra, error)
	InsertDeviceTask(context.Context, *dao.DeviceTask) error
	UpsertDeviceTask(context.Context, []*dao.DeviceTask) error
	UpdateDeviceTask(context.Context, GetDeviceTaskFilter, *dao.DeviceTask) error
}

type _deviceTaskModel struct {
	db *gorm.DB
}

func NewDeviceTask() DeviceTaskModel {
	return &_deviceTaskModel{
		db: cmclient.SQLDB.DB,
	}
}

type GetDeviceTaskFilter struct {
	ID         *auth_filter.UInt64Field
	DeviceID   *auth_filter.UInt64Field
	TaskID     *auth_filter.UInt64Field
	DeviceSlot *auth_filter.UInt64Field
	Status     *auth_filter.Int32Field
	Offset     int32
	Limit      int32
}

func (d *_deviceTaskModel) GetDeviceTaskByFilter(ctx context.Context, filter GetDeviceTaskFilter) (*dao.DeviceTask, error) {
	tx := d.filterDeviceTask(ctx, filter)

	var dt dao.DeviceTask

	result := tx.Select("*").First(&dt)
	if result != nil && result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &dt, nil
}

func (d *_deviceTaskModel) FindDeviceTasksByFilter(ctx context.Context, filter GetDeviceTaskFilter) ([]*dao.DeviceTask, error) {
	tx := d.filterDeviceTask(ctx, filter)

	var dts []*dao.DeviceTask

	result := tx.Find(&dts)
	if result != nil && result.Error != nil {
		return nil, result.Error
	}

	return dts, nil
}

func (d *_deviceTaskModel) FindDeviceTaskExtrasByFilter(ctx context.Context, filter GetDeviceTaskFilter) ([]*dao.DeviceTaskExtra, error) {
	tx := d.filterDeviceTaskExtras(ctx, filter)

	var dte []*dao.DeviceTaskExtra

	result := tx.Select("dt.*, ti.end_time as last_mining_time").Find(&dte)
	if result != nil && result.Error != nil {
		return nil, result.Error
	}

	return dte, nil
}

func (d *_deviceTaskModel) UpsertDeviceTask(ctx context.Context, dts []*dao.DeviceTask) error {
	tx := cmclient.SQLDB.Extract(ctx, d.db)

	return tx.Save(dts).Error
}

func (d *_deviceTaskModel) InsertDeviceTask(ctx context.Context, dt *dao.DeviceTask) error {
	tx := cmclient.SQLDB.Extract(ctx, d.db)

	return tx.Create(&dt).Error
}

func (d *_deviceTaskModel) UpdateDeviceTask(ctx context.Context, filter GetDeviceTaskFilter, dt *dao.DeviceTask) error {
	tx := d.filterDeviceTask(ctx, filter)

	result := tx.Updates(dt)
	if result != nil && result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) || errors.Is(result.Error, gorm.ErrEmptySlice) {
			return nil
		}

		return result.Error
	}

	return nil
}

//////////////////////////////////
//
//   Private Methods
//
//////////////////////////////////

func (d *_deviceTaskModel) filterDeviceTask(ctx context.Context, filter GetDeviceTaskFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, d.db)

	tx = tx.Table("device_task AS dt")

	tx = filter.ID.ToAndWhere(tx, "dt.id")
	tx = filter.DeviceID.ToAndWhere(tx, "dt.device_id")
	tx = filter.TaskID.ToAndWhere(tx, "dt.task_id")
	tx = filter.DeviceSlot.ToAndWhere(tx, "dt.device_slot")
	tx = filter.Status.ToAndWhere(tx, "dt.status")

	tx = tx.Order("dt.updated_at asc")

	return tx
}

func (d *_deviceTaskModel) filterDeviceTaskExtras(ctx context.Context, filter GetDeviceTaskFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, d.db)

	tx = tx.Table("device_task AS dt")
	tx = tx.Joins("LEFT JOIN task_info AS ti on dt.device_id = ti.device_id and dt.task_id = dt.task_id and ti.status = 5")
	tx = filter.DeviceSlot.ToAndWhere(tx, "dt.device_slot")
	tx = filter.Status.ToAndWhere(tx, "dt.status")

	tx = tx.Order("dt.updated_at asc")

	return tx
}
