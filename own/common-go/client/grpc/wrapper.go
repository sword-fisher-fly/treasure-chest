package grpc

import (
	"context"
	"time"

	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"google.golang.org/grpc"
	"google.golang.org/grpc/metadata"
)

type Wrapper struct {
	conns map[string]*grpc.ClientConn
	cfgs  map[string]Config
}

func New(ctx context.Context, key string, cfg Config) *Wrapper {
	return &Wrapper{
		conns: map[string]*grpc.ClientConn{
			key: NewConn(ctx, cfg),
		},
		cfgs: map[string]Config{
			key: cfg,
		},
	}
}

func (c *Wrapper) Global(ctx context.Context, cfgs map[string]Config) {
	logger := cmlog.Extract(ctx)

	c.cfgs = cfgs
	c.conns = map[string]*grpc.ClientConn{}

	for key, cfg := range cfgs {
		logger.Debugf("initializing %v grpc client", key)

		c.conns[key] = NewConn(ctx, cfg)
	}
}

func (c *Wrapper) GetConn(key string) *grpc.ClientConn {
	return c.conns[key]
}

func (c *Wrapper) GetConfig(key string) Config {
	return c.cfgs[key]
}

type ContextProcessor = func(ctx context.Context) (context.Context, error)

func (c *Wrapper) NewContext(ctx context.Context, key string, processor ...ContextProcessor) (context.Context, context.CancelFunc) {
	logger := cmlog.Extract(ctx)

	toCtx := ctx
	for _, p := range processor {
		if pCtx, err := p(toCtx); err != nil {
			logger.Errorf("grpc NewContext: %v", err)
		} else {
			toCtx = pCtx
		}
	}

	outMD, ok := metadata.FromIncomingContext(toCtx)
	if !ok {
		outMD = metadata.MD{}
	}

	if md, ok := metadata.FromOutgoingContext(toCtx); ok {
		for k, v := range md {
			outMD.Set(k, v...)
		}
	}

	outCtx := metadata.NewOutgoingContext(context.Background(), outMD)
	timeout := defaultTimeout

	cfg, ok := c.cfgs[key]
	if ok {
		timeout = cfg.Timeout
		if cfg.Timeout <= 0 {
			timeout = defaultTimeout
		}
	}

	return context.WithTimeout(outCtx, time.Second*time.Duration(timeout))
}
