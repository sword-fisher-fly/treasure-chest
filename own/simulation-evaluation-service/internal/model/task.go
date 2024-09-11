package model

import (
	"context"
	"errors"

	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gorm.io/gorm"
	"gorm.io/gorm/clause"
)

type SimulationTaskModel interface {
	GetSimulationTask(context.Context, FindSimulationTaskFilter) (*dao.SimulationTask, error)
	FindSimulationTasks(context.Context, FindSimulationTaskFilter) ([]*dao.SimulationTask, error)
	FindSimulationTasksForWebUI(context.Context, FindSimulationTaskFilter) ([]*dao.SimulationTask, error)
	CountSimulationTasks(context.Context, FindSimulationTaskFilter) (int64, error)
	UpdateSimulationTasks(context.Context, []*dao.SimulationTask) error
	InsertSimulationTasks(context.Context, []*dao.SimulationTask) error

	CheckVehicleModelSimulationTask(context.Context, []uint64) (map[uint64]bool, error)
	AggregateSimulationTask(context.Context) (*sim_eval_api.AggregateSimulationTaskStatisticReply, error)
}

type _simulationTaskModel struct {
	db *gorm.DB
}

type FindSimulationTaskFilter struct {
	ID           *auth_filter.UInt64Field
	Name         *auth_filter.StringField
	Model        *auth_filter.StringField
	TaskType     *auth_filter.Int32Field
	StartTime    *auth_filter.Int64Field
	IsAnalysized *auth_filter.Int32Field
	TenantID     *auth_filter.UInt64Field
	TaskStatus   *auth_filter.Int32Field
	CreatedAt    *auth_filter.Int64Field
	Offset       int32
	Limit        int32
}

func NewSimulationTaskModel() SimulationTaskModel {
	return &_simulationTaskModel{
		db: cmclient.SQLDB.DB,
	}
}

func (m *_simulationTaskModel) GetSimulationTask(ctx context.Context, filter FindSimulationTaskFilter) (*dao.SimulationTask, error) {
	tx := m.filterSimulationTask(ctx, filter)

	var st dao.SimulationTask

	result := tx.Order("updated_at ASC").First(&st)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return &st, nil
}

func (m *_simulationTaskModel) FindSimulationTasks(ctx context.Context, filter FindSimulationTaskFilter) ([]*dao.SimulationTask, error) {
	tx := m.filterSimulationTask(ctx, filter)

	var sts []*dao.SimulationTask

	result := tx.Select(m.generateColumns()).Order("updated_at DESC").Find(&sts)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return sts, nil
}

/*
Reference: https://gorm.io/zh_CN/docs/query.html

	db.Clauses(clause.OrderBy{
		Expression: clause.Expr{SQL: "FIELD(id,?)", Vars: []interface{}{[]int{1, 2, 3}}, WithoutParentheses: true},
	}).Find(&User{})

	SELECT * FROM users ORDER BY FIELD(id,1,2,3)
	0. ALL 1. 初始化(已创建） 2. 执行中 3. 已完成 4. 暂停中(已终止)
	排序: 2. 执行中 1. 已创建 4. 已终止 3. 已完成
*/
func (m *_simulationTaskModel) FindSimulationTasksForWebUI(ctx context.Context, filter FindSimulationTaskFilter) ([]*dao.SimulationTask, error) {
	tx := m.filterSimulationTask(ctx, filter)

	var sts []*dao.SimulationTask

	result := tx.Select(m.generateColumns()).Clauses(clause.OrderBy{
		Expression: clause.Expr{SQL: "FIELD(task_status,?), created_at ASC", Vars: []interface{}{[]int{2, 1, 4, 3}}, WithoutParentheses: true},
	}).Find(&sts)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return sts, nil
}

func (m *_simulationTaskModel) CountSimulationTasks(ctx context.Context, filter FindSimulationTaskFilter) (int64, error) {
	filter.Offset, filter.Limit = 0, 0
	tx := m.filterSimulationTask(ctx, filter)

	var count int64
	result := tx.Select("count(*)").Count(&count)

	return count, result.Error
}

func (m *_simulationTaskModel) InsertSimulationTasks(ctx context.Context, datas []*dao.SimulationTask) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationTask{})

	return tx.Create(datas).Error
}

func (m *_simulationTaskModel) UpdateSimulationTasks(ctx context.Context, datas []*dao.SimulationTask) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationTask{})

	return tx.Clauses(clause.OnConflict{UpdateAll: true}).Create(&datas).Error
}

/*
TODO:
Subquery ref:

	https://gorm.io/docs/advanced_query.html

select count(1) from (select colA from table1 group by colA) alias_1;
*/

func (m *_simulationTaskModel) AggregateSimulationTask(ctx context.Context) (*sim_eval_api.AggregateSimulationTaskStatisticReply, error) {
	totalCompany, err := m.aggrerateCompanyCount(ctx)
	if err != nil {
		return nil, err
	}

	totalModel, err := m.aggregateVehicleModelCount(ctx)
	if err != nil {
		return nil, err
	}

	totalTask, err := m.CountSimulationTasks(ctx, FindSimulationTaskFilter{})
	if err != nil {
		return nil, err
	}

	taskStatusHistogram, err := m.aggregateSimulationTaskStatusHistogram(ctx)
	if err != nil {
		return nil, err
	}

	return &sim_eval_api.AggregateSimulationTaskStatisticReply{
		TotalCompany:  uint32(totalCompany),
		TotalModel:    uint32(totalModel),
		TotalTask:     uint64(totalTask),
		TaskHistogram: taskStatusHistogram,
	}, nil
}

// 状态: 0. ALL 1. 初始化 2. 执行中 3. 已完成 4. 暂停中
func (m *_simulationTaskModel) CheckVehicleModelSimulationTask(ctx context.Context, modelIDs []uint64) (map[uint64]bool, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationTask{})
	filter := FindSimulationTaskFilter{
		ID: &auth_filter.UInt64Field{In: &modelIDs},
	}

	var modelTasks []struct {
		ModelID   uint64
		TotalTask int32
	}

	tx = filter.ID.ToAndWhere(tx, "model_id")

	result := tx.Select("model_id, count(1) as total_task").Group("model_id").Find(&modelTasks)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	ret := make(map[uint64]bool, len(modelTasks))

	for _, mt := range modelTasks {
		ret[mt.ModelID] = false

		if mt.TotalTask > 0 {
			ret[mt.ModelID] = true
		}
	}

	return ret, nil
}

/////////////////////////////////////////////////
//
//   Private Methods
//
/////////////////////////////////////////////////

func (m *_simulationTaskModel) filterSimulationTask(ctx context.Context, filter FindSimulationTaskFilter) *gorm.DB {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationTask{})

	tx = filter.ID.ToAndWhere(tx, "id")
	tx = filter.Name.ToAndWhere(tx, "name")
	tx = filter.Model.ToAndWhere(tx, "model")
	tx = filter.TaskType.ToAndWhere(tx, "task_type")
	tx = filter.TaskStatus.ToAndWhere(tx, "task_status")
	tx = filter.IsAnalysized.ToAndWhere(tx, "is_analysized")
	tx = filter.TenantID.ToAndWhere(tx, "tenant_id")
	tx = filter.StartTime.ToAndWhere(tx, "start_time")

	if filter.Limit != 0 {
		tx = tx.Limit(int(filter.Limit))
	}

	if filter.Offset != 0 {
		tx = tx.Offset(int(filter.Offset))
	}

	return tx
}

func (m *_simulationTaskModel) generateColumns() []string {
	return []string{"simulation_task.*"}
}

/*
select count(1) from (select colA from table1 group by colA)alias_1;
*/
func (m *_simulationTaskModel) aggrerateCompanyCount(ctx context.Context) (int64, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationTask{})

	var count int64
	result := tx.Select("count(distinct(tenant_id))").Count(&count)

	return count, result.Error
}

func (m *_simulationTaskModel) aggregateVehicleModelCount(ctx context.Context) (int64, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationTask{})

	var count int64
	result := tx.Select("count(distinct(model_id))").Count(&count)

	return count, result.Error
}

func (m *_simulationTaskModel) aggregateSimulationTaskStatusHistogram(ctx context.Context) (map[string]int32, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationTask{})

	var statistic []struct {
		TaskStatus int32
		Total      int32
	}

	result := tx.Select([]string{"task_status", "count(*) as total"}).Group("task_status").Find(&statistic)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	ret := make(map[string]int32, len(statistic))

	for _, s := range statistic {
		ret[sim_eval_api.ListSimulationTasksRequest_TaskStatus_name[s.TaskStatus]] = s.Total
	}

	return ret, nil
}
