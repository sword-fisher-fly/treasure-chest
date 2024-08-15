package kafka

var hub = make(map[string]*KafkaClient)

func Register(c *KafkaClient) {
	if _, ok := hub[c.config.topic]; ok {
		panic("duplicate kafka topic registered!")
	}

	hub[c.config.topic] = c
}

func Unregister(c *KafkaClient) {
	delete(hub, c.config.topic)
}

func GetKafkaClientByTopic(topic string) *KafkaClient {
	return hub[topic]
}

//key: topic
type KafkaHub struct {
	hub map[string]*KafkaClient
}

func NewKafkaHub() *KafkaHub {
	return &KafkaHub{hub: make(map[string]*KafkaClient)}
}

func (h *KafkaHub) Register(client *KafkaClient) {
	if client == nil {
		return
	}

	if h.hub == nil {
		h.hub = make(map[string]*KafkaClient)
	}

	if _, ok := h.hub[client.config.topic]; ok {
		panic("duplicate topic kafka client register")
	}

	h.hub[client.config.topic] = client
}

func (h *KafkaHub) Unregister(client *KafkaClient) {
	if client == nil {
		return
	}
	delete(h.hub, client.config.topic)
}

func (h *KafkaHub) GetClientByTopic(topic string) *KafkaClient {
	if _, ok := h.hub[topic]; ok {
		return h.hub[topic]
	}

	return nil
}
