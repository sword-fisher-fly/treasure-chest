package constant

import "time"

const (
	FlagConfig         = "config"
	FlagVerbose        = "verbose"
	FlagMySQLSource    = "mysql-source"
	FlagPostgresSource = "postgres-source"

	CfgSQLDB     = "sqldb"
	CfgZookeeper = "zookeeper"

	CfgKafka                    = "kafka"
	CfgKafkaTopics              = "kafka.topics"
	CfgKafkaDeviceTaskReaderKey = "kafka.reader.device-task"
	CfgKafkaCaseResultWriterKey = "kafka.writer.case-result"

	CfgMiningScript        = "python_tools.mining_script_path"
	CfgFileConverterScript = "python_tools.file_converter_script_path"

	CfgMiningInterval = "mining_interval"

	CfgMecData = "mec_data"
	CfgRetry   = "retry"

	CfgRetainTemporaryData = "retain_temporary_data"

	CfgGRPCDataKey   = "grpc.v2x-data-manager"
	CfgGRPCDeviceKey = "grpc.v2x-device"

	CfgMinio        = "minio"
	CfgMinioBuckets = "minio.buckets"

	EnvPodIP = "POD_IP"
)

const (
	MiningInstanceZkPathPrefix = "/mining-instance"
	HashSpaceSize              = 1 << 32

	DataRootDir  = "/tmp"
	MiningMapDir = "/tmp/mec-map"

	ZkReconnectInterval         = 30 * time.Second
	CommandContextTimeout       = 30 * time.Minute
	MaxDeviceTaskCount          = 100
	MaxDownloadMecData          = 500
	MaxPipelineErrMessageLength = 400
)
