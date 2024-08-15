package symphony

import "github.com/Shopify/sarama"

type Option func(*clientOption) error

type clientOption struct {
	local      bool
	user       string
	password   string
	topic      string
	partionNum int
	replicaNum int
	version    sarama.KafkaVersion
	brokers    []string
	groupName  string
}

func WithTopic(topic string) Option {
	return func(co *clientOption) error {
		co.topic = topic
		return nil
	}
}

func WithLocal() Option {
	return func(co *clientOption) error {
		co.local = true
		return nil
	}
}

func WithPartitionNum(num int) Option {
	return func(co *clientOption) error {
		co.partionNum = num
		return nil
	}
}

func WithReplicaNum(rnum int) Option {
	return func(co *clientOption) error {
		co.replicaNum = rnum
		return nil
	}
}

func WithBrokers(brokers ...string) Option {
	return func(co *clientOption) error {
		co.brokers = append(co.brokers, brokers...)
		return nil
	}
}

func WithGroupName(group string) Option {
	return func(co *clientOption) error {
		co.groupName = group
		return nil
	}
}

func WithUser(user string, password string) Option {
	return func(co *clientOption) error {
		co.user = user
		co.password = password
		return nil
	}
}

func WithVersion(version string) Option {
	return func(co *clientOption) error {
		ver, err := sarama.ParseKafkaVersion(version)
		if err != nil {
			return err
		}

		co.version = ver

		return nil
	}
}
