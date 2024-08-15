package i18n

import (
	"context"
	"testing"

	. "github.com/smartystreets/goconvey/convey"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	"google.golang.org/grpc/metadata"
)

func TestI18n(t *testing.T) {
	InitI18nByFiles([]string{
		"test/test.en.toml",
		"test/test.zh.toml",
	})

	Convey("check i18n message", t, func() {
		Convey("use zh context", func() {
			ctx := metadata.NewIncomingContext(
				context.Background(),
				metadata.New(map[string]string{
					cmconstant.AcceptLanguage: "zh-CN,zh;q=0.9,en-US;q=0.8,en;q=0.7",
				}))

			Convey("valid message id", func() {
				m := T(ctx, "bad_gateway")
				So(m, ShouldEqual, "网关错误")
			})

			Convey("invalid message id", func() {
				m := T(ctx, "aaa")
				So(m, ShouldEqual, "aaa")
			})
		})

		Convey("use default context", func() {
			m := T(context.Background(), "bad_gateway")
			So(m, ShouldEqual, "bad gateway")
		})

		Convey("use en context", func() {
			ctx := metadata.NewIncomingContext(
				context.Background(),
				metadata.New(map[string]string{
					cmconstant.AcceptLanguage: "q=0.9,en-US;q=0.8,en;q=0.7",
				}))
			m := T(ctx, "bad_gateway")
			So(m, ShouldEqual, "bad gateway")
		})
	})
}
