package osg

import (
	"context"

	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

type Client struct {
	*Storage
}

func New(ctx context.Context, cfg Config) *Client {
	logger := cmlog.Extract(ctx)

	cli, err := NewStorage(ctx, cfg)
	if err != nil {
		logger.Panic(err)
	}

	return &Client{
		Storage: cli,
	}
}

func (c *Client) Global(ctx context.Context, cfg Config) {
	// 确保receiver的引用内容变更
	*c = *New(ctx, cfg)
}

func (c *Client) Endpoint() string {
	if c == nil || c.Storage == nil {
		return ""
	}

	scheme := "http"

	return scheme + "://" + c.Storage.cfg.Endpoint
}
