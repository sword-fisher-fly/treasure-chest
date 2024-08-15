package symphony

import (
	"sync"
	"testing"
	"time"
)

func newPredictionKafkaClient() *KafkaClient {
	return NewKafkaClient(append([]Option{WithTopic(predictionTopic)}, defaultMatrix58CloudConfig...)...)
}

func newAlgorithmOutputKafkaClient() *KafkaClient {
	return NewKafkaClient(append([]Option{WithTopic(algorithmOutputTopic)}, defaultMatrix58CloudConfig...)...)
}

func TestSendPrediction(t *testing.T) {
	client := newPredictionKafkaClient()

	var wg sync.WaitGroup
	wg.Add(N)

	for i := 0; i < N; i++ {
		t.Logf("Send message #%d", i)
		time.Sleep(time.Second)
		SendPrediction(client, &wg)
	}

	wg.Wait()
}

func TestSendAlgorithmOutput(t *testing.T) {
	client := newAlgorithmOutputKafkaClient()

	var wg sync.WaitGroup
	wg.Add(N)

	for i := 0; i < N; i++ {
		t.Logf("Send message #%d", i)
		time.Sleep(time.Second)
		SendAlgorithmOutput(client, &wg)
	}

	wg.Wait()
}
