package symphony

import (
	"sync"
	"testing"
	"time"
)

func newEventKafkaClient() *KafkaClient {
	return NewKafkaClient(append([]Option{WithTopic(eventTopic)}, defaultMatrix58CloudConfig...)...)
}

func TestSendEvent(t *testing.T) {
	client := newEventKafkaClient()

	var wg sync.WaitGroup
	wg.Add(N)

	for i := 0; i < N; i++ {
		t.Logf("Send event #%d", i)
		time.Sleep(time.Second)
		SendEvent(client, &wg)
	}

	wg.Wait()
}
