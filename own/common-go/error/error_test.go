package error

import (
	"context"
	"fmt"
	"net/http"
	"testing"

	. "github.com/smartystreets/goconvey/convey"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	cmi18n "gitlab.senseauto.com/beacon/app/common-go/lib/i18n"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/metadata"
	"google.golang.org/grpc/status"
)

var toTestErr = NewError(400, 400010030, "abc", "")

func TestNewError(t *testing.T) {
	Convey("create a new error from a predefined error", t, func() {
		xerr := NewError(toTestErr.Status(), toTestErr.Code(), toTestErr.Message(), "")
		So(xerr, ShouldResemble, toTestErr)
	})
}

func TestError_WithMessage(t *testing.T) {
	Convey("create a new error from a predefined error with new message", t, func() {
		xerr := toTestErr.WithMessage("def")
		So(xerr.Status(), ShouldEqual, toTestErr.Status())
		So(xerr.Code(), ShouldEqual, toTestErr.Code())
		So(xerr.Message(), ShouldEqual, "abc: def")
	})
}

func TestError_WithMessageT(t *testing.T) {
	cmi18n.InitI18nByFiles([]string{
		"test/test.en.toml",
		"test/test.zh.toml",
	})

	Convey("test i18n message", t, func() {
		Convey("use default context", func() {
			ctx := context.Background()
			Convey("empty message id", func() {
				err := BadRequest.WithMessageT(ctx, "")
				So(err.Error(), ShouldEqual, BadRequest.Error())
			})

			Convey("invalid message id", func() {
				msgID := "aaa"
				err := BadRequest.WithMessageT(ctx, msgID)
				So(err.Error(), ShouldEqual, fmt.Sprintf("Bad Request: %v", msgID))
			})

			Convey("valid message id", func() {
				msgID := "error_1"
				enMsg := "error1"
				err := BadRequest.WithMessageT(ctx, msgID)
				So(err.Error(), ShouldEqual, fmt.Sprintf("Bad Request: %v", enMsg))
			})
		})

		Convey("use zh context", func() {
			ctx := metadata.NewIncomingContext(
				context.Background(),
				metadata.New(map[string]string{
					cmconstant.AcceptLanguage: "zh-CN,zh;q=0.9,en-US;q=0.8,en;q=0.7",
				}))
			Convey("valid message id", func() {
				msgID := "error_1"
				enMsg := "错误1"
				err := BadRequest.WithMessageT(ctx, msgID)
				So(err.Error(), ShouldEqual, fmt.Sprintf("错误请求: %v", enMsg))
			})
		})
	})
}

func TestConvertStatusError(t *testing.T) {
	Convey("mapping status between http and grpc", t, func() {
		Convey("from http to grpc", func() {
			statusErr := ToStatusError(toTestErr)
			status, _ := status.FromError(statusErr)
			So(status.Code(), ShouldEqual, codes.InvalidArgument)
		})

		Convey("from grpc to http", func() {
			statusErr := ToStatusError(toTestErr)
			xerr := FromStatusError(statusErr)
			So(xerr.Status(), ShouldEqual, toTestErr.Status())
		})
	})
}

func TestParseErrorCode(t *testing.T) {
	Convey("normal parse error code", t, func() {
		status, server, detail, err := parseErrorCode(toTestErr.Code())
		So(status, ShouldEqual, toTestErr.Status())
		So(server, ShouldEqual, uint32(1))
		So(detail, ShouldEqual, uint32(30))
		So(err, ShouldBeNil)
	})

	Convey("check error code", t, func() {
		Convey("error code can't be less than 100_00_0000", func() {
			_, _, _, err := parseErrorCode(400_01_003)
			So(err, ShouldBeError)
		})

		Convey("error code can't be more than 1000_00_0000", func() {
			_, _, _, err := parseErrorCode(400_01_00300)
			So(err, ShouldBeError)
		})
	})
}

func TestErrorRegister(t *testing.T) {
	xerrReg := Register{serverCode: 99}
	msg := "my error message"

	Convey("normal define error", t, func() {
		xerr := xerrReg.DefineError(400_99_0000, msg, "")
		So(xerr, ShouldEqual, xerrReg.GetError(400_99_0000))
		So(xerr, ShouldEqual, xerrReg.GetDefaultError(400))
		So(xerr.Message(), ShouldEqual, msg)

		So(xerrReg.GetError(400_99_0001), ShouldBeNil)
	})

	Convey("panic define error", t, func() {
		dfError := func(code uint32) func() {
			return func() {
				_ = xerrReg.DefineError(code, msg, "")
			}
		}

		Convey("wrong server code", func() {
			So(dfError(400_98_0000), ShouldPanic)
		})

		Convey("can't less than 100_00_0000", func() {
			So(dfError(400_99_000), ShouldPanic)
		})

		Convey("can't more than 1000_00_0000", func() {
			So(dfError(400_99_00000), ShouldPanic)
		})
	})
}

func TestRPCCodeMapper(t *testing.T) {
	mapper := GetRPCCodeMapper()

	Convey("check http to grpc code", t, func() {
		So(mapper.GetGRPCCode(http.StatusNotFound), ShouldEqual, codes.NotFound)
	})

	Convey("check grpc to http code", t, func() {
		So(mapper.GetHTTPStatus(codes.NotFound), ShouldEqual, http.StatusNotFound)
	})
}
