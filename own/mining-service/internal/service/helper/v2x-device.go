package helper

import (
	"context"
	"fmt"

	cmauth "gitlab.senseauto.com/beacon/app/common-go/auth"
	"gitlab.senseauto.com/beacon/app/common-go/client"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/lib/constant"
	v2x_device_api "gitlab.senseauto.com/beacon/app/proto/api/v2x-device/v1"
)

func GetMapPath(
	ctx context.Context,
	req *v2x_device_api.GetMapPathRequest,
) (*v2x_device_api.GetMapPathReply, error) {
	logger := cmlog.Extract(ctx)
	cli := v2x_device_api.NewMecServiceClient(client.GRPC.GetConn(constant.CfgGRPCDeviceKey))

	newCtx, cancel := client.GRPC.NewContext(ctx, constant.CfgGRPCDeviceKey)
	defer cancel()

	newCtx, err := cmauth.UpgradeUserInfo(newCtx)
	if err != nil {
		return nil, err
	}

	logger.Infof("get map path, request => %s", req)

	reply, err := cli.GetMapPath(newCtx, req)
	if err != nil {
		logger.Errorf("get map path failed: %v", err)
		return nil, err
	}

	if !reply.GetSuccess() {
		return nil, cmerror.InternalServerError.WithMessage(fmt.Sprintf("get map failed, %s:%s", reply.GetErrorCode(), reply.GetErrorMsg()))
	}

	if reply.GetData().GetPath() == "" {
		return nil, cmerror.InternalServerError.WithMessage("map url cann't be empty")
	}

	logger.Infof("get map path, response => %s", reply)

	return reply, nil
}
