package main

import (
	"context"

	"github.com/spf13/cobra"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmsql "gitlab.senseauto.com/beacon/app/common-go/client/sqldb"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
)

func attachInitCommand(rootCmd *cobra.Command) {
	initCmd := &cobra.Command{
		Use: "init",
		Run: func(cmd *cobra.Command, args []string) {
			logger := cmlog.New(
				cmlog.WithAppName("app.simulation-evaluation"),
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
		},
	}
	initCmd.Flags().String(constant.FlagConfig, "conf/config.yaml", "set the path of configuration file")
	initCmd.Flags().String(constant.FlagMySQLSource, "migrations/mysql", "set the path of mysql migration files")
	initCmd.Flags().String(constant.FlagPostgresSource, "migrations/postgres", "set the path of postgres migration files")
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
