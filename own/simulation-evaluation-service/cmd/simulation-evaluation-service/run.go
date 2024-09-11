package main

import (
	"context"
	"os"

	"github.com/spf13/cobra"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmgrpc "gitlab.senseauto.com/beacon/app/common-go/client/grpc"
	cmkafka "gitlab.senseauto.com/beacon/app/common-go/client/kafka"
	cmminio "gitlab.senseauto.com/beacon/app/common-go/client/minio"
	cmredis "gitlab.senseauto.com/beacon/app/common-go/client/redis"
	cmsql "gitlab.senseauto.com/beacon/app/common-go/client/sqldb"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	"gitlab.senseauto.com/beacon/app/common-go/lib/genid"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	cmserver "gitlab.senseauto.com/beacon/app/common-go/server"
	sim_eval_api "gitlab.senseauto.com/beacon/app/proto/api/simulation-evaluation-service/v1"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/service"
)

func attachRunCommand(rootCmd *cobra.Command) {
	runCmd := &cobra.Command{
		Use: "run",
		Run: func(cmd *cobra.Command, args []string) {
			logger := cmlog.New(
				// 请填写自己的服务名称，便于日志查询
				cmlog.WithAppName("app.simulation-evaluation"),
			)

			if verbose, err := cmd.Flags().GetCount(constant.FlagVerbose); err != nil {
				logger.Panic(err)
			} else if verbose != 0 {
				switch {
				case verbose == 1:
					logger.SetLevel(cmlog.DebugLevel)
				case verbose >= 2:
					logger.SetLevel(cmlog.TraceLevel)
				}
			}

			cfgFile, err := cmd.Flags().GetString(constant.FlagConfig)
			if err != nil {
				logger.Panic(err)
			}

			if err := cmconfig.Load(cfgFile); err != nil {
				logger.Panic(err)
			}

			if err := cmconfig.Global().BindPFlags(cmd.Flags()); err != nil {
				logger.Panic(err)
			}

			ctx := cmlog.Inject(context.Background(), logger)
			setups(ctx)

			opts := []cmserver.Option{
				// 集成日志库，如果这里不传入日志实例，程序内部会自己产生一个日志实例
				cmserver.WithLogger(logger),
				cmserver.AddShutdown(),
			}

			srv := service.NewSimulationTaskManager(ctx)
			cmserver.New(opts...).
				ChainRPC(cmconfig.Global().GetInt(constant.CfgRPCPort),
					cmserver.RPCRegister{Register: sim_eval_api.RegisterSimuEvalServiceServer, Server: srv},
				).
				ChainHTTP(cmconfig.Global().GetInt(constant.CfgHTTPPort),
					cmserver.HTTPRegister{Register: sim_eval_api.RegisterSimuEvalServiceHandlerFromEndpoint}).
				Run()
		},
	}
	runCmd.Flags().String(constant.FlagConfig, "conf/config.yaml", "set the path of configuration file")
	runCmd.Flags().CountP(constant.FlagVerbose, "v", "print verbose info")
	rootCmd.AddCommand(runCmd)
}

func setups(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	// 初始化sqldb
	sqldbCfg := cmsql.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgSQLDB, &sqldbCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.SQLDB.Global(ctx, sqldbCfg)

	// 初始化redis
	redisCfg := cmredis.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgRedis, &redisCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.Redis.Global(ctx, redisCfg)

	// 初始化kafka
	kafkaCfg := cmkafka.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgKafka, &kafkaCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.Kafka.Global(ctx, kafkaCfg)

	// 初始化minio
	minioCfg := cmminio.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgMinio, &minioCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.Minio.Global(ctx, minioCfg)

	// 初始化grpc
	deviceCfg := cmgrpc.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgGRPCDeviceKey, &deviceCfg); err != nil {
		logger.Panic(err)
	}

	simcaseCfg := cmgrpc.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgGRPCSimcaseKey, &simcaseCfg); err != nil {
		logger.Panic(err)
	}

	authCfg := cmgrpc.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgGRPCAuthKey, &authCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.GRPC.Global(ctx, map[string]cmgrpc.Config{
		constant.CfgGRPCDeviceKey:  deviceCfg,
		constant.CfgGRPCAuthKey:    authCfg,
		constant.CfgGRPCSimcaseKey: simcaseCfg,
	})

	// 初始化分布式发号器
	genid.Setup(ctx, os.Getenv(constant.EnvPodIP))
}
