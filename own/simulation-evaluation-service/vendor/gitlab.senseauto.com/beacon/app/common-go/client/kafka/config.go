package kafka

import (
	"fmt"
	"os"
	"strings"

	"github.com/Shopify/sarama"
)

const (
	defaultBrokersKey  = "KAFKA_BROKERS"
	defaultUsernameKey = "KAFKA_USERNAME"
	defaultPasswordKey = "KAFKA_PASSWORD"
)

type Env struct {
	BrokersKey  string `mapstructure:"brokers_key"`
	UsernameKey string `mapstructure:"username_key"`
	PasswordKey string `mapstructure:"password_key"`
}

type Config struct {
	FromEnv           *Env `mapstructure:"from_env"`
	Brokers           []string
	Timeout           int
	Username          string
	Password          string
	Verbose           bool
	Version           string
	MaxProcessingTime int                  `mapstructure:"max_processing_time"`
	SASLMechanism     sarama.SASLMechanism `mapstructure:"sasl_mechanism"`
	Writer            map[string]WriterConfig
	Reader            map[string]ReaderConfig
}

func (cfg Config) MergeEnvs() (Config, error) {
	fromEnv := cfg.FromEnv
	if fromEnv == nil {
		fromEnv = &Env{
			BrokersKey:  defaultBrokersKey,
			UsernameKey: defaultUsernameKey,
			PasswordKey: defaultPasswordKey,
		}
	}

	brokers := cfg.Brokers
	username := cfg.Username
	password := cfg.Password

	if fromEnv.BrokersKey != "" {
		if v, ok := os.LookupEnv(fromEnv.BrokersKey); ok {
			brokers = strings.Split(v, ";")
		}
	}

	if fromEnv.UsernameKey != "" {
		if v, ok := os.LookupEnv(fromEnv.UsernameKey); ok {
			username = v
		}
	}

	if fromEnv.PasswordKey != "" {
		if v, ok := os.LookupEnv(fromEnv.PasswordKey); ok {
			password = v
		}
	}

	version := sarama.V2_8_0_0.String()
	if cfg.Version != "" {
		version = cfg.Version
	}

	saslMechanism := sarama.SASLMechanism(sarama.SASLTypePlaintext)
	if cfg.SASLMechanism != "" {
		saslMechanism = cfg.SASLMechanism
	}

	timeout := cfg.Timeout
	if timeout <= 0 {
		timeout = 10
	}

	if len(brokers) == 0 {
		return Config{}, fmt.Errorf("missing brokers, please check your config and try again")
	}

	maxProcessingTime := cfg.MaxProcessingTime
	if maxProcessingTime <= 0 {
		maxProcessingTime = 1000
	}

	return Config{
		FromEnv:           fromEnv,
		Brokers:           brokers,
		Timeout:           timeout,
		Username:          username,
		Password:          password,
		Verbose:           cfg.Verbose,
		SASLMechanism:     saslMechanism,
		Version:           version,
		MaxProcessingTime: maxProcessingTime,
		Reader:            cfg.Reader,
		Writer:            cfg.Writer,
	}, nil
}

type TopicConfig struct {
	Name        string
	Partition   int32
	Replication int16
}

func (t TopicConfig) FillDefault() TopicConfig {
	newT := t

	if t.Partition <= 0 {
		newT.Partition = 24
	}

	if t.Replication <= 0 {
		newT.Replication = 3
	}

	return newT
}

type WriterConfig struct {
	Topic string
}

func (w WriterConfig) Validate() error {
	if w.Topic == "" {
		return fmt.Errorf("topic can't be empty")
	}

	return nil
}

type ReaderConfig struct {
	Topic  string
	Group  string
	Offset struct {
		InitOldest        bool `mapstructure:"init_oldest"`
		DisableAutoCommit bool `mapstructure:"disable_auto_commit"`
	}
}

func (r ReaderConfig) Validate() error {
	if r.Topic == "" {
		return fmt.Errorf("topic can't be empty")
	}

	if r.Group == "" {
		return fmt.Errorf("group can't be empty")
	}

	return nil
}

func (r ReaderConfig) toReadOptions() *readerOptions {
	startOffset := sarama.OffsetNewest
	if r.Offset.InitOldest {
		startOffset = sarama.OffsetOldest
	}

	autoCommit := !r.Offset.DisableAutoCommit

	return &readerOptions{
		offset:     &startOffset,
		groupID:    &r.Group,
		autoCommit: &autoCommit,
	}
}
