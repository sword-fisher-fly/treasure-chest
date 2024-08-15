package kafka

import (
	"testing"
	"time"

	"github.com/Shopify/sarama"
)

var (
	localTopic = "matrix.device.notify-test"

	localBrokers = []string{
		"127.0.0.1:9092",
	}

	localGroupName = "local-group"
)

func newLocalKafkaClient() *KafkaClient {
	return NewKafkaClient(
		WithTopic(localTopic),
		WithGroupName(localGroupName),
		WithBrokers(localBrokers...),
		WithPartitionNum(1),
		//WithReplicaNum(1),
		WithLocal(),
	)
}
func TestLocalConsumeNotifyTopic(t *testing.T) {
	client := newLocalKafkaClient()

	// err := client.CreateTopic()
	// t.Logf("Create topic err: %v", err)
	err := client.SendMessage([]byte("key1"), []byte("value1"))

	t.Logf("Send message err: %v", err)

	go client.RunConsumerLoop(matrixTopic, func(msg *sarama.ConsumerMessage) (submittable bool, err error) {
		t.Logf("%s, message: %s", matrixTopic, string(msg.Value))
		return true, nil
	})

	time.Sleep(10 * time.Minute)
}
