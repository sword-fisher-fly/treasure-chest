package db

import (
	"log"
	"time"

	"gorm.io/driver/mysql"
	"gorm.io/driver/postgres"
	"gorm.io/gorm"
	gormlog "gorm.io/gorm/logger"

	"gorm.io/plugin/dbresolver"
)

const (
	RETRY = 1
)

func OpenDB(opts ...Option) *gorm.DB {
	c := newDefaultConfig()

	for _, opt := range opts {
		if err := opt(c); err != nil {
			panic(err)
		}
	}

	dbLogger := gormlog.Default
	if c.Verbose {
		dbLogger = dbLogger.LogMode(gormlog.Info)
	}

	var (
		db  *gorm.DB
		err error
	)

	for retry := 0; retry < RETRY; retry++ {
		var dialector gorm.Dialector
		switch c.DBType {
		case MYSQL:
			dialector = mysql.Open(c.DSN())
		case POSTGRES:
			dialector = postgres.Open(c.DSN())

		}
		db, err = gorm.Open(dialector, &gorm.Config{Logger: dbLogger})
		if err == nil {
			break
		}
		log.Printf("connecting to %s failed: %v", c.DSN(), err)
		time.Sleep(5 * time.Second)

	}

	maxOpenConns, maxIdleConns := 50, 25
	maxIdleTime := 3600

	if c.MaxOpenConns > 0 {
		maxOpenConns = c.MaxOpenConns
	}

	if c.MaxIdleConns > 0 {
		maxIdleConns = c.MaxIdleConns
	}

	if c.MaxIdleConns > 0 {
		maxIdleTime = c.MaxIdleConns
	}

	if err := db.Use(
		dbresolver.Register(dbresolver.Config{}).
			SetMaxOpenConns(maxOpenConns).
			SetMaxIdleConns(maxIdleConns).
			SetConnMaxIdleTime(time.Duration(maxIdleTime) * time.Second),
	); err != nil {
		panic(err)
	}

	if c.ShowStats {
		go func() {
			m, _ := db.DB()
			ticker := time.NewTicker(5 * time.Second)

			for {
				<-ticker.C
				log.Printf("current %s conn stats: %#v", c.DBType, m.Stats())
			}
		}()
	}

	log.Printf("Connect to db(%s) %s successfully.", c.DBType, c.DSN())

	return db
}
