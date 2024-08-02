package model

import (
	"context"
	"encoding/json"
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
	FindSimulationTasksWithCaseGenJob(context.Context, FindSimulationTaskFilter) ([]*dao.SimulationTaskExtra, error)
	CountSimulationTasks(context.Context, FindSimulationTaskFilter) (int64, error)
	UpdateSimulationTasks(context.Context, []*dao.SimulationTask) error
	InsertSimulationTasks(context.Context, []*dao.SimulationTask) error
	DeleteSimulationTask(context.Context, *dao.SimulationTask) error

	CheckVehicleModelSimulationTask(context.Context, []uint64) (map[uint64]bool, error)
	AggregateSimulationTask(context.Context) (*sim_eval_api.AggregateSimulationTaskStatisticReply, error)
	CheckCasegroupsInUse(context.Context, []uint64) (map[uint64]bool, error)
}

type _simulationTaskModel struct {
	db *gorm.DB
}

type FindSimulationTaskFilter struct {
	ID             *auth_filter.UInt64Field
	Name           *auth_filter.StringField
	Model          *auth_filter.StringField
	TaskType       *auth_filter.Int32Field
	StartTime      *auth_filter.Int64Field
	IsAnalysized   *auth_filter.Int32Field
	ApprovalStatus *auth_filter.Int32Field
	LogPath        *auth_filter.StringField
	TenantID       *auth_filter.UInt64Field
	TaskStatus     *auth_filter.Int32Field
	CreatedAt      *auth_filter.Int64Field
	Offset         int32
	Limit          int32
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
	新的: 0. ALL 1. 初始化 2. 生成case 3. 等待评测 4. 运行中 5. 已完成 6. 已终止
	旧排序: 2. 执行中 1. 已创建 4. 已终止 3. 已完成 (2,1,4,3)
	新排序: 4. 运行中 1. 已创建 2. 生成case 3. 等待评测 6. 已终止 5. 已完成 (4,1,2,3,6,5)
*/
// TODO:
func (m *_simulationTaskModel) FindSimulationTasksForWebUI(ctx context.Context, filter FindSimulationTaskFilter) ([]*dao.SimulationTask, error) {
	tx := m.filterSimulationTask(ctx, filter)

	var sts []*dao.SimulationTask

	result := tx.Select(m.generateColumns()).Clauses(clause.OrderBy{
		Expression: clause.Expr{SQL: "FIELD(task_status,?), created_at ASC", Vars: []interface{}{[]int{4, 1, 2, 3, 6, 5}}, WithoutParentheses: true},
	}).Find(&sts)

	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return sts, nil
}

func (m *_simulationTaskModel) FindSimulationTasksWithCaseGenJob(ctx context.Context, filter FindSimulationTaskFilter) ([]*dao.SimulationTaskExtra, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db)
	tx = tx.Table("simulation_task AS st").
		Joins("LEFT JOIN road_sim_case_gen_job AS rj ON rj.task_id = st.id")

	tx = filter.ID.ToAndWhere(tx, "st.id")
	tx = filter.TaskType.ToAndWhere(tx, "st.task_type")
	tx = filter.TaskStatus.ToAndWhere(tx, "st.task_status")

	var taskExtras []*dao.SimulationTaskExtra

	result := tx.Select(`st.*, rj.case_gen_job_id`).Find(&taskExtras)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	return taskExtras, nil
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

// Dangerous action, please take care to do it.
func (m *_simulationTaskModel) DeleteSimulationTask(ctx context.Context, data *dao.SimulationTask) error {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationTask{})

	return tx.Delete(data).Error
}

/*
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

/*
That is a great way to solve the issue.
.e.g from chat-sensetime.
select * from simulation_task where JSON_EXTRACT(case_group_ids, '$[*]') IN (172234142853890822,173285331603292509);
*/
func (m *_simulationTaskModel) CheckCasegroupsInUse(ctx context.Context, caseGroupIDs []uint64) (map[uint64]bool, error) {
	tx := cmclient.SQLDB.Extract(ctx, m.db).Model(&dao.SimulationTask{})

	var tasks []*dao.SimulationTask

	result := tx.Select(m.generateColumns()).Where("JSON_EXTRACT(case_group_ids, '$[*]') IN (?)", caseGroupIDs).Find(&tasks)
	if result.Error != nil {
		if errors.Is(result.Error, gorm.ErrRecordNotFound) {
			return nil, nil
		}

		return nil, result.Error
	}

	originCaseGroupIDMap := make(map[uint64]struct{})

	for _, cid := range caseGroupIDs {
		originCaseGroupIDMap[cid] = struct{}{}
	}

	caseGroupIDMap := make(map[uint64]bool)

	for _, t := range tasks {
		var caseGroupIDs []uint64

		if err := json.Unmarshal(t.CaseGroupIDs, &caseGroupIDs); err != nil {
			return nil, err
		}

		for _, cid := range caseGroupIDs {
			if _, ok := originCaseGroupIDMap[cid]; !ok {
				continue
			}

			caseGroupIDMap[cid] = true
		}
	}

	return caseGroupIDMap, nil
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
	tx = filter.LogPath.ToAndWhere(tx, "log_path")
	tx = filter.ApprovalStatus.ToAndWhere(tx, "approval_status")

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
