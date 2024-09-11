package mqtt

import (
	"os"
	"strconv"
)

type Config struct {
	Broker          string
	Port            uint64
	Insecure        bool
	Username        string
	Password        string
	ClientID        string `mapstructure:"client_id"`
	WriteTimeout    int64  `mapstructure:"write_timeout"`
	ReservedSession bool   `mapstructure:"reserved_session"`
}

func (cfg Config) MergeEnvs(m EnvMapper) Config {
	broker := cfg.Broker
	if v, ok := os.LookupEnv(m.Broker); ok {
		broker = v
	}

	port := cfg.Port
	if v, ok := os.LookupEnv(m.Port); ok {
		port, _ = strconv.ParseUint(v, 10, 64)
		if port == 0 {
			port = cfg.Port
		}
	}

	username := cfg.Username
	if v, ok := os.LookupEnv(m.Username); ok {
		username = v
	}

	password := cfg.Password
	if v, ok := os.LookupEnv(m.Password); ok {
		password = v
	}

	cfg.Broker = broker
	cfg.Port = port
	cfg.Username = username
	cfg.Password = password

	return cfg
}
