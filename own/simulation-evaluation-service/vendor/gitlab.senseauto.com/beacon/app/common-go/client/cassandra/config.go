package cassandra

import (
	"fmt"
	"math"
	"os"
	"strings"

	"github.com/gocql/gocql"
)

type Config struct {
	Hosts               []string
	Port                int
	Username            string
	Password            string
	Keyspace            string
	Protocol            int
	Consistency         string
	Timeout             int
	ReconnectMaxRetries int `mapstructure:"reconnect_max_retries"`
}

func (cfg Config) MergeEnvs() (Config, error) {
	hosts := cfg.Hosts
	if v, ok := os.LookupEnv("CASSANDRA_HOSTS"); ok {
		hosts = strings.Split(v, ";")
	}

	if len(hosts) == 0 {
		return Config{}, fmt.Errorf("missing hosts, please check your config and try again")
	}

	port := cfg.Port
	if port <= 0 {
		return Config{}, fmt.Errorf("invalid port, please check your config and try again")
	}

	username := cfg.Username
	if v, ok := os.LookupEnv("CASSANDRA_USER"); ok {
		username = v
	}

	password := cfg.Password
	if v, ok := os.LookupEnv("CASSANDRA_PASSWORD"); ok {
		password = v
	}

	keyspace := cfg.Keyspace
	if keyspace == "" {
		return Config{}, fmt.Errorf("missing keyspace, please check your config and try again")
	}

	protocol := cfg.Protocol
	if protocol == 0 {
		protocol = 3
	}

	reconnectMaxRetries := cfg.ReconnectMaxRetries
	if reconnectMaxRetries == 0 {
		reconnectMaxRetries = math.MaxInt
	}

	if cfg.Consistency != "" {
		if _, err := cfg.GetConsistency(); err != nil {
			return Config{}, err
		}
	}

	timeout := cfg.Timeout
	if timeout <= 0 {
		timeout = 10
	}

	return Config{
		Hosts: hosts, Port: port,
		Username: username, Password: password,
		Keyspace: keyspace, Protocol: protocol, Timeout: timeout,
		ReconnectMaxRetries: reconnectMaxRetries,
	}, nil
}

func (cfg Config) GetDSN() (string, error) {
	c, err := cfg.MergeEnvs()
	if err != nil {
		return "", err
	}

	return fmt.Sprintf(
		"%v:%v/%v?username=%v&password=%v&protocol=%v&consistency=%v",
		c.Hosts[0], c.Port, c.Keyspace,
		c.Username, c.Password,
		c.Protocol, "ALL",
	), nil
}

func (cfg Config) GetConsistency() (gocql.Consistency, error) {
	var c gocql.Consistency
	if err := c.UnmarshalText([]byte(strings.ToUpper(cfg.Consistency))); err != nil {
		return c, err
	}

	return c, nil
}
