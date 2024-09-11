package oss

import (
	"context"

	cmgrpc "gitlab.senseauto.com/beacon/app/common-go/client/grpc"
	cmminio "gitlab.senseauto.com/beacon/app/common-go/client/minio"
	cmosg "gitlab.senseauto.com/beacon/app/common-go/client/osg"
	oss_api "gitlab.senseauto.com/beacon/app/proto/api/oss-proxy/v1"
)

type Client struct {
	cfg         Config
	minioClient *cmminio.Client
	osgClient   *cmosg.Client
	proxyClient oss_api.ProxyServiceClient
}

func New(ctx context.Context, cfg Config) *Client {
	client := &Client{
		cfg: cfg,
	}

	if cfg.OsgCfg != nil {
		client.osgClient = cmosg.New(ctx, *cfg.OsgCfg)
	}

	if cfg.MinioCfg != nil {
		client.minioClient = cmminio.New(ctx, *cfg.MinioCfg)
	}

	if cfg.ProxyCfg != nil {
		key := "proxy"
		client.proxyClient = oss_api.NewProxyServiceClient(cmgrpc.New(ctx, key, *cfg.ProxyCfg).GetConn(key))
	}

	return client
}

func (c *Client) Global(ctx context.Context, cfg Config) {
	// 确保receiver的引用内容变更
	*c = *New(ctx, cfg)
}

func (c *Client) Minio() *cmminio.Client {
	if c.minioClient == nil {
		panic("oss client minio is not set")
	}

	return c.minioClient
}

func (c *Client) Osg() *cmosg.Client {
	if c.osgClient == nil {
		panic("oss client osg is not set")
	}

	return c.osgClient
}

func (c *Client) Proxy() oss_api.ProxyServiceClient {
	if c.proxyClient == nil {
		panic("oss client proxy is not set")
	}

	return c.proxyClient
}

func (c *Client) Endpoint(backendType BackendType) string {
	switch backendType {
	case BackendTypeAuto:
		if ed := c.minioClient.Endpoint(); ed != "" {
			return ed
		}

		return c.osgClient.Endpoint()
	case BackendTypeMinio:
		return c.minioClient.Endpoint()
	case BackendTypeOsg:
		return c.osgClient.Endpoint()
	case BackendTypeProxy:
		fallthrough
	default:
		return ""
	}
}
