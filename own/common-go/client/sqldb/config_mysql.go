package sqldb

import (
	"fmt"
	"os"
	"strings"

	"gitlab.senseauto.com/beacon/app/common-go/client/util"
	"gorm.io/driver/mysql"
	"gorm.io/gorm"
)

type MySQLConfig struct {
	Config `mapstructure:",squash"`
}

func (cfg MySQLConfig) GetDSN(useDB bool) (string, error) {
	addr := cfg.Addr
	if v, ok := os.LookupEnv("MYSQL_ADDRESS"); ok {
		addr = v
	}

	dbName := cfg.DBName
	if v, ok := os.LookupEnv("MYSQL_DATABASE"); ok {
		dbName = v
	}

	username := cfg.Username
	if v, ok := os.LookupEnv("MYSQL_USERNAME"); ok {
		username = v
	}

	password := cfg.Password
	if v, ok := os.LookupEnv("MYSQL_PASSWORD"); ok {
		password = v
	}

	protocol := strings.TrimSpace(cfg.Protocol)
	if protocol == "" {
		protocol = "tcp"
	}

	conf := util.ConfigMap{
		"MYSQL_USERNAME": username,
		"MYSQL_PASSWORD": password,
		"MYSQL_ADDRESS":  addr,
		"MYSQL_DATABASE": dbName,
	}.TrimSpace()
	if has, key := conf.AnyEmpty(); has {
		return "", fmt.Errorf("missing mysql necessary param %q, please check your config and try again", key)
	}

	param := ""
	if p := strings.TrimSpace(cfg.Param); p != "" {
		param = fmt.Sprintf("?%v", p)
	}

	if !useDB {
		return fmt.Sprintf("%v:%v@%v(%v)/%v", username, password, protocol, addr, param), nil
	}

	return fmt.Sprintf("%v:%v@%v(%v)/%v%v", username, password, protocol, addr, dbName, param), nil
}

func (cfg MySQLConfig) GetDialector() (func(string) gorm.Dialector, error) {
	return mysql.Open, nil
}
