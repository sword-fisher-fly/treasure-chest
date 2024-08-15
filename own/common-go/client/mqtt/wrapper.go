package mqtt

import (
	"context"
	"fmt"

	mqtt "github.com/eclipse/paho.mqtt.golang"
)

const (
	sharedSubscriptionPrefix = "$share/%v/%v"
)

type Wrapper struct {
	mqtt.Client
}

func New(ctx context.Context, cfg Config, optFunc ...func(opt *CustomOptions)) *Wrapper {
	opts := &CustomOptions{}
	for _, f := range optFunc {
		f(opts)
	}

	return &Wrapper{
		Client: NewClient(ctx, cfg, opts),
	}
}

func (c *Wrapper) Global(ctx context.Context, cfg Config) {
	*c = *New(ctx, cfg, WithMqttEnvMapper(DefaultEnvMapper))
}

func (c *Wrapper) SharedGroupPrefix(topic string, groupID string) string {
	if len(groupID) > 0 {
		return fmt.Sprintf(sharedSubscriptionPrefix, groupID, topic)
	}

	return topic
}
