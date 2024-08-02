package main

import (
	"github.com/spf13/cobra"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/lib/constant"
)

func attachInitCommand(rootCmd *cobra.Command) {
	initCmd := &cobra.Command{
		Use: "init",
		Run: func(cmd *cobra.Command, args []string) {
			logger := cmlog.New(
				cmlog.WithAppName("app.emqx-tls-proxy"),
			)
			// ctx := cmlog.Inject(context.Background(), logger)

			cfgFile, err := cmd.Flags().GetString(constant.FlagConfig)
			if err != nil {
				logger.Panic(err)
			}

			if err := cmconfig.Load(cfgFile); err != nil {
				logger.Panic(err)
			}
		},
	}
	initCmd.Flags().String(constant.FlagConfig, "conf/config.yaml", "set the path of configuration file")
	rootCmd.AddCommand(initCmd)
}
