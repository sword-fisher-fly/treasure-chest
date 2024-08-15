package server

import (
	"context"
	"fmt"
	"net/http"
	"net/textproto"
	"strings"

	"github.com/grpc-ecosystem/grpc-gateway/v2/runtime"
	"github.com/samber/lo"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"google.golang.org/grpc/status"
	"google.golang.org/protobuf/proto"
)

// WrapMux 用于http调用的前置处理，打印http请求的日志
func WrapMux(logger cmlog.Logger, handler http.Handler, allowCORSopt AllowCORSOption) http.Handler {
	return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		ctx := r.Context()

		traceID := r.Header.Get(cmconstant.TraceIDHeader)
		if traceID == "" {
			traceID, ctx = getTraceIDWithIncomingCtx(ctx)
			r.Header.Set(cmconstant.TraceIDHeader, traceID)
		}

		h := extractHeader(r.Header)
		logger.InfoWithFields(
			fmt.Sprintf("%v \t %v \t %v", r.Method, r.URL.Path, r.URL.RawQuery),
			cmlog.String("http.method", r.Method),
			cmlog.String("http.url", r.URL.Path),
			cmlog.Any("http.header", h),
			cmlog.String("http.peer", r.RemoteAddr),
			cmlog.String(cmconstant.TraceIDField, traceID),
		)

		if r.Method == "OPTIONS" {
			writeAccessControlAllowHeader(w, allowCORSopt, r.Method)

			return
		}

		ctx = cmlog.Inject(ctx, logger)
		handler.ServeHTTP(w, r.WithContext(ctx))
	})
}

// CustomIncomingHeaderMatcher 需要结合*WrapMux*一起用，定义grpc-gateway从http回到grpc后header中要带的数据
func CustomIncomingHeaderMatcher(key string) (string, bool) {
	if k, ok := runtime.DefaultHeaderMatcher(key); ok {
		return k, ok
	}

	key = textproto.CanonicalMIMEHeaderKey(key)
	if strings.HasPrefix(key, cmconstant.ForwardedHeaderPrefix) || lo.Contains([]string{
		cmconstant.TraceIDHeader,
		cmconstant.AuthorizationHeader,
		cmconstant.TenantIDHeader,
		cmconstant.SwitchTokenHeader,
		cmconstant.UserInfoHeader,
		cmconstant.MethodHeader,
		cmconstant.ClientIDHeader,
	}, key) {
		return key, true
	}

	return runtime.MetadataPrefix + key, true
}

// CustomOutgoingHeaderMatcher 定义grpc-gateway从grpc回到http后header中要带的数据
func CustomOutgoingHeaderMatcher(key string) (string, bool) {
	key = textproto.CanonicalMIMEHeaderKey(key)
	switch key {
	// 为了不重复在header中带上trace_id
	case cmconstant.TraceIDHeader:
		return "", false
	case cmconstant.AuthorizationHeader, cmconstant.UserInfoHeader, cmconstant.MethodHeader:
		return key, true
	default:
		return fmt.Sprintf("%s%s", runtime.MetadataHeaderPrefix, key), true
	}
}

// ForwardHandler 用于对http正常返回流的额外处理
func ForwardHandler(ctx context.Context, w http.ResponseWriter, _ proto.Message) error {
	writeTraceIDHeader(ctx, w)
	return nil
}

func AllowCORSHandler(opt AllowCORSOption) func(ctx context.Context, w http.ResponseWriter, resp proto.Message) error {
	return func(ctx context.Context, w http.ResponseWriter, resp proto.Message) error {
		writeAccessControlAllowHeader(w, opt, "")

		return nil
	}
}

// ErrorHandler 用于对http出错后的额外处理
func ErrorHandler(opt AllowCORSOption) func(ctx context.Context, mux *runtime.ServeMux, marshaler runtime.Marshaler, w http.ResponseWriter, req *http.Request, err error) {
	return func(ctx context.Context, mux *runtime.ServeMux, marshaler runtime.Marshaler, w http.ResponseWriter, req *http.Request, err error) {
		// 如果是websocket就跳过该函数
		if req.Header.Get("Upgrade") != "" {
			return
		}

		writeAccessControlAllowHeader(w, opt, "")
		writeTraceIDHeader(ctx, w)

		e := cmerror.FromStatusError(err)
		if e == nil {
			se, _ := status.FromError(err)
			e = cmerror.BadRequest.WithMessage(se.Message())
		}

		contentType := marshaler.ContentType(status.Convert(err).Proto())
		w.Header().Set("Content-Type", contentType)
		w.WriteHeader(e.Status())

		if _, err := w.Write([]byte(errorToString(cmlog.NewNop(), e, false))); err != nil {
			logger := cmlog.Extract(ctx)
			logger.ErrorWithFields("write http body error", cmlog.Error(err))
		}
	}
}

func writeAccessControlAllowHeader(w http.ResponseWriter, opt AllowCORSOption, method string) {
	if !opt.Enable {
		return
	}

	w.Header().Set("Access-Control-Allow-Origin", opt.Origin)
	w.Header().Set("Access-Control-Allow-Methods", "GET, POST, PUT, OPTIONS")
	w.Header().Set("Access-Control-Allow-Headers", "*")

	if method == "OPTIONS" {
		w.WriteHeader(http.StatusOK)
	}
}

func writeTraceIDHeader(ctx context.Context, w http.ResponseWriter) {
	if md, ok := runtime.ServerMetadataFromContext(ctx); ok {
		if ids := md.HeaderMD.Get(cmconstant.TraceIDHeader); len(ids) >= 1 {
			traceID := ids[0]
			w.Header().Set(cmconstant.TraceIDHeader, traceID)
		}
	}
}

func extractHeader(header http.Header) http.Header {
	h := http.Header{}

	for _, name := range []string{cmconstant.TraceIDHeader, cmconstant.UserInfoHeader, cmconstant.MethodHeader} {
		v := header.Get(name)
		if v != "" {
			h.Add(name, v)
		}
	}

	return h
}
