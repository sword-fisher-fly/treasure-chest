package sms

import (
	"fmt"
	"os"

	"gitlab.senseauto.com/beacon/app/common-go/client/util"
)

type Config struct {
	RegionID     string `mapstructure:"region_id"`
	AccessKey    string `mapstructure:"access_key"`
	AccessSecret string `mapstructure:"access_secret"`
	Mock         bool   `mapstructure:"mock"`
}

func (cfg Config) MergeEnvs() (Config, error) {
	region := cfg.RegionID
	if v, ok := os.LookupEnv("SMS_ALI_REGION"); ok {
		region = v
	}

	accessKey := cfg.AccessKey
	if v, ok := os.LookupEnv("SMS_ALI_ACCESS_KEY"); ok {
		accessKey = v
	}

	accessSecrect := cfg.AccessSecret
	if v, ok := os.LookupEnv("SMS_ALI_ACCESS_SECRET"); ok {
		accessSecrect = v
	}

	conf := util.ConfigMap{
		"REGION_ID":     region,
		"ACCESS_KEY":    accessKey,
		"ACCESS_SECRET": accessSecrect,
	}.TrimSpace()
	if has, key := conf.AnyEmpty(); has {
		return Config{}, fmt.Errorf("missing sms necessary param %q, please check your config and try again", key)
	}

	return Config{RegionID: region, AccessKey: accessKey, AccessSecret: accessSecrect}, nil
}
