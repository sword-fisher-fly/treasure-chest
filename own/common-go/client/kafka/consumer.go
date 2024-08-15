package kafka

import (
	"runtime/debug"

	"github.com/Shopify/sarama"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

// Consumer represents a Sarama consumer group consumer
type Consumer struct {
	cfg       Config
	readerFun ReaderFunc
	logger    cmlog.Logger
}

// Setup is run at the beginning of a new session, before ConsumeClaim
func (c *Consumer) Setup(session sarama.ConsumerGroupSession) error {
	c.logger.Debugf("consumer group session setup, member id: %v", session.MemberID())
	return nil
}

// Cleanup is run at the end of a session, once all ConsumeClaim goroutines have exited
func (c *Consumer) Cleanup(session sarama.ConsumerGroupSession) error {
	c.logger.Debugf("consumer group session cleanup, member id: %v", session.MemberID())
	return nil
}

// ConsumeClaim must start a consumer loop of ConsumerGroupClaim's Messages().
func (c *Consumer) ConsumeClaim(session sarama.ConsumerGroupSession, claim sarama.ConsumerGroupClaim) error {
	c.logger.Debugf("claim %v init offset: %v, partition: %v", claim.Topic(), claim.InitialOffset(), claim.Partition())

	defer func() {
		if err := recover(); err != nil {
			c.logger.Errorf("panic occur: %v", err)
			c.logger.Errorf("stacktrace from panic: %v", string(debug.Stack()))
		}
	}()

	// NOTE:
	// Do not move the code below to a goroutine.
	// The `ConsumeClaim` itself is called within a goroutine, see:
	// https://github.com/Shopify/sarama/blob/main/consumer_group.go#L27-L29
	for msg := range claim.Messages() {
		if c.cfg.Verbose {
			c.logger.Debugf(
				"message at offset %d: topic = %s, partition = %d, %s = %s\n",
				msg.Offset, msg.Topic, msg.Partition, string(msg.Key), string(msg.Value),
			)
		}

		if c.readerFun != nil {
			submittable, err := c.readerFun(msg)
			if err != nil {
				c.logger.Error(err)
			}

			if !submittable {
				continue
			}
		}

		session.MarkMessage(msg, "")
	}

	return nil
}
