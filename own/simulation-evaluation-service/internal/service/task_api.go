package service

import (
	"context"
	"encoding/json"
	"errors"
	"math"
	"time"

	"gitlab.senseauto.com/beacon/app/common-go/auth"
	auth_filter "gitlab.senseauto.com/beacon/app/common-go/auth/filter"
	"gitlab.senseauto.com/beacon/app/common-go/client"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmlib "gitlab.senseauto.com/beacon/app/common-go/lib"
	"gitlab.senseauto.com/beacon/app/common-go/lib/genid"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	common_api "gitlab.senseauto.com/beacon/app/proto/api/common"
	roadcase_gen_api "gitlab.senseauto.com/beacon/app/proto/api/roadcase-gen-service/v1"
	simcase_business_api "gitlab.senseauto.com/beacon/app/proto/api/simcase-business-service/v1"
	"google.golang.org/protobuf/types/known/timestamppb"
	"gorm.io/datatypes"

	// "google.golang.org/protobuf/types/known/timestamppb"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/model/dao"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/service/helper"
)

// [{"id":6,"name":"对向冲突","tag_type_id":3,"description":"来自对向两车，行驶至不同方向，发生冲突或碰撞","is_system":true}]
type CaseTag struct {
	ID        int64  `json:"id"`
	Name      string `json:"name"`
	TagTypeID int32  `json:"tag_type_id"`
	Desc      string `json:"description"`
	IsSystem  bool   `json:"is_system"`
}

func (s *_simulationTaskManagerService) NewSimulationTask(ctx context.Context, req *sim_eval_api.NewSimulationTaskRequest) (*sim_eval_api.NewSimulationTaskReply, error) {
	logger := cmlog.Extract(ctx)

	logger.Infof("[NewSimulationTask] request => %s", req)

	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		logger.Errorf("[NewSimulationTask] failed to enforce, err: %v", err)

		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		logger.Errorf("[NewSimulationTask] failed to auth, err: %v", err)

		return nil, err
	}

	id, err := genid.NextID()
	if err != nil {
		return nil, cmerror.FailedToGenerateID.WithError(err)
	}

	// TODO(Trick): no need to use the transaction of db!!
	res, err := client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		taskDeleted := int32(-1)

		_, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{
			Name:       &auth_filter.StringField{Eq: &req.Name},
			TaskStatus: &auth_filter.Int32Field{Neq: &taskDeleted},
		})
		if !errors.Is(err, cmerror.NotFound) {
			return nil, cmerror.BadRequest.WithError(errDuplicateName)
		}

		now := cmlib.ToMilliSeconds(time.Now())

		envArgs, err := json.Marshal(req.GetEnvArguments())
		if err != nil {
			logger.Errorf("[NewSimulationTask] failed to json marshal env arguments, err: %v", err)

			return nil, err
		}

		caseGroupIDs, err := json.Marshal(req.GetCaseGroupIds())
		if err != nil {
			logger.Errorf("[NewSimulationTask] failed to json marshal case group ids, err: %v", err)

			return nil, err
		}

		simulationTask := &dao.SimulationTask{
			ID:           id,
			Name:         req.GetName(),
			TaskType:     int32(s.convertTaskTypeFromProto(req.GetTaskType())),
			TaskStyle:    int32(req.GetStyle()),
			ModelID:      req.GetModelId(),
			StartTime:    req.GetStartTime().AsTime().UnixMilli(),
			EnvArguments: datatypes.JSON(envArgs),
			RegisterHost: req.GetRegisterHost(),
			TaskStatus:   int32(sim_eval_api.ListSimulationTasksRequest_INIT),
			CaseGroupIDs: datatypes.JSON(caseGroupIDs),
			Count:        1, // reserved field
			Desc:         req.GetDesc(),
			AreaName:     req.GetAreaName(),
			Area:         req.GetArea(),
			IsAnalysized: 0, // used to mark the simulation task's cost time evaluated
			TenantID:     userInfo.TenantID,
			CreatedAt:    now,
			CreatedBy:    userInfo.LoginID,
			UpdatedAt:    now,
			UpdatedBy:    userInfo.LoginID,
		}

		if req.GetCaseStartTime() != nil {
			simulationTask.CaseStartTime = req.GetCaseStartTime().AsTime().UnixMilli()
		}

		if req.GetCaseEndTime() != nil {
			simulationTask.CaseEndTime = req.GetCaseEndTime().AsTime().UnixMilli()
		}

		if err := s.taskModel.InsertSimulationTasks(ctx, []*dao.SimulationTask{simulationTask}); err != nil {
			logger.Errorf("[NewSimulationTask] failed to insert simulation task, err: %v", err)

			return nil, cmerror.ErrAccessMySQL.WithError(err)
		}

		s.sendSimulationTaskToSyncChan(simulationTask)

		return id, nil
	})
	if err != nil {
		return nil, err
	}

	return &sim_eval_api.NewSimulationTaskReply{Id: res.(uint64)}, nil
}

//nolint:funlen
func (s *_simulationTaskManagerService) ListSimulationTasks(ctx context.Context, req *sim_eval_api.ListSimulationTasksRequest) (*sim_eval_api.ListSimulationTasksReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, err
	}

	taskType := int32(s.convertTaskTypeFromProto(req.GetTaskType()))
	filter := model.FindSimulationTaskFilter{
		Offset: req.GetPage().GetOffset(),
		Limit:  req.GetPage().GetLimit(),
	}

	if userInfo.TenantID != 0 {
		filter.TenantID = &auth_filter.UInt64Field{Eq: &userInfo.TenantID}
	}

	if req.GetName() != "" {
		filter.Name = &auth_filter.StringField{Infix: &req.Name}
	}

	if len(req.GetTaskStatus()) != 0 {
		taskStatus := make([]int32, 0, len(req.GetTaskStatus()))

		for _, s := range req.GetTaskStatus() {
			taskStatus = append(taskStatus, int32(s))
		}

		filter.TaskStatus = &auth_filter.Int32Field{In: &taskStatus}
	}

	if taskType != int32(TaskTypeUnknown) {
		filter.TaskType = &auth_filter.Int32Field{Eq: &taskType}
	}

	if filter.TaskStatus == nil {
		deletedStatus := int32(-1)

		filter.TaskStatus = &auth_filter.Int32Field{NotIn: &[]int32{deletedStatus}}
	}

	count, err := s.taskModel.CountSimulationTasks(ctx, filter)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	simulationTasks, err := s.taskModel.FindSimulationTasksForWebUI(ctx, filter)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	modelIDs := s.getUniqueModelIDsFromSimulationTasks(ctx, simulationTasks)

	models, err := helper.ListVehicleModels(ctx, &simcase_business_api.ListVehicleRequest{
		Ids: modelIDs,
		Opts: &simcase_business_api.ListVehicleRequest_QueryOptions{
			EnableSimple: true,
		},
		Page: &common_api.Page{
			Limit: constant.MaxPageLimit,
		},
	})
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	modelMap := make(map[uint64]string)
	for _, m := range models.GetItems() {
		modelMap[m.GetId()] = m.GetName()
	}

	var taskIDs []uint64

	tasks := make([]*sim_eval_api.SimulationTask, 0, len(simulationTasks))
	finishedTaskTimeConsumedMap := make(map[uint64]float64)
	unfinishedTaskIDs := make([]uint64, 0, len(simulationTasks))
	unstartedTaskPredictedTimeCostMap := make(map[uint64]int64)

	for _, t := range simulationTasks {
		ret, err := s.mappingSimulationTaskToProto(ctx, t, modelMap)
		if err != nil {
			return nil, cmerror.InternalServerError.WithError(err)
		}

		if t.TaskStatus == int32(TaskInit) {
			unstartedTaskPredictedTimeCostMap[t.ID] = int64(math.Ceil(t.PredictTimeCost))
		}

		if t.TaskStatus == int32(TaskFinished) {
			finishedTaskTimeConsumedMap[t.ID] = float64((t.EndTime - t.StartTime) / 1000)
		}

		if t.TaskStatus == int32(TaskRunning) || t.TaskStatus == int32(TaskPaused) {
			unfinishedTaskIDs = append(unfinishedTaskIDs, t.ID)
		}

		tasks = append(tasks, ret)
		taskIDs = append(taskIDs, t.ID)
	}

	taskSum, err := s.summarySimulationTask(ctx, taskIDs)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	unfinishedTaskRemainTimes, err := s.summaryUnfinishedTaskRemainTime(ctx, unfinishedTaskIDs)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	for _, t := range tasks {
		if v, ok := taskSum[t.Id]; ok {
			t.Summary.ReadyCaseNum = v.ReadyCaseNum
			t.Summary.RunningCaseNum = v.RunningCaseNum
			t.Summary.PassCaseNum = v.PassCaseNum
			t.Summary.FailCaseNum = v.FailCaseNum
			t.Summary.PassRatio = v.PassRatio
			t.Summary.CompleteDegree = v.CompleteDegree
		}

		if v, ok := finishedTaskTimeConsumedMap[t.Id]; ok {
			t.Summary.RemainTime = uint64(math.Ceil(v))
			continue
		}

		if unfinishedTaskRemainTimes != nil {
			if v, ok := unfinishedTaskRemainTimes[t.Id]; ok {
				t.Summary.RemainTime = uint64(math.Ceil(v))
				continue
			}
		}

		if _, ok := unstartedTaskPredictedTimeCostMap[t.Id]; ok {
			t.Summary.RemainTime = uint64(unstartedTaskPredictedTimeCostMap[t.Id])
		}
	}

	page := &common_api.Page{
		Offset: req.GetPage().GetOffset(),
		Limit:  req.GetPage().GetLimit(),
		Total:  int32(count),
	}

	return &sim_eval_api.ListSimulationTasksReply{
		Items: tasks,
		Page:  page,
	}, nil
}

func (s *_simulationTaskManagerService) GetSimulationTask(ctx context.Context, req *sim_eval_api.GetSimulationTaskRequest) (*sim_eval_api.GetSimulationTaskReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, err
	}

	filter := model.FindSimulationTaskFilter{
		ID: &auth_filter.UInt64Field{Eq: &req.Id},
	}

	if userInfo.TenantID != 0 {
		filter.TenantID = &auth_filter.UInt64Field{Eq: &userInfo.TenantID}
	}

	simTask, err := s.taskModel.GetSimulationTask(ctx, filter)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	approval, err := s.approvalModel.GetApproval(ctx, model.FindApprovalFilter{
		TaskID: &auth_filter.UInt64Field{Eq: &req.Id}},
	)
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	models := make(map[uint64]string)

	model, err := helper.GetVehicleModel(ctx, &simcase_business_api.GetVehicleRequest{Id: simTask.ModelID})
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	models[simTask.ModelID] = model.GetItem().GetName()

	task, err := s.mappingSimulationTaskToProto(ctx, simTask, models)
	if err != nil {
		return nil, cmerror.BadGateway.WithError(err)
	}

	task.ApprovalComment = approval.Comment

	summary, err := s.summarySimulationTask(ctx, []uint64{simTask.ID})
	if err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	var taskRemainTime uint64

	if simTask.TaskStatus == int32(TaskInit) {
		taskRemainTime = uint64(simTask.PredictTimeCost)
	}

	if simTask.TaskStatus == int32(TaskFinished) {
		taskRemainTime = uint64((simTask.EndTime - simTask.StartTime) / 1000)
	}

	if simTask.TaskStatus == int32(TaskRunning) {
		unfinishedTaskRemainTime, err := s.summaryUnfinishedTaskRemainTime(ctx, []uint64{simTask.ID})
		if err != nil {
			return nil, cmerror.ErrAccessMySQL.WithError(err)
		}

		if unfinishedTaskRemainTime != nil {
			taskRemainTime = uint64(unfinishedTaskRemainTime[simTask.ID])
		}
	}

	if v, ok := summary[task.Id]; ok {
		task.Summary = v
		task.Summary.RemainTime = taskRemainTime
	}

	return &sim_eval_api.GetSimulationTaskReply{Task: task}, nil
}

// FIXME: Experimental API
func (s *_simulationTaskManagerService) UpdateSimulationTask(ctx context.Context, req *sim_eval_api.UpdateSimulationTaskRequest) (*sim_eval_api.UpdateSimulationTaskReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, err
	}

	initStatus := int32(TaskInit)

	originTask, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{
		ID:         &auth_filter.UInt64Field{Eq: &req.Id},
		TaskStatus: &auth_filter.Int32Field{Eq: &initStatus},
		TenantID:   &auth_filter.UInt64Field{Eq: &userInfo.TenantID},
	})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	if originTask.IsAnalysized != 1 {
		return nil, cmerror.BadGateway.WithError(errSyncingCase)
	}

	var oldCaseGroupIDs []uint64
	if err := json.Unmarshal(originTask.CaseGroupIDs, &oldCaseGroupIDs); err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(errCaseGroupIDsFormat)
	}

	isSameGroupIDs := s.isSameCaseGroupIDs(oldCaseGroupIDs, req.GetCaseGroupIds())
	if !isSameGroupIDs {
		originTask.TotalCaseCount = 0
		originTask.IsAnalysized = 0

		if err := s.deleteCaseResultsByTaskID(ctx, originTask.ID); err != nil {
			return nil, cmerror.ErrAccessMySQL.WithError(err)
		}
	}

	newTask, err := s.updateSimulationTaskFromProto(ctx, originTask, req)
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{newTask}); err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	if !isSameGroupIDs {
		s.sendSimulationTaskToSyncChan(newTask)
	}

	return &sim_eval_api.UpdateSimulationTaskReply{}, nil
}

func (s *_simulationTaskManagerService) ResumeSimulationTask(ctx context.Context, req *sim_eval_api.ResumeSimulationTaskRequest) (*sim_eval_api.ResumeSimulationTaskReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, err
	}

	pauseStatus := int32(TaskPaused)

	originTask, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{
		ID:         &auth_filter.UInt64Field{Eq: &req.Id},
		TaskStatus: &auth_filter.Int32Field{Eq: &pauseStatus},
		TenantID:   &auth_filter.UInt64Field{Eq: &userInfo.TenantID},
	})
	if err != nil {
		return nil, err
	}

	originTask.TaskStatus = int32(TaskRunning)
	originTask.UpdatedAt = time.Now().UnixMilli()

	if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{originTask}); err != nil {
		return nil, err
	}

	return &sim_eval_api.ResumeSimulationTaskReply{}, nil
}

func (s *_simulationTaskManagerService) StopSimulationTask(ctx context.Context, req *sim_eval_api.StopSimulationTaskRequest) (*sim_eval_api.StopSimulationTaskReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, err
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, err
	}

	originTask, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{
		ID:         &auth_filter.UInt64Field{Eq: &req.Id},
		TaskStatus: &auth_filter.Int32Field{In: &[]int32{int32(TaskRunning), int32(TaskInit)}},
		TenantID:   &auth_filter.UInt64Field{Eq: &userInfo.TenantID},
	})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	originTask.TaskStatus = int32(TaskPaused)
	originTask.UpdatedAt = time.Now().UnixMilli()

	if originTask.TaskType == int32(TaskTypeRoadTest) && originTask.TaskStatus == int32(TaskCaseGenerating) {
		roadCaseJob, err := s.ensureRoadCaseGenJob(ctx, req.Id, 0)
		if err != nil {
			return nil, err
		}

		_, err = helper.TerminateCaseGenJob(ctx, &roadcase_gen_api.TerminateCaseGenJobRequest{Id: roadCaseJob.CaseGenJobID})
		if err != nil {
			return nil, err
		}
	}

	if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{originTask}); err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return &sim_eval_api.StopSimulationTaskReply{}, nil
}

func (s *_simulationTaskManagerService) DeleteSimulationTask(ctx context.Context, req *sim_eval_api.DeleteSimulationTaskRequest) (*sim_eval_api.DeleteSimulationTaskReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	userInfo, err := auth.ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	task, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{
		ID:       &auth_filter.UInt64Field{Eq: &req.Id},
		TenantID: &auth_filter.UInt64Field{Eq: &userInfo.TenantID},
	})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	task.TaskStatus = int32(-1)
	task.UpdatedAt = time.Now().UnixMilli()

	if task.LogPath != "" {
		_ = deleteOssResource(ctx, task.LogPath)
	}

	_, err = client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{task}); err != nil {
			return nil, err
		}

		if err := s.softDeleteCaseResultsByTaskID(ctx, req.Id); err != nil {
			return nil, err
		}

		return nil, nil
	})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	s.sendSimulationTaskToDeleteChan(task)

	return &sim_eval_api.DeleteSimulationTaskReply{}, nil
}

func (s *_simulationTaskManagerService) NewSimulationTaskApproval(ctx context.Context, req *sim_eval_api.NewSimulationTaskApprovalRequest) (*sim_eval_api.NewSimulationTaskApprovalReply, error) {
	_, err := s.enforcer.Enforce(ctx, req)
	if err != nil {
		return nil, cmerror.Unauthorized.WithError(err)
	}

	task, err := s.ensureSimulationTask(ctx, model.FindSimulationTaskFilter{ID: &auth_filter.UInt64Field{Eq: &req.TaskId}})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	now := time.Now().UnixMilli()
	task.ApprovalStatus = int32(s.convertApprovalStatusFromProto(req.GetStatus()))

	_, err = client.SQLDB.Transaction(ctx, func(ctx context.Context) (interface{}, error) {
		id, err := genid.NextID()
		if err != nil {
			return nil, err
		}

		approval := &dao.Approval{
			ID:        id,
			TaskID:    task.ID,
			Comment:   req.GetComment(),
			Status:    int32(s.convertApprovalStatusFromProto(req.GetStatus())),
			CreatedAt: now,
			CreatedBy: 99,
			UpdatedAt: now,
			UpdatedBy: 99,
		}

		if err := s.approvalModel.InsertApprovals(ctx, []*dao.Approval{approval}); err != nil {
			return nil, err
		}

		if req.GetStatus() == sim_eval_api.ApprovedStatus_NOT_PASS {
			task.TaskStatus = int32(TaskPaused)
		}

		if err := s.taskModel.UpdateSimulationTasks(ctx, []*dao.SimulationTask{task}); err != nil {
			return nil, err
		}

		return nil, nil
	})
	if err != nil {
		return nil, cmerror.ErrAccessMySQL.WithError(err)
	}

	return &sim_eval_api.NewSimulationTaskApprovalReply{}, nil
}

// /////////////////////////////////////////////////
//
// # Private Methods
//
// /////////////////////////////////////////////////

func (s *_simulationTaskManagerService) convertApprovalStatusFromProto(status sim_eval_api.ApprovedStatus) ApprovalStatus {
	switch status {
	case sim_eval_api.ApprovedStatus_UNAPPROVED:
		return UnApproved
	case sim_eval_api.ApprovedStatus_PASS:
		return ApprovalPass
	case sim_eval_api.ApprovedStatus_NOT_PASS:
		return ApprovalNotPass
	default:
	}

	return UnApproved
}

func (s *_simulationTaskManagerService) sendSimulationTaskToDeleteChan(t *dao.SimulationTask) {
	select {
	case s.deleteTaskCh <- t:
	default:
	}
}

func (s *_simulationTaskManagerService) sendSimulationTaskToSyncChan(t *dao.SimulationTask) {
	if t.TaskStyle == int32(TaskTypeScenarioTest) {
		select {
		case s.syncTaskCh <- t:
		default:
		}
	}
}

func (s *_simulationTaskManagerService) isSameCaseGroupIDs(oldIDs []uint64, newIDs []uint64) bool {
	if len(oldIDs) != len(newIDs) {
		return false
	}

	for i := range oldIDs {
		if oldIDs[i] != newIDs[i] {
			return false
		}
	}

	return true
}

func (s *_simulationTaskManagerService) updateSimulationTaskFromProto(ctx context.Context, originTask *dao.SimulationTask, protoTask *sim_eval_api.UpdateSimulationTaskRequest) (*dao.SimulationTask, error) {
	envData, err := json.Marshal(protoTask.GetEnvArguments())
	if err != nil {
		return nil, err
	}

	caseGroupIDsData, err := json.Marshal(protoTask.GetCaseGroupIds())
	if err != nil {
		return nil, err
	}

	originTask.Name = protoTask.GetName()
	originTask.TaskType = int32(protoTask.GetTaskType())
	originTask.TaskStyle = int32(protoTask.GetStyle())
	originTask.ModelID = protoTask.GetModelId()
	originTask.StartTime = protoTask.GetStartTime().AsTime().UnixMilli()
	originTask.EnvArguments = datatypes.JSON(envData)
	originTask.CaseGroupIDs = datatypes.JSON(caseGroupIDsData)
	originTask.RegisterHost = protoTask.GetRegisterHost()
	originTask.Desc = protoTask.GetDesc()

	if originTask.TotalCaseCount > 0 {
		originTask.IsAnalysized = 1
	}

	return originTask, nil
}

func (s *_simulationTaskManagerService) mappingSimulationTaskToProto(ctx context.Context, t *dao.SimulationTask, models map[uint64]string) (*sim_eval_api.SimulationTask, error) {
	var caseGroupIds []uint64

	if err := json.Unmarshal(t.CaseGroupIDs, &caseGroupIds); err != nil {
		return nil, err
	}

	var envArgs map[string]string
	if err := json.Unmarshal(t.EnvArguments, &envArgs); err != nil {
		return nil, err
	}

	ret, err := helper.ListCaseGroupNameByCaseGroupIDs(ctx, &simcase_business_api.ListCaseGroupsRequest{
		Ids: caseGroupIds,
		Opts: &simcase_business_api.ListCaseGroupsRequest_QueryOptions{
			EnableSimple: true,
		},
		Page: &common_api.Page{
			Limit: constant.MaxPageLimit,
		},
	})
	if err != nil {
		return nil, err
	}

	caseGroupMap := make(map[uint64]string)

	for _, v := range ret.GetItems() {
		caseGroupMap[v.Id] = v.Name
	}

	caseGroups := make([]*sim_eval_api.SimulationTask_CaseGroup, 0, len(caseGroupIds))
	for _, c := range caseGroupIds {
		caseGroups = append(caseGroups, &sim_eval_api.SimulationTask_CaseGroup{
			CaseGroupId:   c,
			CaseGroupName: caseGroupMap[c],
		})
	}

	protoTask := &sim_eval_api.SimulationTask{
		Id:             t.ID,
		Name:           t.Name,
		TaskType:       s.convertTaskTypeToProto(TaskType(t.TaskType)),
		ModelId:        t.ModelID,
		ModelName:      models[t.ModelID],
		Style:          s.convertTaskStyleToProto(TaskStyle(t.TaskStyle)),
		StartTime:      timestamppb.New(cmlib.FromMilliSeconds(t.StartTime)),
		CaseGroups:     caseGroups,
		TotalCaseGroup: uint64(len(caseGroupIds)),
		EnvArguments:   envArgs,
		RegisterHost:   t.RegisterHost,
		Desc:           t.Desc,
		AreaName:       &t.AreaName,
		Area:           &t.Area,
		SimTaskStatus:  s.convertTaskStatusToProto(TaskStatus(t.TaskStatus)),
		Approved:       s.convertApprovalStatusToProto(ApprovalStatus(t.ApprovalStatus)),
		Summary: &sim_eval_api.SimulationTask_Summary{
			TotalCaseNum: uint64(t.TotalCaseCount),
		},
	}

	if t.Area != "" {
		protoTask.Area = &t.Area
	}

	if t.AreaName != "" {
		protoTask.AreaName = &t.AreaName
	}

	return protoTask, nil
}

func (s *_simulationTaskManagerService) summarySimulationTask(ctx context.Context, taskIDs []uint64) (map[uint64]*sim_eval_api.SimulationTask_Summary, error) {
	result := make(map[uint64]*sim_eval_api.SimulationTask_Summary, len(taskIDs))

	summaryCaseResult, err := s.caseResultModel.SummaryCaseResultsByTaskID(ctx, model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{In: &taskIDs},
	})
	if err != nil {
		return nil, err
	}

	for _, s := range summaryCaseResult {
		result[s.TaskID] = &sim_eval_api.SimulationTask_Summary{
			TotalCaseNum:   uint64(s.TotalCaseCount),
			PassCaseNum:    uint64(s.TotalSuccessCase),
			FailCaseNum:    uint64(s.TotalFailCase),
			PassRatio:      float64(s.TotalSuccessCase) / float64(s.TotalCaseCount),
			RunningCaseNum: uint64(s.TotalRunningCase),
			ReadyCaseNum:   uint64(s.TotalReadyCase),
			CompleteDegree: float64(s.TotalSuccessCase+s.TotalFailCase+s.TotalTerminatedCase) / float64(s.TotalCaseCount),
		}
	}

	return result, nil
}

func (s *_simulationTaskManagerService) getUniqueModelIDsFromSimulationTasks(ctx context.Context, data []*dao.SimulationTask) []uint64 {
	modelIDsMap := make(map[uint64]struct{})
	modelIDs := make([]uint64, 0, len(data))

	for _, s := range data {
		if _, ok := modelIDsMap[s.ModelID]; !ok {
			modelIDsMap[s.ModelID] = struct{}{}
		}
	}

	for k := range modelIDsMap {
		modelIDs = append(modelIDs, k)
	}

	return modelIDs
}

func (s *_simulationTaskManagerService) mappingCaseResultToProto(caseResult CaseStatus) sim_eval_api.SimulationCaseDetail_CaseResult {
	switch caseResult {
	case CasePass:
		return sim_eval_api.SimulationCaseDetail_PASS
	case CaseNotPass:
		return sim_eval_api.SimulationCaseDetail_NOT_PASS
	default:
		return sim_eval_api.SimulationCaseDetail_UNKNOWN
	}
}

func (s *_simulationTaskManagerService) mappingJobStatusToProto(jobStatus JobStatus) sim_eval_api.SimulationCaseDetail_JobStatus {
	switch jobStatus {
	case JobNotStarted:
		return sim_eval_api.SimulationCaseDetail_UNSTARTED
	case JobRunning:
		return sim_eval_api.SimulationCaseDetail_RUNNING
	case JobSuccess:
		return sim_eval_api.SimulationCaseDetail_SUCCESS
	case JobFail:
		return sim_eval_api.SimulationCaseDetail_FAIL
	default:
		return sim_eval_api.SimulationCaseDetail_FAIL
	}
}

func (s *_simulationTaskManagerService) summaryUnfinishedTaskRemainTime(ctx context.Context, taskIDs []uint64) (map[uint64]float64, error) {
	filter := model.FindCaseResultFilter{
		TaskID: &auth_filter.UInt64Field{In: &taskIDs},
		Status: &auth_filter.Int32Field{In: &[]int32{int32(CaseNotStarted), int32(CaseStarted)}},
	}

	return s.caseResultModel.SummaryTaskRemainTime(ctx, filter)
}
