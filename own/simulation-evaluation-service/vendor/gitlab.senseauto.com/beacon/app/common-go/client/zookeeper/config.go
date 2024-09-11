package zookeeper

import (
	"fmt"
	"os"
	"strings"
)

type Config struct {
	Servers  []string
	Timeout  int
	Username string
	Password string
}

func (cfg Config) MergeEnvs() (Config, error) {
	servers := cfg.Servers
	if v, ok := os.LookupEnv("ZOOKEEPER_SERVERS"); ok {
		servers = strings.Split(v, ";")
	}

	username := cfg.Username
	if v, ok := os.LookupEnv("ZOOKEEPER_USERNAME"); ok {
		username = v
	}

	password := cfg.Password
	if v, ok := os.LookupEnv("ZOOKEEPER_PASSWORD"); ok {
		password = v
	}

	if len(servers) == 0 {
		return Config{}, fmt.Errorf("missing servers, please check your config and try again")
	}

	return Config{Servers: servers, Timeout: cfg.Timeout, Username: username, Password: password}, nil
}
