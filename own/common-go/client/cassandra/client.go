package cassandra

import (
	"context"
	"errors"
	"fmt"

	"github.com/gocql/gocql"
	"github.com/golang-migrate/migrate/v4"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"

	// initialize db
	_ "github.com/golang-migrate/migrate/v4/database/cassandra"
	_ "github.com/golang-migrate/migrate/v4/source/file"
)

type Client struct {
	*gocql.Session
}

func New(ctx context.Context, cfg Config) *Client {
	return &Client{
		Session: NewSession(ctx, cfg),
	}
}

func (c *Client) Global(ctx context.Context, cfg Config) {
	*c = *New(ctx, cfg)
}

func (c *Client) MigrateUp(ctx context.Context, cfg Config, sourcePath string) error {
	logger := cmlog.Extract(ctx)

	dsn, err := cfg.GetDSN()
	if err != nil {
		return err
	}

	m, err := migrate.New(fmt.Sprintf("file://%v", sourcePath), fmt.Sprintf("cassandra://%v", dsn))
	if err != nil {
		return err
	}

	if err := m.Up(); err != nil {
		if !errors.Is(err, migrate.ErrNoChange) {
			return err
		}
	}

	logger.Info("cassandra migrations succeed")

	return nil
}
