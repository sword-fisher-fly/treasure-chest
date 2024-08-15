package kafka

import (
	"context"
	"fmt"
	"log"
	"os"
	"path/filepath"
	"sync"
	"time"

	"github.com/Shopify/sarama"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

type Client struct {
	readers      sync.Map // map[string]sarama.ConsumerGroup
	readerTopics sync.Map // map[string]string
	writers      sync.Map // map[string]sarama.SyncProducer
	writerTopics sync.Map // map[string]string
	writerOnces  sync.Map

	cfg Config
}

func New(ctx context.Context, cfg Config) *Client {
	logger := cmlog.Extract(ctx)

	mergedCfg, err := cfg.MergeEnvs()
	if err != nil {
		logger.Panic(err)
	}

	if mergedCfg.Verbose {
		sarama.Logger = log.New(os.Stdout, "[sarama] ", log.LstdFlags)
	}

	if _, err := sarama.ParseKafkaVersion(mergedCfg.Version); err != nil {
		logger.Panic(err)
	}

	return &Client{
		cfg: mergedCfg,
	}
}

func (c *Client) Global(ctx context.Context, cfg Config) {
	*c = *New(ctx, cfg)
}

func (c *Client) IsVerbose() bool {
	return c.cfg.Verbose
}

func (c *Client) CreateTopics(ctx context.Context, topics []TopicConfig) {
	logger := cmlog.Extract(ctx)
	config := c.getDefaultConfig()
	config.Metadata.Full = true // admin允许获取所有topic的metadata

	logger.Infof("creating topics: %v, brokers: %v", topics, c.cfg.Brokers)

	admin, err := sarama.NewClusterAdmin(c.cfg.Brokers, config)
	if err != nil {
		logger.Panic(err)
	}

	logger.Infof("connected to kafka: %v", c.cfg.Brokers)

	for _, t := range topics {
		ft := t.FillDefault()

		if err := admin.CreateTopic(
			ft.Name,
			&sarama.TopicDetail{
				NumPartitions:     ft.Partition,
				ReplicationFactor: ft.Replication,
			},
			false,
		); err != nil {
			if topicErr, ok := err.(*sarama.TopicError); ok {
				if topicErr.Err == sarama.ErrTopicAlreadyExists || topicErr.Err == sarama.ErrNoError {
					continue
				}
			}

			logger.Panic(err)
		}
	}

	logger.Info("kafka topics create succeed")

	err = admin.Close()
	if err != nil {
		logger.Panic(err)
	}
}

func (c *Client) getDefaultConfig() *sarama.Config {
	exeName := filepath.Base(os.Args[0])
	hostname, _ := os.Hostname()

	version, err := sarama.ParseKafkaVersion(c.cfg.Version)
	if err != nil {
		panic(err)
	}

	config := sarama.NewConfig()
	config.ClientID = fmt.Sprintf("%s-%s", exeName, hostname)
	config.Version = version
	config.Net.SASL.Enable = true
	config.Net.SASL.Version = sarama.SASLHandshakeV1
	config.Net.SASL.User = c.cfg.Username
	config.Net.SASL.Password = c.cfg.Password
	config.Net.SASL.Handshake = true
	config.Metadata.AllowAutoTopicCreation = false
	config.Metadata.Full = false // 默认情况下，避免每次都获取所有topic的metadata
	config.Consumer.MaxProcessingTime = time.Duration(c.cfg.MaxProcessingTime) * time.Millisecond

	switch c.cfg.SASLMechanism {
	case sarama.SASLTypeSCRAMSHA256:
		config.Net.SASL.SCRAMClientGeneratorFunc = func() sarama.SCRAMClient { return &XDGSCRAMClient{HashGeneratorFcn: SHA256} }
		config.Net.SASL.Mechanism = sarama.SASLTypeSCRAMSHA256
	case sarama.SASLTypeSCRAMSHA512:
		config.Net.SASL.SCRAMClientGeneratorFunc = func() sarama.SCRAMClient { return &XDGSCRAMClient{HashGeneratorFcn: SHA512} }
		config.Net.SASL.Mechanism = sarama.SASLTypeSCRAMSHA512
	}

	return config
}
