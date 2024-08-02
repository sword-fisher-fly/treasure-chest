package helper

import (
	"context"

	cmauth "gitlab.senseauto.com/beacon/app/common-go/auth"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	simcase_business_api "gitlab.senseauto.com/beacon/app/proto/api/simcase-business-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
)

func listCaseGroups(ctx context.Context, req *simcase_business_api.ListCaseGroupsRequest) (*simcase_business_api.ListCaseGroupsReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[ListCaseGroups] req => %s", req)

	cli := simcase_business_api.NewCaseGroupServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCSimcaseKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCSimcaseKey)
	defer cancel()

	res, err := cli.ListCaseGroups(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[ListCaseGroups] res => %s", res)

	return res, nil
}

// Deprecated: it takes too long time to process the result.
// func ListTimeCostAndMileageByCaseGroupIDs(ctx context.Context, req *simcase_business_api.ListCaseGroupsRequest) (*simcase_business_api.ListCaseGroupsReply, error) {
// 	return listCaseGroups(ctx, req)
// }

func ListCaseGroupNameByCaseGroupIDs(ctx context.Context, req *simcase_business_api.ListCaseGroupsRequest) (*simcase_business_api.ListCaseGroupsReply, error) {
	return listCaseGroups(ctx, req)
}

func GetCaseGroup(ctx context.Context, req *simcase_business_api.GetCaseGroupRequest) (*simcase_business_api.GetCaseGroupReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[GetCaseGroup] req => %s", req)

	cli := simcase_business_api.NewCaseGroupServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCSimcaseKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCSimcaseKey)
	defer cancel()

	res, err := cli.GetCaseGroup(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[GetCaseGroup] res => %s", res)

	return res, nil
}

// simulationTask -> groupIDs -> cases
func GetCasesByCaseGroupIDs(ctx context.Context, req *simcase_business_api.ListCasesRequest) (*simcase_business_api.ListCasesReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[GetCasesByCaseGroupIDs]: get cases by case_group_ids, req => %s", req)

	cli := simcase_business_api.NewCaseServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCSimcaseKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCSimcaseKey)
	defer cancel()

	res, err := cli.ListCases(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[GetCasesByCaseGroupIDs]: get case by case_group_ids, res => %s", res)

	return res, nil
}

func GetVehicleModel(ctx context.Context, req *simcase_business_api.GetVehicleRequest) (*simcase_business_api.GetVehicleReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[GetVehicleModel]: get vehicle model detail, req => %s", req)

	cli := simcase_business_api.NewVehicleServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCSimcaseKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCSimcaseKey)
	defer cancel()

	res, err := cli.GetVehicle(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[GetVehicleModel]: get vechile model detail, res => %s", res)

	return res, nil
}

func ListVehicleModels(ctx context.Context, req *simcase_business_api.ListVehicleRequest) (*simcase_business_api.ListVehicleReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[ListVehicleModels]: list vehicle model details, req => %s", req)

	cli := simcase_business_api.NewVehicleServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCSimcaseKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCSimcaseKey)
	defer cancel()

	res, err := cli.ListVehicle(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[ListVehicleModels]: list vehicle model details, res => %s", res)

	return res, nil
}
