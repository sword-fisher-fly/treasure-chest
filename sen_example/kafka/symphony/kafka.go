package symphony

import (
	"context"
	"fmt"
	"log"
	"os"

	"github.com/Shopify/sarama"
)

type KafkaClient struct {
	saramaConfig *sarama.Config //config for admin, producer, consumerGroup
	config       *clientOption
	admin        sarama.ClusterAdmin
	producer     sarama.SyncProducer
	//asyncProducer sarama.AsyncProducer
	consumer sarama.ConsumerGroup
	ctx      context.Context
	cancel   context.CancelFunc
}

func NewKafkaClient(opts ...Option) *KafkaClient {
	c := &KafkaClient{
		saramaConfig: sarama.NewConfig(),
		config: &clientOption{
			partionNum: 1,
			replicaNum: 1,
			brokers:    []string{},
			groupName:  "local-kafka-group",
		},
	}

	sarama.Logger = log.New(os.Stdout, "[sarama] ", log.LstdFlags)

	for _, opt := range opts {
		if err := opt(c.config); err != nil {
			panic(err)
		}
	}

	c.saramaConfig.Version = sarama.V2_8_0_0
	if c.config.version.String() != "0.0.0.0" {
		c.saramaConfig.Version = c.config.version
	}

	if c.config.local {
		c.saramaConfig.Net.SASL.Handshake = false
		c.saramaConfig.Net.SASL.Enable = false

	} else {
		c.saramaConfig.ClientID = "10000001"
		// matrix 2.2.2
		c.saramaConfig.Net.SASL.Handshake = true
		c.saramaConfig.Net.SASL.Enable = true
		c.saramaConfig.Net.SASL.User = c.config.user
		c.saramaConfig.Net.SASL.Password = c.config.password
		// matrix 2.8.1
		// c.saramaConfig.Net.SASL.Version = sarama.SASLHandshakedevice_api
		// c.saramaConfig.Metadata.AllowAutoTopicCreation = false
		// c.saramaConfig.Metadata.Full = false // 默认情况下，避免每次都获取所有topic的metadata
	}

	fmt.Println("==================")
	fmt.Printf("Version: %s\nBrokers: %v\n", c.saramaConfig.Version, c.config.brokers)
	fmt.Println("==================")

	var err error
	c.admin, err = sarama.NewClusterAdmin(c.config.brokers, c.saramaConfig)
	if err != nil {
		panic(err)
	}

	c.saramaConfig.Producer.Return.Successes = true
	c.saramaConfig.Producer.RequiredAcks = sarama.WaitForLocal
	c.producer, err = sarama.NewSyncProducer(c.config.brokers, c.saramaConfig)
	if err != nil {
		panic(err)
	}

	// c.saramaConfig.Producer.Return.Errors = false
	// c.asyncProducer, err = sarama.NewAsyncProducer(c.config.brokers, c.saramaConfig)
	// if err != nil {
	// 	panic(err)
	// }

	c.consumer, err = sarama.NewConsumerGroup(c.config.brokers, c.config.groupName, c.saramaConfig)
	if err != nil {
		panic(err)
	}

	ctx, cancel := context.WithCancel(context.Background())
	c.ctx = ctx
	c.cancel = cancel

	return c
}

func (c *KafkaClient) CreateTopic() error {
	if err := c.admin.CreateTopic(c.config.topic, &sarama.TopicDetail{
		NumPartitions:     int32(c.config.partionNum),
		ReplicationFactor: int16(c.config.replicaNum),
	}, false); err != nil {
		if topicErr, ok := err.(*sarama.TopicError); ok {
			if topicErr.Err == sarama.ErrTopicAlreadyExists || topicErr.Err == sarama.ErrNoError {
				return nil
			}
		}
		return err
	}

	return nil
}

func (c *KafkaClient) SendMessage(key, value []byte) error {
	_, _, err := c.producer.SendMessage(
		&sarama.ProducerMessage{
			Topic: c.config.topic,
			Key:   sarama.ByteEncoder(key),
			Value: sarama.ByteEncoder(value),
		},
	)

	return err
}

// Do not need for-loop
func (c *KafkaClient) RunConsumerLoop(name string, readerFunc ReaderFunc) error {
	consumer := Consumer{
		name:       name,
		readerFunc: readerFunc,
	}

	for {
		if err := c.consumer.Consume(c.ctx, []string{c.config.topic}, &consumer); err != nil {
			fmt.Printf("Consumer topic(%s) encounter error: %v\n", c.config.topic, err)
		}
	}
}

func (c *KafkaClient) Close() error {
	if c.admin != nil {
		c.admin.Close()
	}

	if c.producer != nil {
		c.producer.Close()
	}

	if c.consumer != nil {
		c.consumer.Close()

	}

	return nil
}

type ReaderFunc func(msg *sarama.ConsumerMessage) (submittable bool, err error)

type Consumer struct {
	name       string
	readerFunc ReaderFunc
}

func (consumer *Consumer) Setup(sarama.ConsumerGroupSession) error {
	return nil
}

func (consumer *Consumer) Cleanup(sarama.ConsumerGroupSession) error {
	return nil
}

func (consumer *Consumer) ConsumeClaim(session sarama.ConsumerGroupSession, claim sarama.ConsumerGroupClaim) error {
	fmt.Printf("claim %v init offset: %v, partition: %v\n", claim.Topic(), claim.InitialOffset(), claim.Partition())
	var count int
	for message := range claim.Messages() {
		count++
		fmt.Printf("Count: %d, topic = %s, key = %s, value = %v, partition = %v, offset = %v\n",
			count,
			message.Topic,
			string(message.Key),
			string(message.Value),
			message.Partition,
			message.Offset)
		if consumer.readerFunc != nil {
			_, err := consumer.readerFunc(message)
			if err != nil {
				fmt.Printf("Consumer reader func, err: %v\n", err)
			}
		}
		session.MarkMessage(message, "")
	}

	return nil
}
