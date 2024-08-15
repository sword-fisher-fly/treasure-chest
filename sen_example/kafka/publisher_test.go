package kafka

import (
	"testing"
	"time"

	"github.com/Shopify/sarama"
)

var (
	loacalBrokers = []string{"10.142.80.59:9092"}
	topic         = "matrix.device.notify-test"
)

func TestProducer(t *testing.T) {
	config := sarama.NewConfig()
	config.Version = sarama.V2_8_1_0
	//config.Version = sarama.V2_2_2_0
	config.Net.SASL.Handshake = true
	config.Net.SASL.Enable = true
	config.Net.SASL.User = "admin"
	config.Net.SASL.Password = "rhbIFs3YFNFUwsi"

	// matrixUser     = "admin"
	// matrixPassword = "rhbIFs3YFNFUwsi"
	// admin, err := sarama.NewClusterAdmin(localBrokers, config)
	// if err != nil {
	// 	t.Fatalf("new cluster admin failed, err: %v", err)
	// }

	// if err := admin.CreateTopic(topic, &sarama.TopicDetail{
	// 	NumPartitions:     int32(1),
	// 	ReplicationFactor: int16(1),
	// }, false); err != nil {
	// 	t.Fatalf("failed to create topic, err: %v", err)
	// }

	//config.Producer.
	//config.Net.MaxOpenRequests = 1
	Producer(config, loacalBrokers, topic)
	time.Sleep(1 * time.Minute)
}
