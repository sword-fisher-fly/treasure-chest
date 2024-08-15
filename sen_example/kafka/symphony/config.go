package symphony

var (
	deviceStateConnectorTopic = "device-state-connector"
	eventTopic                = "v2x-event"
	predictionTopic           = "v2x-prediction"
	algorithmOutputTopic      = "algorithm-output"

	groupName       = "local-group"
	matrixGroupName = "local-matrix-group"

	N = 10000
)

var defaultConnectCloudConfig = []Option{
	WithBrokers([]string{
		"kafka.magnet.com:31900",
		"kafka.magnet.com:31901",
		"kafka.magnet.com:31902",
	}...),
	//WithTopic(deviceStateConnectorTopic),
	WithGroupName(groupName),
	WithPartitionNum(1),
	WithReplicaNum(1),
	WithUser("kafka", "test123"),
}

var defaultMatrixCloudConfig = []Option{
	//WithTopic(deviceStateConnectorTopic),
	WithGroupName(matrixGroupName),
	WithPartitionNum(1),
	WithReplicaNum(1),
	WithVersion("2.2.2"),
}

var defaultMatrix58CloudConfig = append([]Option{
	WithBrokers("10.165.61.58:9092"),
	WithUser("admin", "rKhHVhVHYUk9KlW"),
}, defaultMatrixCloudConfig...)

// var defaultMatrix59CloudConfig = append([]Option{
// 	WithBrokers("10.165.61.59:9092"),
// 	WithUser("admin", "rhbIFs3YFNFUwsi"),
// }, defaultMatrixCloudConfig...)
