package cassandra

import (
	"context"
	"time"

	"github.com/gocql/gocql"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

func NewSession(ctx context.Context, cfg Config) *gocql.Session {
	logger := cmlog.Extract(ctx)

	cfg, err := cfg.MergeEnvs()
	if err != nil {
		logger.Panic(err)
	}

	cluster := gocql.NewCluster(cfg.Hosts...)
	cluster.Port = cfg.Port
	cluster.Authenticator = gocql.PasswordAuthenticator{Username: cfg.Username, Password: cfg.Password}
	cluster.Keyspace = cfg.Keyspace
	cluster.ProtoVersion = cfg.Protocol
	cluster.ConnectTimeout = time.Duration(cfg.Timeout) * time.Second
	cluster.Timeout = time.Duration(cfg.Timeout) * time.Second
	cluster.ReconnectionPolicy = &gocql.ExponentialReconnectionPolicy{
		MaxRetries:      cfg.ReconnectMaxRetries,
		InitialInterval: 1 * time.Second,
		MaxInterval:     10 * time.Second,
	}

	if cfg.Consistency != "" {
		consistency, err := cfg.GetConsistency()
		if err != nil {
			logger.Panic(err)
		}

		cluster.Consistency = consistency
	}

	session, err := cluster.CreateSession()
	if err != nil {
		logger.Panic(err)
	}

	return session
}
