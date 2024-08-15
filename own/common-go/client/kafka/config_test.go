package kafka

import (
	"bytes"
	"os"
	"testing"

	"github.com/spf13/viper"
	"github.com/stretchr/testify/require"
)

func TestConfig_MergeEnvs_NoSpecifyEnvs(t *testing.T) {
	viper.SetConfigType("yaml")

	bytesCfg := []byte(`
kafka:
  brokers:
    - localhost:9092
  username: admin
  password: admin
  version: 2.2.0
`)

	err := viper.ReadConfig(bytes.NewBuffer(bytesCfg))
	require.NoError(t, err)

	kafkaCfg := Config{}
	err = viper.UnmarshalKey("kafka", &kafkaCfg)
	require.NoError(t, err)

	mergedCfg, err := kafkaCfg.MergeEnvs()
	require.NoError(t, err)

	require.Equal(t, "admin", mergedCfg.Username)
	require.Equal(t, "admin", mergedCfg.Password)
}

func TestConfig_MergeEnvs_SpecifyDefaultEnvs(t *testing.T) {
	viper.SetConfigType("yaml")

	os.Setenv(defaultUsernameKey, "demo_user")
	os.Setenv(defaultPasswordKey, "demo_pass")

	bytesCfg := []byte(`
kafka:
  brokers:
    - localhost:9092
  username: admin
  password: admin
  version: 2.2.0
`)

	err := viper.ReadConfig(bytes.NewBuffer(bytesCfg))
	require.NoError(t, err)

	kafkaCfg := Config{}
	err = viper.UnmarshalKey("kafka", &kafkaCfg)
	require.NoError(t, err)

	mergedCfg, err := kafkaCfg.MergeEnvs()
	require.NoError(t, err)

	require.Equal(t, "demo_user", mergedCfg.Username)
	require.Equal(t, "demo_pass", mergedCfg.Password)
}

func TestConfig_MergeEnvs_SpecifyCustomEnvs(t *testing.T) {
	viper.SetConfigType("yaml")

	os.Setenv("KAFKA_DEFAULT_USERNAME", "demo_user")
	os.Setenv("KAFKA_DEFAULT_PASSWORD", "demo_pass")

	bytesCfg := []byte(`
kafka:
  from_env:
    username_key: KAFKA_DEFAULT_USERNAME
    password_key: KAFKA_DEFAULT_PASSWORD
  brokers:
    - localhost:9092
  username: admin
  password: admin
  version: 2.2.0
`)

	err := viper.ReadConfig(bytes.NewBuffer(bytesCfg))
	require.NoError(t, err)

	kafkaCfg := Config{}
	err = viper.UnmarshalKey("kafka", &kafkaCfg)
	require.NoError(t, err)

	mergedCfg, err := kafkaCfg.MergeEnvs()
	require.NoError(t, err)

	require.Equal(t, "demo_user", mergedCfg.Username)
	require.Equal(t, "demo_pass", mergedCfg.Password)
}
