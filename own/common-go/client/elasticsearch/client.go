package elasticsearch

import (
	"context"

	"github.com/elastic/go-elasticsearch/v6"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

func NewClient(ctx context.Context, cfg Config) *elasticsearch.Client {
	logger := cmlog.Extract(ctx)

	conf, err := cfg.GetEsConfig()
	if err != nil {
		logger.Panic(err.Error())
	}

	client, err := elasticsearch.NewClient(conf)
	if err != nil {
		logger.Panic(err.Error())
	}

	return client
}
