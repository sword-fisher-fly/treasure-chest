package symphony

import (
	"sync"
	"testing"
	"time"
)

func newSymphonyKafkaClient() *KafkaClient {
	// Connect cloud
	//return NewKafkaClient(append([]Option{WithTopic(deviceStateConnectorTopic)}, defaultConnectCloudConfig...)...)
	// Matrix 58  defaultMatrix58CloudConfig
	return NewKafkaClient(append([]Option{WithTopic(deviceStateConnectorTopic)}, defaultMatrix58CloudConfig...)...)
}

func TestMockSendSymphonyData(t *testing.T) {
	client := newSymphonyKafkaClient()

	var wg sync.WaitGroup
	wg.Add(N)

	for i := 0; i < N; i++ {
		t.Logf("Send message #%d", i)
		time.Sleep(time.Second)
		SendCarCANData(client, &wg)
	}

	wg.Wait()
}
