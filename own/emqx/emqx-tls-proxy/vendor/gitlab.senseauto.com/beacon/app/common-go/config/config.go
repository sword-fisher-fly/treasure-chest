package config

import "github.com/spf13/viper"

func Load(cfgFilePath string) error {
	viper.SetConfigFile(cfgFilePath)

	return viper.ReadInConfig()
}

func Global() *viper.Viper {
	return viper.GetViper()
}
