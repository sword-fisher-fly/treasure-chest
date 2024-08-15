package hub

type Client struct {
	hub     *Hub
	receive chan interface{}
}

func NewClient(hub *Hub) *Client {
	client := &Client{
		hub:     hub,
		receive: make(chan interface{}, 512),
	}

	client.hub.register <- client

	return client
}

func (c *Client) GetReceiveCh() <-chan interface{} {
	return c.receive
}

func (c *Client) Close() {
	c.hub.unregister <- c
}
