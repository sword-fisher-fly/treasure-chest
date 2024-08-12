package db

import (
	"fmt"
	"net/url"
)

// params:
//   charset=utf8&parseTime=True&loc=Local&timeout=10s

type SQLConfig struct {
	UseDB        bool
	DBType       string
	Username     string
	Password     string
	Protocol     string
	Addr         string
	DBName       string
	Param        string
	MaxOpenConns int  `mapstructure:"max_open_conns"`
	MaxIdleConns int  `mapstructure:"max_idle_conns"`
	MaxIdleTime  int  `mapstructure:"max_idle_time"`
	ShowStats    bool `mapstructure:"show_stats"`
	CreateDB     bool `mapstructure:"create_db"`
	Verbose      bool
}

type Option func(*SQLConfig) error

func WithDBType(dbType string) Option {
	return func(s *SQLConfig) error {
		s.DBType = dbType
		return nil
	}
}

func WithDBName(db string) Option {
	return func(s *SQLConfig) error {
		s.DBName = db
		return nil
	}
}

func WithProtocol(protocol string) Option {
	return func(s *SQLConfig) error {
		s.Protocol = protocol
		return nil
	}
}

func WithParams(kvs ...string) Option {
	return func(s *SQLConfig) error {
		if len(kvs)%2 != 0 {
			return fmt.Errorf("key and value should occur in pairs")
		}

		var params string
		for i, v := range kvs {
			if i%2 == 1 {
				params += fmt.Sprintf("=%s&", url.QueryEscape(v))
				continue
			}

			params += url.QueryEscape(v)
		}

		if len(params) != 0 {
			s.Param = params[:len(params)-1]
			s.Param = "?" + s.Param
		}

		return nil
	}

}

func WithAddr(addr string) Option {
	return func(s *SQLConfig) error {
		s.Addr = addr
		return nil
	}
}

func WithCredential(userName, password string) Option {
	return func(s *SQLConfig) error {
		s.Username = userName
		s.Password = password
		return nil
	}
}

func WithMaxOpenConns(maxConns int) Option {
	return func(s *SQLConfig) error {
		if maxConns < 1 {
			return fmt.Errorf("max open conns must be equal or greater than 1")
		}

		s.MaxOpenConns = maxConns
		return nil
	}
}

func WithMaxIdleConns(idleConns int) Option {
	return func(s *SQLConfig) error {
		if idleConns < 1 {
			return fmt.Errorf("max idle conns must equal or greater than 1")
		}

		s.MaxIdleConns = idleConns
		return nil
	}
}

func WithMaxIdleTime(v int) Option {
	return func(s *SQLConfig) error {
		s.MaxIdleTime = v
		return nil
	}
}

func WithUseDB() Option {
	return func(s *SQLConfig) error {
		s.UseDB = true
		return nil
	}
}

func WithShowStats(v bool) Option {
	return func(s *SQLConfig) error {
		s.ShowStats = v
		return nil
	}
}

func WithCreateDB() Option {
	return func(s *SQLConfig) error {
		s.CreateDB = true
		return nil
	}
}

func WithVerbose(v bool) Option {
	return func(s *SQLConfig) error {
		s.Verbose = true
		return nil
	}
}

func newDefaultConfig() *SQLConfig {
	return &SQLConfig{
		DBType:       MYSQL,
		MaxOpenConns: 100,
		MaxIdleConns: 100,
		MaxIdleTime:  5, //second
		ShowStats:    true,
		Verbose:      true,
	}
}

func (c SQLConfig) DSN() string {
	var dsn string

	switch c.DBType {
	case MYSQL, TIDB:
		if c.UseDB {
			dsn = fmt.Sprintf("%v:%v@%v(%v)/%v%v", c.Username, c.Password, c.Protocol, c.Addr, c.DBName, c.Param)
		} else {
			dsn = fmt.Sprintf("%v:%v@%v(%v)/%v", c.Username, c.Password, c.Protocol, c.Addr, c.Param)
		}
	case POSTGRES:
		if c.UseDB {
			dsn = fmt.Sprintf("postgres://%v:%v@%v/%v%v", c.Username, c.Password, c.Addr, c.DBName, c.Param)
		} else {
			dsn = fmt.Sprintf("postgres://%v:%v@%v/%v", c.Username, c.Password, c.Addr, c.Param)
		}

	default:
		if c.UseDB {
			dsn = fmt.Sprintf("%v:%v@%v(%v)/%v%v", c.Username, c.Password, c.Protocol, c.Addr, c.DBName, c.Param)
		} else {
			dsn = fmt.Sprintf("%v:%v@%v(%v)/%v", c.Username, c.Password, c.Protocol, c.Addr, c.Param)
		}
	}

	return dsn
}
