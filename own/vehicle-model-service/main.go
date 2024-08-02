package main

import (
	"github.com/gogf/gf/v2/os/gctx"

	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/cmd"
	_ "gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/logic"
)

func main() {
	cmd.Main.Run(gctx.GetInitCtx())
}
