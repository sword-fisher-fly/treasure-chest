package constant

import "time"

const (
	FlagConfig         = "config"
	FlagVerbose        = "verbose"
	FlagMySQLSource    = "mysql-source"
	FlagPostgresSource = "postgres-source"

	CfgHTTPPort     = "http_port"
	CfgRPCPort      = "rpc_port"
	CfgSQLDB        = "sqldb"
	CfgRedis        = "redis"
	CfgKafka        = "kafka"
	CfgKafkaTopics  = "kafka.topics"
	CfgMinio        = "minio"
	CfgMinioBuckets = "minio.buckets"
	CfgTimeZone     = "time_zone"

	CfgGRPCRoadCaseKey = "grpc.roadcase-gen"
	CfgGRPCDeviceKey   = "grpc.v2x-device"
	CfgGRPCSimcaseKey  = "grpc.simcase-business"
	CfgGRPCAuthKey     = "grpc.auth"

	CfgSimulationManager = "simulation_manager"

	EnvPodIP = "POD_IP"
)

var (
	OssExpireTime                = time.Hour
	DefaultJobTTL          int32 = 100
	DefaultTaskChannelSize       = 100

	DefaultJobResourceExpiration    = 30 * time.Minute
	DefaultTaskPredictionExpiration = 1 * time.Minute
	DefaultMaxCaseExecutionTimeout  = 30 * time.Minute

	DefaultCaseResultExpiration = 2 * time.Minute
)

const (
	SimulationTaskLockID                   = "simulation_task:locker"
	SimulationTaskRoadCaseGenerationLockID = "simulation_task:road_case_gen:locker"
	SimulationTaskSyncRoadCaseLockID       = "simulation_task:road_case_gen:sync:locker"
	SimulationTaskCaseLockIDFormat         = "simulation_task:task_id:%d:case:locker"
	SimulationJobLockID                    = "simulation_job:clean:locker"
	// SimulationCaseTimeoutLockID            = "simulation_case:timeout:locker"
	SimulationTaskPredictionLockerID = "simulation_task:prediction:locker"

	// i.e. /sim-engine-service/<task_id>/<case_id>
	// the same format as the environment variable `ENGINE_ADDRESS` defined as env variable for the model image
	SimEnginePathPrefixFormat = "/sim-engine-service/%d/%d"

	SimEngineIngressRouteFormat = "ingress-engine-%d"
	SimEngineMiddlewareFormat   = "stripprefix-engine-%d"
	SimEngineJobServiceFormat   = "service-engine-%d"

	SimHMIS3PathFormat     = "/simeval/%d/%d/%s.hmi.zip"
	SimLogS3PathFormat     = "/simeval/%d/%d/%s_log.tar"
	RoadSimLogS3PathFormat = "/simeval/%d/sim_%d_log.tar"

	DefaultServiceExposePort = 8080
	DefaultNamespace         = "app"

	MaxPageLimit = 100
	MaxCaseLimit = 1

	MaxScenarioTagSize = 200
)
