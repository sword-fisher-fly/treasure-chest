package main

import (
	"context"

	"github.com/spf13/cobra"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmkafka "gitlab.senseauto.com/beacon/app/common-go/client/kafka"
	cmminio "gitlab.senseauto.com/beacon/app/common-go/client/minio"
	cmsql "gitlab.senseauto.com/beacon/app/common-go/client/sqldb"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/lib/constant"
)

func attachInitCommand(rootCmd *cobra.Command) {
	initCmd := &cobra.Command{
		Use: "init",
		Run: func(cmd *cobra.Command, args []string) {
			logger := cmlog.New(
				cmlog.WithAppName("app.mining-service"),
			)
			ctx := cmlog.Inject(context.Background(), logger)

			cfgFile, err := cmd.Flags().GetString(constant.FlagConfig)
			if err != nil {
				logger.Panic(err)
			}

			if err := cmconfig.Load(cfgFile); err != nil {
				logger.Panic(err)
			}

			initSQLDB(ctx, cmd)

			initKafka(ctx)

			initMinio(ctx)
		},
	}
	initCmd.Flags().String(constant.FlagConfig, "conf/config.yaml", "set the path of configuration file")
	initCmd.Flags().String(constant.FlagPostgresSource, "migrations/postgres", "set the path of postgres migration files")
	initCmd.Flags().String(constant.FlagMySQLSource, "migrations/mysql", "set the path of mysql migration files")
	rootCmd.AddCommand(initCmd)
}

func initSQLDB(ctx context.Context, cmd *cobra.Command) {
	logger := cmlog.Extract(ctx)

	cfg := cmsql.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgSQLDB, &cfg); err != nil {
		logger.Panic(err)
	}

	mysqlSrcPath, err := cmd.Flags().GetString(constant.FlagMySQLSource)
	if err != nil {
		logger.Panic(err)
	}

	pgsqlSrcPath, err := cmd.Flags().GetString(constant.FlagPostgresSource)
	if err != nil {
		logger.Panic(err)
	}

	srcPaths := cmsql.NewSourcePathMapper().ForMySQL(mysqlSrcPath).ForPostgres(pgsqlSrcPath)
	if err := cmclient.SQLDB.MigrateUp(ctx, cfg, srcPaths); err != nil {
		logger.Panic(err)
	}
}

func initKafka(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	kafkaCfg := cmkafka.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgKafka, &kafkaCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.Kafka.Global(ctx, kafkaCfg)

	topicCfgs := []cmkafka.TopicConfig{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgKafkaTopics, &topicCfgs); err != nil {
		logger.Panic(err)
	}

	cmclient.Kafka.CreateTopics(ctx, topicCfgs)
}

func initMinio(ctx context.Context) {
	logger := cmlog.Extract(ctx)

	minioCfg := cmminio.Config{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgMinio, &minioCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.Minio.Global(ctx, minioCfg)

	buckets := []string{}
	if err := cmconfig.Global().UnmarshalKey(constant.CfgMinioBuckets, &buckets); err != nil {
		logger.Panic(err)
	}

	for _, b := range buckets {
		if err := cmclient.Minio.EnsureBucket(ctx, b, cmminio.Option.WithAutoCreate(true)); err != nil {
			logger.Panic(err)
		}
	}
}
