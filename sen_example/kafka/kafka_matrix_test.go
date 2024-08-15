package kafka

import (
	"fmt"
	"testing"
	"time"

	"github.com/Shopify/sarama"
)

/*
KAFKA_USERNAME=admin
KAFKA_PASSWORD=rhbIFs3YFNFUwsi
KAFKA_BROKERS=kafka-default-0.kafka-default.component.svc.cluster.local:9092
*/

var (
	matrixTopic = "matrix.device.notify"

	matrixBrokers = []string{
		"10.142.80.59:9092",
	}

	matrixGroupName = "local-matrix"

	matrixUser     = "admin"
	matrixPassword = "rhbIFs3YFNFUwsi"

	// matrixUser     = "kafka"
	// matrixPassword = "test123"

	/*
		admin/rhbIFs3YFNFUwsi
	*/
)

func newMatrixKafkaClient() *KafkaClient {
	return NewKafkaClient(
		WithTopic(matrixTopic),
		WithGroupName(matrixGroupName),
		WithBrokers(matrixBrokers...),
		WithPartitionNum(1),
		WithReplicaNum(1),
		WithUser(matrixUser, matrixPassword),
	)
}

func sendMessages(client *KafkaClient) {
	go func() {
		for i := 0; i < 100; i++ {
			key := fmt.Sprintf("key-new-%d", i)
			value := fmt.Sprintf("value-new-%d", i)
			client.SendMessage([]byte(key), []byte(value))
		}
	}()
}
func TestConsumeNotifyTopic(t *testing.T) {
	client := newMatrixKafkaClient()

	//err := client.CreateTopic()
	//t.Logf("Create topic err: %v", err)
	//err := client.SendMessage([]byte("key1"), []byte("value1"))

	//t.Logf("Send message err: %v", err)

	go client.RunConsumerLoop(matrixTopic, func(msg *sarama.ConsumerMessage) (submittable bool, err error) {
		t.Logf("%s, message: %s", matrixTopic, string(msg.Value))
		return true, nil
	})

	//sendMessages(client)

	time.Sleep(3 * time.Minute)
}
