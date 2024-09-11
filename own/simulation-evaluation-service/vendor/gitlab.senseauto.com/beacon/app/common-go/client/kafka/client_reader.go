package kafka

import (
	"context"
	"runtime/debug"
	"time"

	"github.com/Shopify/sarama"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

type ReaderFunc func(msg *sarama.ConsumerMessage) (submittable bool, err error)

func (c *Client) RunReaderRoutine(ctx context.Context, readerKey string, opts []ReaderOption, readerFun ReaderFunc) {
	logger := cmlog.Extract(ctx)

	c.setReader(ctx, readerKey, opts...)

	var readerRoutine func()

	readerRoutine = func() {
		defer func() {
			logger.Infof("defer kafka read routine: [%s]", readerKey)

			if err := recover(); err != nil {
				logger.Errorf("panic occur: %v", err)
				logger.Errorf("stacktrace from panic: %v", string(debug.Stack()))

				time.Sleep(5 * time.Second)

				go readerRoutine()
			}
		}()

		logger.Infof("start kafka read routine: [%s]", readerKey)

		for {
			// `Consume` should be called inside an infinite loop, when a
			// server-side rebalance happens, the consumer session will need to be
			// recreated to get the new claims
			if err := c.getReader(ctx, readerKey).Consume(ctx, []string{c.getReaderTopic(ctx, readerKey)},
				&Consumer{
					readerFun: readerFun,
					logger:    logger,
					cfg:       c.cfg,
				},
			); err != nil {
				logger.Panicf("Error from consumer: %v", err)
			}
		}
	}

	go readerRoutine()
}

func (c *Client) setReader(ctx context.Context, readerKey string, opts ...ReaderOption) {
	logger := cmlog.Extract(ctx)

	readerCfg, ok := c.cfg.Reader[readerKey]
	if !ok {
		if err := cmconfig.Global().UnmarshalKey(readerKey, &readerCfg); err != nil {
			logger.Panic(err)
		}
	}

	if err := readerCfg.Validate(); err != nil {
		logger.Panic(err)
	}

	c.readers.Store(readerKey, c.newReader(ctx, readerCfg, opts...))
	c.readerTopics.Store(readerKey, readerCfg.Topic)
}

func (c *Client) newReader(ctx context.Context, cfg ReaderConfig, opts ...ReaderOption) sarama.ConsumerGroup {
	logger := cmlog.Extract(ctx)

	config := c.getDefaultConfig()
	config.Consumer.Offsets.Initial = sarama.OffsetNewest
	config.Consumer.Group.Session.Timeout = 20 * time.Second
	config.Consumer.Group.Heartbeat.Interval = 6 * time.Second

	groupID := cfg.Group
	ro := cfg.toReadOptions()

	for _, opt := range opts {
		ro = opt(ro)
	}

	if ro.offset != nil {
		config.Consumer.Offsets.Initial = *ro.offset
	}

	if ro.groupID != nil {
		groupID = *ro.groupID
	}

	if ro.autoCommit != nil {
		config.Consumer.Offsets.AutoCommit.Enable = *ro.autoCommit
	}

	reader, err := sarama.NewConsumerGroup(c.cfg.Brokers, groupID, config)
	if err != nil {
		logger.Panicf("Error creating consumer group client: %v", err)
	}

	return reader
}

func (c *Client) getReader(ctx context.Context, readerKey string) sarama.ConsumerGroup {
	logger := cmlog.Extract(ctx)

	cg, ok := c.readers.Load(readerKey)
	if !ok {
		logger.Panicf("getReader: consumer group [%v] not initialized", readerKey)
	}

	return cg.(sarama.ConsumerGroup)
}

func (c *Client) getReaderTopic(_ context.Context, readerKey string) string {
	topic, _ := c.readerTopics.Load(readerKey)

	return topic.(string)
}
