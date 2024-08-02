package cmd

import (
	"context"
	"net/http"

	"github.com/gogf/gf/v2/frame/g"
	"github.com/gogf/gf/v2/net/ghttp"
	"github.com/gogf/gf/v2/net/goai"
	"github.com/gogf/gf/v2/os/gcmd"
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/consts"
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/controller/launchmodel"
)

func MiddlewareAuth(r *ghttp.Request) {
	token := r.Get("token")
	if token.String() == "123456" {
		r.Middleware.Next()
	} else {
		r.Response.WriteStatus(http.StatusForbidden)
	}
}

func MiddlewareCORS(r *ghttp.Request) {
	r.Response.CORSDefault()
	r.Middleware.Next()
}

func MiddlewareLog(r *ghttp.Request) {
	r.Middleware.Next()
	g.Log().Printf(context.TODO(), "status: %d, url path: %s", r.Response.Status, r.URL.Path)
}

func enhanceOpenAPIDoc(s *ghttp.Server) {
	openapi := s.GetOpenApi()
	openapi.Config.CommonResponse = ghttp.DefaultHandlerResponse{}
	openapi.Config.CommonResponseDataField = `Data`

	// API description.
	openapi.Info = goai.Info{
		Title:       consts.OpenAPITitle,
		Description: consts.OpenAPIDescription,
		Contact: &goai.Contact{
			Name: "GoFrame",
			URL:  "https://goframe.org",
		},
	}
}

var (
	Main = gcmd.Command{
		Name:  "vehicle model manager",
		Usage: "manage all the vehicle models and responsible for launching the specified model on receiving the event notification from the simulation evaluation service",
		Brief: "start vehicle model server",
		Func: func(ctx context.Context, parser *gcmd.Parser) (err error) {
			s := g.Server()
			s.Use(MiddlewareLog, ghttp.MiddlewareHandlerResponse)

			s.Group("/v1", func(group *ghttp.RouterGroup) {
				group.ALLMap(g.Map{
					"/launch-model": launchmodel.NewV1(),
				})
			})

			s.Group("/vehicle-model-service/v1", func(group *ghttp.RouterGroup) {
				group.ALLMap(g.Map{
					"/launch-model": launchmodel.NewV1(),
				})
			})

			// Custom enhance API document.
			enhanceOpenAPIDoc(s)
			s.Run()
			return nil
		},
	}
)
