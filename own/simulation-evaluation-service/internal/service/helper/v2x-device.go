package helper

import (
	"context"

	cmauth "gitlab.senseauto.com/beacon/app/common-go/auth"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	v2x_device_api "gitlab.senseauto.com/beacon/app/proto/api/v2x-device/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
)

func ListMecs(ctx context.Context, req *v2x_device_api.ListMecRequest) (*v2x_device_api.ListMecReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[ListMecs], req => %s", req)

	cli := v2x_device_api.NewMecServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCDeviceKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCDeviceKey)
	defer cancel()

	result, err := cli.ListMecs(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[ListMecs], res => %s", result)

	if !result.GetSuccess() {
		return nil, cmerror.BadGateway.WithMessage(result.GetErrorMsg())
	}

	return result, nil
}

func ListCrosses(ctx context.Context, req *v2x_device_api.ListCrossRequest) (*v2x_device_api.ListCrossReply, error) {
	logger := cmlog.Extract(ctx)

	authCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("[ListCrosses], req => %s", req)

	cli := v2x_device_api.NewCrossServiceClient(cmclient.GRPC.GetConn(constant.CfgGRPCDeviceKey))

	newCtx, cancel := cmclient.GRPC.NewContext(authCtx, constant.CfgGRPCDeviceKey)
	defer cancel()

	result, err := cli.ListCrosses(newCtx, req)
	if err != nil {
		return nil, err
	}

	logger.Infof("[ListCrosses], res => %s", result)

	if !result.GetSuccess() {
		return nil, cmerror.BadGateway.WithMessage(result.GetErrorMsg())
	}

	return result, nil
}
