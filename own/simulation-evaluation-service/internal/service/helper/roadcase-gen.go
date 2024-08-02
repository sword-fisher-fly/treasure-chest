package helper

import (
	"context"

	cmauth "gitlab.senseauto.com/beacon/app/common-go/auth"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	roadcase_gen_api "gitlab.senseauto.com/beacon/app/proto/api/roadcase-gen-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
)

func CreateCaseGenJob(ctx context.Context, req *roadcase_gen_api.CreateCaseGenJobRequest) (*roadcase_gen_api.CreateCaseGenJobReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[CreateCaseGenJob] req => %s", req)

	cli := roadcase_gen_api.NewRoadCaseGenServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCRoadCaseKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCRoadCaseKey)
	defer cancel()

	res, err := cli.CreateCaseGenJob(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[CreateCaseGenJob] res => %s", res)

	return res, nil
}

func GetCaseGenJob(ctx context.Context, req *roadcase_gen_api.GetCaseGenJobRequest) (*roadcase_gen_api.GetCaseGenJobReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[GetCaseGenJob] req => %s", req)

	cli := roadcase_gen_api.NewRoadCaseGenServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCRoadCaseKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCRoadCaseKey)
	defer cancel()

	res, err := cli.GetCaseGenJob(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[GetCaseGenJob] res => %s", res)

	return res, nil
}

func TerminateCaseGenJob(ctx context.Context, req *roadcase_gen_api.TerminateCaseGenJobRequest) (*roadcase_gen_api.TerminateCaseGenJobReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[TerminateCaseGenJob] req => %s", req)

	cli := roadcase_gen_api.NewRoadCaseGenServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCRoadCaseKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCRoadCaseKey)
	defer cancel()

	res, err := cli.TerminateCaseGenJob(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[TerminateCaseGenJob] res => %s", res)

	return res, nil
}
