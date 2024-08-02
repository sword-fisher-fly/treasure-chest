package main

import (
	"context"

	"github.com/spf13/cobra"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"

	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/lib/config"
	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/lib/constant"
	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/service/proxy"
)

func attachRunCommand(rootCmd *cobra.Command) {
	runCmd := &cobra.Command{
		Use: "run",
		Run: func(cmd *cobra.Command, args []string) {
			logger := cmlog.New(
				// 请填写自己的服务名称，便于日志查询
				cmlog.WithAppName("app.emqx-tls-proxy"),
			)

			if verbose, err := cmd.Flags().GetBool(constant.FlagVerbose); err != nil {
				logger.Panic(err)
			} else if verbose {
				logger.SetLevel(cmlog.DebugLevel)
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
			config.InitConfig(ctx)

			tlsProxy := proxy.NewTLSProxy(ctx,
				proxy.WithListenPort(cmconfig.Global().GetInt(constant.CfgHTTPPort)),
				proxy.WithEMQXConfig(config.GetEMQXConfig()),
				proxy.WithTLSConfig(config.GetTLSConfig()),
				proxy.WithOCSPClient(ctx, config.GetOCSPConfig()),
			)

			if err := tlsProxy.Serve(); err != nil {
				logger.Panic(err)
			}
		},
	}

	runCmd.Flags().String(constant.FlagConfig, "conf/config.yaml", "set the path of configuration file")
	runCmd.Flags().BoolP(constant.FlagVerbose, "v", false, "print verbose info")
	rootCmd.AddCommand(runCmd)
}
