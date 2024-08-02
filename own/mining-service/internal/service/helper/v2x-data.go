package helper

import (
	"bytes"
	"context"
	"errors"
	"io"
	"os"
	"strconv"

	cmauth "gitlab.senseauto.com/beacon/app/common-go/auth"
	"gitlab.senseauto.com/beacon/app/common-go/client"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/lib/constant"
	v2x_data_api "gitlab.senseauto.com/beacon/app/proto/api/data-manager-service"
	"google.golang.org/grpc"
	"google.golang.org/grpc/encoding/gzip"
)

var (
	ErrMecDataStream = errors.New("unexcepted stream terminated error")
)

func CheckMecDataDuration(
	ctx context.Context,
	req *v2x_data_api.CheckMecDataDurationRequest,
) (*v2x_data_api.CheckMecDataDurationReply, error) {
	logger := cmlog.Extract(ctx)
	cli := v2x_data_api.NewMecDataServiceClient(client.GRPC.GetConn(constant.CfgGRPCDataKey))

	logger.Infof("check mec data duration, req => %s", req)

	newCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	reply, err := cli.CheckMecDataDuration(newCtx, req)
	if err != nil {
		logger.Infof("failed to check mec data duration, err: %v", err)
		return nil, err
	}

	logger.Infof("check mec data duration, mecID: %s, response => %s", req.MecId, reply)

	return reply, nil
}

func CheckMecDataSize(
	ctx context.Context,
	req *v2x_data_api.CheckMecDataSizeRequest,
) (*v2x_data_api.CheckMecDataSizeReply, error) {
	logger := cmlog.Extract(ctx)
	cli := v2x_data_api.NewMecDataServiceClient(client.GRPC.GetConn(constant.CfgGRPCDataKey))

	newCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("check mec data size, request => %s", req)

	reply, err := cli.CheckMecDataSize(newCtx, req)
	if err != nil {
		logger.Errorf("check mec data size failed: %v", err)
		return nil, err
	}

	logger.Infof("check mec data size, mecID: %s, response => %s", req.MecId, reply)

	return reply, nil
}

func GetMecData(
	ctx context.Context,
	req *v2x_data_api.GetMecDataRequest,
) (*v2x_data_api.GetMecDataReply, error) {
	logger := cmlog.Extract(ctx)
	cli := v2x_data_api.NewMecDataServiceClient(client.GRPC.GetConn(constant.CfgGRPCDataKey))

	newCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return nil, err
	}

	logger.Infof("get mec data, request => %s", req)

	reply, err := cli.GetMecData(newCtx, req, grpc.UseCompressor(gzip.Name))
	if err != nil {
		logger.Errorf("get mec data failed: %v", err)
		return nil, err
	}

	logger.Infof("get mec data, response => %s", reply.GetPage())

	return reply, nil
}

func FGetMecDataByStream(
	ctx context.Context,
	req *v2x_data_api.GetMecDataRequest,
	checkPointFile string,
	mecDataFile string,
) error {
	logger := cmlog.Extract(ctx)

	cli := v2x_data_api.NewMecDataServiceClient(client.GRPC.GetConn(constant.CfgGRPCDataKey))

	newCtx, err := cmauth.UpgradeUserInfo(ctx)
	if err != nil {
		return err
	}

	logger.Infof("get mec data by stream, request => %s", req)

	f, err := os.OpenFile(mecDataFile, os.O_WRONLY|os.O_CREATE|os.O_APPEND, 0644)
	if err != nil {
		return err
	}

	defer f.Close()

	reply, err := cli.GetMecDataByStream(newCtx, req, grpc.UseCompressor(gzip.Name))
	if err != nil {
		logger.Errorf("get mecID: %s data by stream failed, err: %v", req.GetMecId(), err)

		return err
	}

	for {
		select {
		case <-reply.Context().Done():
			return nil
		default:
			data, err := reply.Recv()
			if err == io.EOF {
				logger.Infof("get mecID: %s data by stream finished.", req.GetMecId())

				return nil
			}

			if err != nil {
				logger.Errorf("get mecID: %s  data by stream failed, err: %v", req.GetMecId(), err)

				return ErrMecDataStream
			}

			timestamp := data.GetToTime().AsTime().UnixMilli()

			if err := os.WriteFile(checkPointFile, []byte(strconv.FormatInt(timestamp, 10)), 0600); err != nil {
				return err
			}

			if _, err := io.Copy(f, bytes.NewReader(data.GetData())); err != nil {
				return err
			}
		}
	}
}
