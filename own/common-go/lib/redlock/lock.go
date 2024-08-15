package redlock

import (
	"time"

	"github.com/go-redis/redis/v8"
	"github.com/go-redsync/redsync/v4"
	"github.com/go-redsync/redsync/v4/redis/goredis/v8"
	"gitlab.senseauto.com/beacon/app/common-go/client"
)

func NewMutex(key string, opts ...Option) *redsync.Mutex {
	o := &options{
		client: client.Redis.Client,
		expiry: 3 * time.Second,
		tries:  3,
		delay:  100 * time.Millisecond,
	}

	for _, opt := range opts {
		opt(o)
	}

	rs := redsync.New(goredis.NewPool(o.client))

	return rs.NewMutex(key,
		redsync.WithExpiry(o.expiry),
		redsync.WithTries(o.tries),
		redsync.WithRetryDelay(o.delay),
	)
}

type options struct {
	client *redis.Client
	expiry time.Duration
	delay  time.Duration
	tries  int
}

type Option func(*options)

func WithClient(client *redis.Client) Option {
	return func(o *options) {
		o.client = client
	}
}

func WithExpiry(expiry time.Duration) Option {
	return func(o *options) {
		o.expiry = expiry
	}
}

func WithDelay(delay time.Duration) Option {
	return func(o *options) {
		o.delay = delay
	}
}

func WithTries(tries int) Option {
	return func(o *options) {
		o.tries = tries
	}
}
