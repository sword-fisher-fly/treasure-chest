package db

import "testing"

func TestDBConfig(t *testing.T) {
	testcases := []struct {
		name        string
		dbType      string
		dbName      string
		protocol    string
		addr        string
		userName    string
		password    string
		params      []string
		expectedDSN string
	}{
		{
			name:        "mysql dsn",
			dbType:      MYSQL,
			dbName:      "app",
			protocol:    "tcp",
			addr:        "127.0.0.1:3306",
			userName:    "mysql",
			password:    "mysql123",
			params:      []string{"sslmode", "disable", "TimeZone", "Asia/Shanghai"},
			expectedDSN: "mysql:mysql123@tcp(127.0.0.1:3306)/app?sslmode=disable&TimeZone=Asia%2FShanghai",
		},
		{
			name:        "postgres dsn",
			dbType:      POSTGRES,
			dbName:      "app",
			protocol:    "tcp",
			addr:        "127.0.0.1:5432",
			userName:    "postgres",
			password:    "postgres123",
			params:      []string{"sslmode", "disable", "TimeZone", "Asia/Shanghai"},
			expectedDSN: "postgres://postgres:postgres123@127.0.0.1:5432/app?sslmode=disable&TimeZone=Asia%2FShanghai",
		},
	}

	for _, tc := range testcases {
		t.Run(tc.name, func(t *testing.T) {
			cfg := newDefaultConfig()

			opts := []Option{
				WithDBType(tc.dbType),
				WithUseDB(),
				WithDBName(tc.dbName),
				WithProtocol(tc.protocol),
				WithCredential(tc.userName, tc.password),
				WithAddr(tc.addr),
				WithParams(tc.params...),
			}

			for _, opt := range opts {
				if err := opt(cfg); err != nil {
					t.Fatalf("failed to apply option to db config, err: %v", err)
				}
			}

			t.Logf("DSN: %s", cfg.DSN())

			if tc.expectedDSN != cfg.DSN() {
				t.Fatalf("failed to generate data source name, got %s, but want %s", cfg.DSN(), tc.expectedDSN)
			}
		})
	}
}
