package minio

import "os"

type Config struct {
	Endpoint       string
	AccessKey      string `mapstructure:"access_key"`
	SecretKey      string `mapstructure:"secret_key"`
	Token          string
	Secure         bool
	RetainEndpoint bool `mapstructure:"retain_endpoint"`
}

func (cfg Config) MergeEnvs() Config {
	endpoint := cfg.Endpoint

	if !cfg.RetainEndpoint {
		if v, ok := os.LookupEnv("MINIO_ENDPOINT"); ok {
			endpoint = v
		}
	}

	accessKey := cfg.AccessKey
	if v, ok := os.LookupEnv("MINIO_ACCESS_KEY"); ok {
		accessKey = v
	}

	secretKey := cfg.SecretKey
	if v, ok := os.LookupEnv("MINIO_SECRET_KEY"); ok {
		secretKey = v
	}

	cfg.Endpoint = endpoint
	cfg.AccessKey = accessKey
	cfg.SecretKey = secretKey

	return cfg
}
