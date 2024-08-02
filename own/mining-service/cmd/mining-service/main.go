package main

import (
	"github.com/spf13/cobra"
)

func main() {
	rootCmd := &cobra.Command{
		Use:   "mining-service",
		Short: "mining the map and data of the mec",
	}
	attachVersionCommand(rootCmd)
	attachInitCommand(rootCmd)
	attachRunCommand(rootCmd)

	if err := rootCmd.Execute(); err != nil {
		panic(err)
	}
}
