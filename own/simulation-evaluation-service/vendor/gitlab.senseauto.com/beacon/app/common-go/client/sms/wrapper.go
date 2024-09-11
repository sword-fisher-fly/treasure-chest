package sms

import (
	"context"
)

type Wrapper struct {
	Client
}

func New(ctx context.Context, cfg Config) *Wrapper {
	return &Wrapper{
		Client: NewClient(ctx, cfg),
	}
}

func (c *Wrapper) Global(ctx context.Context, cfg Config) {
	// 确保receiver的引用内容变更
	*c = *New(ctx, cfg)
}
