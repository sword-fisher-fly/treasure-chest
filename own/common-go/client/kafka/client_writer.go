package kafka

import (
	"context"
	"errors"
	"sync"

	"github.com/Shopify/sarama"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

func (c *Client) SendMessage(ctx context.Context, writerKey string, message *sarama.ProducerMessage) error {
	logger := cmlog.Extract(ctx)

	c.setWriter(ctx, writerKey)

	writerTopic := c.getWriterTopic(ctx, writerKey)

	topic, err := c.chooseTopic(writerTopic, message)
	if err != nil {
		return err
	}

	message.Topic = topic
	if _, _, err := c.getWriter(ctx, writerKey).SendMessage(message); err != nil {
		return err
	}

	if c.IsVerbose() {
		logger.Debugf("write message topic: %s\n", writerTopic)
	}

	return nil
}

func (c *Client) SendMessages(ctx context.Context, writerKey string, messages []*sarama.ProducerMessage) error {
	logger := cmlog.Extract(ctx)

	c.setWriter(ctx, writerKey)

	writerTopic := c.getWriterTopic(ctx, writerKey)

	for i := range messages {
		topic, err := c.chooseTopic(writerTopic, messages[i])
		if err != nil {
			return err
		}

		messages[i].Topic = topic
	}

	if c.IsVerbose() {
		logger.Debugf("write message topic: %s\n", writerTopic)
	}

	return c.getWriter(ctx, writerKey).SendMessages(messages)
}

// NewWriter 特殊情况下需要单独创建时使用
func (c *Client) NewWriter(ctx context.Context) sarama.SyncProducer {
	return c.newWriter(ctx)
}

func (c *Client) setWriter(ctx context.Context, writerKey string) {
	var newOnce sync.Once

	onceObj, _ := c.writerOnces.LoadOrStore(writerKey, &newOnce)
	once := onceObj.(*sync.Once)
	once.Do(func() {
		logger := cmlog.Extract(ctx)

		writerCfg, ok := c.cfg.Writer[writerKey]
		if !ok {
			if err := cmconfig.Global().UnmarshalKey(writerKey, &writerCfg); err != nil {
				logger.Panic(err)
			}
		}

		if err := writerCfg.Validate(); err != nil {
			logger.Panic(err)
		}

		c.writers.Store(writerKey, c.newWriter(ctx))
		c.writerTopics.Store(writerKey, writerCfg.Topic)
	})
}

func (c *Client) newWriter(ctx context.Context) sarama.SyncProducer {
	logger := cmlog.Extract(ctx)

	config := c.getDefaultConfig()
	config.Producer.RequiredAcks = sarama.NoResponse
	config.Producer.Retry.Max = 10
	config.Producer.Return.Successes = true

	producer, err := sarama.NewSyncProducer(c.cfg.Brokers, config)
	if err != nil {
		logger.Panicf("Error creating producer client: %v", err)
	}

	return producer
}

func (c *Client) getWriter(ctx context.Context, writerKey string) sarama.SyncProducer {
	logger := cmlog.Extract(ctx)

	sp, ok := c.writers.Load(writerKey)
	if !ok {
		logger.Panicf("getWriter: producer [%v] not initialized", writerKey)
	}

	return sp.(sarama.SyncProducer)
}

func (c *Client) getWriterTopic(_ context.Context, writerKey string) string {
	topic, _ := c.writerTopics.Load(writerKey)

	return topic.(string)
}

func (c *Client) chooseTopic(topic string, msg *sarama.ProducerMessage) (string, error) {
	if topic != "" && msg.Topic != "" {
		return "", errors.New("topic must not be specified for both Writer and Message")
	} else if topic == "" && msg.Topic == "" {
		return "", errors.New("topic must be specified for Writer or Message")
	}

	// now we choose the topic, depending on which one is not empty
	if msg.Topic != "" {
		return msg.Topic, nil
	}

	return topic, nil
}
