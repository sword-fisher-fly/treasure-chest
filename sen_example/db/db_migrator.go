package db

import (
	"errors"
	"fmt"
	"log"
	"strings"

	"github.com/go-sql-driver/mysql"
	"github.com/golang-migrate/migrate/v4"
	_ "github.com/golang-migrate/migrate/v4/database/mysql"
	_ "github.com/golang-migrate/migrate/v4/source/file"

	"github.com/jackc/pgconn"
)

const (
	defaultMysqlSourcePath    = "migrations/mysql"
	defaultPostgresSourcePath = "migrations/postgres"
)

func MigrateUp(sourcePath string, opts ...Option) error {
	cfg := newDefaultConfig()

	for _, opt := range opts {
		if err := opt(cfg); err != nil {
			return err
		}
	}

	if cfg.CreateDB {
		db := OpenDB(opts...)
		if err := db.Exec(fmt.Sprintf("CREATE DATABASE %s;", QuoteTo(db, cfg.DBName))).Error; err != nil {
			switch e := err.(type) {
			case *pgconn.PgError:
				// duplicate_database
				if e.Code != "42P04" {
					return err
				}
			case *mysql.MySQLError:
				// ER_DB_CREATE_EXISTS
				if e.Number != 1007 {
					return err
				}
			default:
				return err
			}
		}
	}

	stripScheme := func(dsn string, dbType string) string {
		return strings.TrimPrefix(dsn, fmt.Sprintf("%s://", dbType))
	}

	for _, opt := range []Option{
		WithUseDB(),
	} {
		if err := opt(cfg); err != nil {
			return err
		}
	}

	sourceURL := fmt.Sprintf("file://%v", sourcePath)
	databaseURL := fmt.Sprintf("%s://%s", cfg.DBType, stripScheme(cfg.DSN(), cfg.DBType))
	log.Printf(`
sourceURL: %s
databaseURL: %s
	`, sourceURL, databaseURL)

	m, err := migrate.New(sourceURL, databaseURL)
	if err != nil {
		log.Printf("@@@@ migrate new failed, err: %v", err)
		return err
	}

	if err := m.Up(); err != nil {
		log.Printf("@@@@ migrate up failed, err: %v", err)

		if !errors.Is(err, migrate.ErrNoChange) {
			return err
		}
	}

	log.Printf("%s migrations succeed", cfg.DBType)

	return nil
}
