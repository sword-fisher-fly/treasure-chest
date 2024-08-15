package grpc

import (
	"context"
	"time"

	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"google.golang.org/grpc"
	"google.golang.org/grpc/credentials/insecure"
)

func NewConn(ctx context.Context, cfg Config) *grpc.ClientConn {
	logger := cmlog.Extract(ctx)

	timeout := cfg.Timeout
	if timeout <= 0 {
		timeout = defaultTimeout
	}

	ctx, cancel := context.WithTimeout(ctx, time.Duration(timeout)*time.Second)
	defer cancel()

	opts := []grpc.DialOption{}

	if !cfg.Secure {
		opts = append(opts, grpc.WithTransportCredentials(insecure.NewCredentials()))
	}

	if !cfg.NotBlock {
		opts = append(opts, grpc.WithBlock())
	}

	// 设置client发送报文的最大限制 若配置中未设置则使用grpc默认
	if cfg.MaxSendSize > 0 {
		opts = append(opts, grpc.WithDefaultCallOptions(grpc.MaxCallSendMsgSize(1024*cfg.MaxSendSize)))
	}

	// 设置client接收报文的最大限制 若配置中未设置则使用grpc默认
	if cfg.MaxRecvSize > 0 {
		opts = append(opts, grpc.WithDefaultCallOptions(grpc.MaxCallRecvMsgSize(1024*cfg.MaxRecvSize)))
	}

	conn, err := grpc.DialContext(ctx, cfg.Address, opts...)
	if err != nil {
		logger.Panic(err)
	}

	return conn
}
