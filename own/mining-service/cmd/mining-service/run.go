package main

import (
	"context"
	"os"
	"os/signal"
	"syscall"

	"github.com/spf13/cobra"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmkafka "gitlab.senseauto.com/beacon/app/common-go/client/kafka"
	cmminio "gitlab.senseauto.com/beacon/app/common-go/client/minio"
	cmsql "gitlab.senseauto.com/beacon/app/common-go/client/sqldb"
	cmzk "gitlab.senseauto.com/beacon/app/common-go/client/zookeeper"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	"gitlab.senseauto.com/beacon/app/common-go/lib/genid"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/service"
)

func attachRunCommand(rootCmd *cobra.Command) {
	runCmd := &cobra.Command{
		Use: "run",
		Run: func(cmd *cobra.Command, args []string) {
			logger := cmlog.New(
				// 请填写自己的服务名称，便于日志查询
				cmlog.WithAppName("app.mining-service"),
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

			srv := service.NewMiningServer(ctx)
			srv.Run(ctx)

			quit := make(chan os.Signal, 1)
			signal.Notify(quit, os.Interrupt, syscall.SIGINT, syscall.SIGQUIT, syscall.SIGTERM)

			<-quit
			logger.Info("receive signal, shutdown.")
			os.Exit(0)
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

	// 初始化kafka
	kafkaCfg := cmkafka.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgKafka, &kafkaCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.Kafka.Global(ctx, kafkaCfg)

	// 初始化zookeeper
	zkCfg := cmzk.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgZookeeper, &zkCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.Zookeeper.SetConfig(ctx, zkCfg)

	// 初始化minio
	minioCfg := cmminio.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgMinio, &minioCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.Minio.Global(ctx, minioCfg)

	// 初始化分布式发号器
	genid.Setup(ctx, os.Getenv(constant.EnvPodIP))
}
