package zookeeper

import (
	"context"

	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

type Wrapper struct {
	*Client

	cfg Config
}

func New(ctx context.Context, cfg Config) *Wrapper {
	w := &Wrapper{}
	w.SetConfig(ctx, cfg)

	return w.New(ctx)
}

func (c *Wrapper) Global(ctx context.Context, cfg Config) {
	// 确保receiver的引用内容变更
	*c = *New(ctx, cfg)
}

// SetConfig 该方法用于全局设置一次配置，然后在需要的地方和New配合创建实例
func (c *Wrapper) SetConfig(ctx context.Context, cfg Config) {
	logger := cmlog.Extract(ctx)

	mergedCfg, err := cfg.MergeEnvs()
	if err != nil {
		logger.Panic(err)
	}

	c.cfg = mergedCfg
}

// New 该方法用于配合SetConfig，在需要的地方创建实例
func (c *Wrapper) New(ctx context.Context) *Wrapper {
	return &Wrapper{
		Client: NewClient(ctx, c.cfg),
		cfg:    c.cfg,
	}
}
