package elasticsearch

import (
	"fmt"
	"os"
	"strings"

	es "github.com/elastic/go-elasticsearch/v6"
	"gitlab.senseauto.com/beacon/app/common-go/client/util"
)

type Config struct {
	Addresses []string // A list of Elasticsearch nodes to use.
	Username  string   // Username for HTTP Basic Authentication.
	Password  string   // Password for HTTP Basic Authentication.
}

func (cfg Config) GetEsConfig() (es.Config, error) {
	addrs := cfg.Addresses
	if v, ok := os.LookupEnv("ES_ADDRESS"); ok {
		addrs = strings.Split(v, ";")
	}

	username := cfg.Username
	if v, ok := os.LookupEnv("ES_USERNAME"); ok {
		username = v
	}

	password := cfg.Password
	if v, ok := os.LookupEnv("ES_PASSWORD"); ok {
		password = v
	}

	conf := util.ConfigMap{
		"ES_ADDRESS": strings.Join(addrs, ";"),
	}.TrimSpace()
	if has, key := conf.AnyEmpty(); has {
		return es.Config{}, fmt.Errorf("missing es necessary param %q, please check your config and try again", key)
	}

	return es.Config{
		Addresses: addrs,
		Username:  username,
		Password:  password,
	}, nil
}
