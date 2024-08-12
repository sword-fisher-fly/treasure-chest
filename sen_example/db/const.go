package db

import "net/url"

const (
	MYSQL    = "mysql"
	TIDB     = "tidb"
	POSTGRES = "postgres"
)

var (
	dbConfigs = map[string]map[string]*SQLConfig{
		"local": {
			"mysql": {
				DBType:   MYSQL,
				Username: "root",
				Password: "root",
				Addr:     "127.0.0.1:3306",
				DBName:   "app_user",
			},
		},
		"local-mysql-test": {
			"mysql": {
				DBType:   MYSQL,
				Username: "root",
				Password: "root",
				Addr:     "127.0.0.1:3306",
				DBName:   "db_test",
				CreateDB: true,
			},
		},
		"dev": {
			"postgres": {
				DBType:   POSTGRES,
				Username: "",
				Password: "",
				Addr:     "",
				DBName:   "",
				Param:    "",
			},
		},
		"matrix": {
			"postgres": {
				DBType:   POSTGRES,
				Username: "root",
				Password: "bqK73Xm7JlLCXVP",
				Addr:     "127.0.0.1:5432",
				DBName:   "app_user",
			},
		},
	}
)

func buildOptions(env string, dbType string, options ...Option) []Option {
	local, ok := dbConfigs[env]
	if !ok {
		panic("no local db config")
	}

	var opts []Option

	if m, ok := local[dbType]; ok {
		if m.DBName != "" {
			opts = append(opts, WithDBName(m.DBName))
		}

		if m.DBType != "" {
			opts = append(opts, WithDBType(m.DBType))
		}

		if m.CreateDB {
			opts = append(opts, WithCreateDB())
		}

		if m.Addr != "" {
			opts = append(opts, WithAddr(m.Addr))
		}

		if m.Username != "" && m.Password != "" {
			opts = append(opts, WithCredential(m.Username, m.Password))
		}

		if m.Param != "" {
			params, err := url.ParseQuery(m.Param)
			if err != nil {
				panic(err)
			}

			var kvs []string
			for k, vv := range params {
				for _, v := range vv {
					kvs = append(kvs, k, v)
				}
			}

			opts = append(opts, WithParams(kvs...))
		}
	}

	opts = append(opts, options...)

	return opts
}
