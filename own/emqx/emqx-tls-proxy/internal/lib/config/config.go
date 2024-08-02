package config

import (
	"context"

	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/lib/constant"
)

var (
	tlsConfig TLSConfig
	ocspCfg   OCSPConfig
	emqxCfg   EMQXConfig
)

type TLSConfig struct {
	VerifyPeer bool   `mapstructure:"verify_peer"`
	CAFile     string `mapstructure:"ca_file"`
	CertFile   string `mapstructure:"cert_file"`
	KeyFile    string `mapstructure:"key_file"`
}

type OCSPConfig struct {
	Enabled bool   `mapstructure:"enabled"`
	Addr    string `mapstructure:"addr"`
	Timeout int    `mapstructure:"timeout"`
}

type EMQXConfig struct {
	Addr    string `mapstructure:"addr"`
	Timeout int    `mapstructure:"timeout"`
}

func InitConfig(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	if err := cmconfig.Global().UnmarshalKey(constant.CfgTLS, &tlsConfig); err != nil {
		logger.Panic(err)
	}

	if err := cmconfig.Global().UnmarshalKey(constant.CfgOCSP, &ocspCfg); err != nil {
		logger.Panic(err)
	}

	if err := cmconfig.Global().UnmarshalKey(constant.CfgEMQX, &emqxCfg); err != nil {
		logger.Panic(err)
	}
}

func GetTLSConfig() *TLSConfig {
	return &tlsConfig
}

func GetOCSPConfig() *OCSPConfig {
	return &ocspCfg
}

func GetEMQXConfig() *EMQXConfig {
	return &emqxCfg
}
