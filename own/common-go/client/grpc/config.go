package grpc

const (
	defaultTimeout = 10
)

type Config struct {
	Address     string
	Timeout     int
	MaxSendSize int `mapstructure:"max_send_size"`
	MaxRecvSize int `mapstructure:"max_recv_size"`
	Secure      bool
	NotBlock    bool `mapstructure:"not_block"`
}
