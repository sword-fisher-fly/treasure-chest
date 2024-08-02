package model

import (
	"context"
	"errors"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/model/dao"
	"gorm.io/gorm"
)

type TaskInfoModel interface {
	GetTaskInfoByFilter(context.Context, GetTaskInfoFilter) (*dao.TaskInfo, error)
	FindTaskInfosByFilter(context.Context, GetTaskInfoFilter) ([]*dao.TaskInfo, error)
	InsertTaskInfo(context.Context, *dao.TaskInfo) error
	UpdateTaskInfo(context.Context, GetTaskInfoFilter, *dao.TaskInfo) error
	UpsertTaskInfo(context.Context, []*dao.TaskInfo) error
}

type GetTaskInfoFilter struct {
	ID        *auth_filter.UInt64Field
	DeviceID  *auth_filter.UInt64Field
	TaskID    *auth_filter.UInt64Field
	StartTime *auth_filter.UInt64Field
	EndTime   *auth_filter.UInt64Field
	Status    *auth_filter.Int32Field
	Path      *auth_filter.StringField
}

type _taskInfoModel struct {
	db *gorm.DB
}

func NewTaskInfo() TaskInfoModel {
	return &_taskInfoModel{
		db: cmclient.SQLDB.DB,
	}
}

func (t *_taskInfoModel) GetTaskInfoByFilter(ctx context.Context, filter GetTaskInfoFilter) (*dao.TaskInfo, error) {
	tx := t.filterTaskInfo(ctx, filter)

	var ti dao.TaskInfo

	result := tx.Select("*").First(&ti)
	if result != nil && result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &ti, nil
}

func (t *_taskInfoModel) FindTaskInfosByFilter(ctx context.Context, filter GetTaskInfoFilter) ([]*dao.TaskInfo, error) {
	tx := t.filterTaskInfo(ctx, filter)

	var tis []*dao.TaskInfo

	result := tx.Find(&tis)
	if result != nil && result.Error != nil {
		return nil, result.Error
	}

	return tis, nil
}

func (t *_taskInfoModel) InsertTaskInfo(ctx context.Context, ti *dao.TaskInfo) error {
	tx := cmclient.SQLDB.Extract(ctx, t.db)

	return tx.Create(&ti).Error
}

func (t *_taskInfoModel) UpdateTaskInfo(ctx context.Context, filter GetTaskInfoFilter, ti *dao.TaskInfo) error {
	tx := t.filterTaskInfo(ctx, filter)

	result := tx.Updates(ti)
	if result != nil && result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) || errors.Is(result.Error, gorm.ErrEmptySlice) {
			return nil
		}

		return result.Error
	}

	return nil
}

func (t *_taskInfoModel) UpsertTaskInfo(ctx context.Context, tis []*dao.TaskInfo) error {
	tx := cmclient.SQLDB.Extract(ctx, t.db)

	return tx.Save(tis).Error
}

//////////////////////////////////
//
//   Private Methods
//
//////////////////////////////////

func (t *_taskInfoModel) filterTaskInfo(ctx context.Context, filter GetTaskInfoFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, t.db).Model(&dao.TaskInfo{})

	tx = tx.Table("task_info AS ti")

	tx = filter.ID.ToAndWhere(tx, "ti.id")
	tx = filter.DeviceID.ToAndWhere(tx, "ti.device_id")
	tx = filter.TaskID.ToAndWhere(tx, "ti.task_id")
	tx = filter.StartTime.ToAndWhere(tx, "ti.start_time")
	tx = filter.EndTime.ToAndWhere(tx, "ti.end_time")
	tx = filter.Status.ToAndWhere(tx, "ti.status")
	tx = filter.Path.ToAndWhere(tx, "ti.path")

	tx = tx.Order("ti.end_time desc")

	return tx
}
