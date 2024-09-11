package osg

import "os"

type Config struct {
	Endpoint string `yaml:"endpoint" json:"endpoint"`
	// 这里AccessKey和SecretKey并不是判断用户名密码的角色，只为预签名使用
	Signatures []Signature `mapstructure:"signatures"`
}

type Signature struct {
	AccessKey string `mapstructure:"access_key"`
	SecretKey string `mapstructure:"secret_key"`
}

func (cfg Config) MergeEnvs() Config {
	endpoint := cfg.Endpoint
	if v, ok := os.LookupEnv("OSG_ENDPOINT"); ok {
		endpoint = v
	}

	var accessKey, secretKey string

	if v, ok := os.LookupEnv("OSG_ACCESS_KEY"); ok {
		accessKey = v
	}

	if v, ok := os.LookupEnv("OSG_SECRET_KEY"); ok {
		secretKey = v
	}

	cfg.Endpoint = endpoint

	if accessKey != "" && secretKey != "" {
		cfgSignatures := make([]Signature, len(cfg.Signatures)+1)
		cfgSignatures[0] = Signature{accessKey, secretKey}
		copy(cfgSignatures[1:], cfg.Signatures)
		cfg.Signatures = cfgSignatures
	}

	return cfg
}
