package server

import (
	"context"
	"encoding/json"
	"fmt"
	"time"

	grpc_middleware "github.com/grpc-ecosystem/go-grpc-middleware"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"google.golang.org/grpc"
	"google.golang.org/grpc/metadata"
	"google.golang.org/grpc/peer"
	"google.golang.org/grpc/status"
	"google.golang.org/protobuf/encoding/protojson"
	"google.golang.org/protobuf/proto"
)

const (
	fieldAddress    = "peer.address"
	fieldCode       = "grpc.code"
	fieldDuration   = "grpc.duration"
	fieldStartTime  = "grpc.start_time"
	fieldFullMethod = "grpc.full_method"
	fieldResponse   = "grpc.response"
	fieldRequest    = "grpc.request"
	fieldMetadata   = "grpc.metadata"
)

// UnaryServerErrorHandler 用于grpc调用过程中出现的错误
func UnaryServerErrorHandler() grpc.UnaryServerInterceptor {
	return func(ctx context.Context, req interface{}, info *grpc.UnaryServerInfo, handler grpc.UnaryHandler) (interface{}, error) {
		resp, err := handler(ctx, req)
		if err == nil {
			return resp, nil
		}

		return resp, convertError(err)
	}
}

// StreamServerErrorHandler 用于grpc调用过程中出现的错误
func StreamServerErrorHandler() grpc.StreamServerInterceptor {
	return func(srv interface{}, ss grpc.ServerStream, info *grpc.StreamServerInfo, handler grpc.StreamHandler) error {
		if err := handler(srv, ss); err != nil {
			return convertError(err)
		}

		return nil
	}
}

func convertError(err error) error {
	var xerror *cmerror.Error

	switch v := err.(type) {
	case *cmerror.Error:
		xerror = v
	case interface{ GRPCStatus() *status.Status }:
		xerror = cmerror.FromStatusError(err)
		if xerror == nil {
			code := status.Code(err)
			httpStatus := cmerror.GetRPCCodeMapper().GetHTTPStatus(code)
			xerror = cmerror.Default.GetDefaultError(httpStatus).WithMessage(err.Error())
		}
	default:
		xerror = cmerror.InternalServerError.WithMessage(err.Error())
	}

	return cmerror.ToStatusError(xerror)
}

// UnaryServerRecoveryHandler 用于grpc调用过程中出现panic的处理
func UnaryServerRecoveryHandler(logger cmlog.Logger) grpc.UnaryServerInterceptor {
	return func(ctx context.Context, req interface{}, info *grpc.UnaryServerInfo, handler grpc.UnaryHandler) (_ interface{}, err error) {
		traceID, ctx := getTraceIDWithIncomingCtx(ctx)

		defer func() {
			if r := recover(); r != nil {
				stack := stack(3)
				logger.ErrorWithFields(
					fmt.Sprintf("[Recovery] panic recovered:\n%s\n%s\n%s%s", info.FullMethod, r, stack, reset),
					cmlog.String(cmconstant.TraceIDField, traceID),
					cmlog.String(fieldFullMethod, info.FullMethod),
				)

				err = cmerror.ToStatusError(cmerror.InternalServerError)
			}
		}()

		return handler(ctx, req)
	}
}

// StreamServerRecoveryHandler 用于grpc调用过程中出现panic的处理
func StreamServerRecoveryHandler(logger cmlog.Logger) grpc.StreamServerInterceptor {
	return func(srv interface{}, ss grpc.ServerStream, info *grpc.StreamServerInfo, handler grpc.StreamHandler) (err error) {
		traceID, ctx := getTraceIDWithIncomingCtx(ss.Context())
		wrapped := grpc_middleware.WrapServerStream(ss)
		wrapped.WrappedContext = ctx

		defer func() {
			if r := recover(); r != nil {
				stack := stack(3)
				logger.ErrorWithFields(
					fmt.Sprintf("[Recovery] panic recovered:\n%s\n%s\n%s%s", info.FullMethod, r, stack, reset),
					cmlog.String(cmconstant.TraceIDField, traceID),
					cmlog.String(fieldFullMethod, info.FullMethod),
				)

				err = cmerror.ToStatusError(cmerror.InternalServerError)
			}
		}()

		return handler(srv, wrapped)
	}
}

// UnaryServerCallHandler 用于grpc调用过程中的额外处理，记录了对于当前rpc接口调用情况的日志
func UnaryServerCallHandler(logger cmlog.Logger) grpc.UnaryServerInterceptor {
	return func(ctx context.Context, req interface{}, info *grpc.UnaryServerInfo, handler grpc.UnaryHandler) (interface{}, error) {
		return unifyServerCallHandler(ctx, logger, info.FullMethod,
			func(ctx context.Context) (interface{}, error) {
				return handler(ctx, req)
			},
			grpc.SetHeader,
		)
	}
}

// StreamServerCallHandler 用于grpc调用过程中的额外处理，记录了对于当前rpc接口调用情况的日志
func StreamServerCallHandler(logger cmlog.Logger) grpc.StreamServerInterceptor {
	return func(srv interface{}, ss grpc.ServerStream, info *grpc.StreamServerInfo, handler grpc.StreamHandler) error {
		_, err := unifyServerCallHandler(ss.Context(), logger, info.FullMethod,
			func(ctx context.Context) (interface{}, error) {
				wrapped := grpc_middleware.WrapServerStream(ss)
				wrapped.WrappedContext = ctx

				err := handler(srv, wrapped)
				return nil, err
			},
			func(ctx context.Context, traceID metadata.MD) error {
				return ss.SetHeader(traceID)
			},
		)

		return err
	}
}

func unifyServerCallHandler(ctx context.Context,
	logger cmlog.Logger, fullMethod string,
	handler func(ctx context.Context) (interface{}, error),
	setTraceID func(ctx context.Context, traceID metadata.MD) error,
) (interface{}, error) {
	startTime := time.Now()
	traceID, ctx := getTraceIDWithIncomingCtx(ctx)

	all := logger.Combine().WithFields(cmlog.String(cmconstant.TraceIDField, traceID))
	f := []cmlog.Field{
		cmlog.String(fieldStartTime, startTime.Format(time.RFC3339)),
		cmlog.String(fieldFullMethod, fullMethod),
	}

	if p, ok := peer.FromContext(ctx); ok {
		f = append(f, cmlog.String(fieldAddress, p.Addr.String()))
	}

	ctx = cmlog.Inject(ctx, all.Combine().WithFieldsByKey(cmlog.DefaultKey, f...))

	if err := setTraceID(ctx, metadata.Pairs(cmconstant.TraceIDHeader, traceID)); err != nil {
		logger.ErrorWithFields(
			"add trace_id into header metadata error",
			cmlog.Error(err),
		)
	}

	logger = cmlog.Extract(ctx)
	logFunc := logger.InfoWithFields

	logFunc("start grpc call")

	resp, err := handler(ctx)
	if err != nil {
		logFunc = logger.ErrorWithFields
	}

	code := status.Code(err)
	logFunc(
		fmt.Sprintf("finished grpc call with code %v", code),
		cmlog.Error(err),
		cmlog.String(fieldCode, code.String()),
		cmlog.Duration(fieldDuration, time.Since(startTime)),
	)

	return resp, err
}

// PayloadLoggingDecider 用于定义是都需要打印相关接口的请求体或者响应体
type PayloadLoggingDecider func(ctx context.Context, info interface{}) bool

func defaultDecider(_ context.Context, _ interface{}) bool {
	return true
}

// UnaryServerLogPayload 当在*UnaryServerCallHandler*后面调用时，logger可以为空，复用context中的logger，用于记录请求体和响应体数据
func UnaryServerLogPayload(reqDecider, respDecider PayloadLoggingDecider) grpc.UnaryServerInterceptor {
	if reqDecider == nil {
		reqDecider = defaultDecider
	}

	if respDecider == nil {
		respDecider = defaultDecider
	}

	return func(ctx context.Context, req interface{}, info *grpc.UnaryServerInfo, handler grpc.UnaryHandler) (interface{}, error) {
		if reqDecider(ctx, info) {
			logProtoMessageAsJSON(ctx, req, fieldRequest)
		}

		logMetadata(ctx)

		resp, err := handler(ctx, req)
		if respDecider(ctx, info) {
			if err != nil {
				logErrorAsJSON(ctx, err, fieldResponse)
			} else {
				logProtoMessageAsJSON(ctx, resp, fieldResponse)
			}
		}

		return resp, err
	}
}

func logProtoMessageAsJSON(ctx context.Context, pbMsg interface{}, prefix string) {
	logger := cmlog.Extract(ctx)

	// 如果是响应体打印，且不是debug级别，直接不走后续流程
	if prefix == fieldResponse && logger.GetLevel() > cmlog.DebugLevel {
		return
	}

	if p, ok := pbMsg.(proto.Message); ok {
		mo := protojson.MarshalOptions{UseProtoNames: true}

		bytes, err := mo.Marshal(p)
		if err != nil {
			logger.Error(fmt.Sprintf("protojson serializer failed: %v", err))
		} else {
			if prefix == fieldResponse {
				logDetail(logger.DebugWithFields, prefix, string(bytes))
			} else {
				logDetail(logger.InfoWithFields, prefix, string(bytes))
			}
		}
	} else {
		logger.Errorf("the detail of %s is not type of proto.Message", prefix)
	}
}

func logErrorAsJSON(ctx context.Context, err error, prefix string) {
	if err == nil {
		return
	}

	logger := cmlog.Extract(ctx)

	e := cmerror.FromStatusError(err)
	if e != nil {
		logDetail(logger.ErrorWithFields, prefix, errorToString(logger, e, false))
	} else {
		logger.Error(err)
	}
}

func errorToString(logger cmlog.Logger, err *cmerror.Error, pretty bool) string {
	if err == nil {
		return ""
	}

	errObj := ErrorObject{
		Code:    int(err.Code()),
		Message: err.Message(),
	}

	var errBytes []byte

	var jerr error

	if pretty {
		errBytes, jerr = json.MarshalIndent(errObj, "", " ")
	} else {
		errBytes, jerr = json.Marshal(errObj)
	}

	if jerr != nil {
		logger.Error(fmt.Sprintf("json serializer failed: %v", jerr))
	}

	return string(errBytes)
}

func logMetadata(ctx context.Context) {
	if md, ok := metadata.FromIncomingContext(ctx); ok {
		h := make(map[string]string)

		for _, name := range []string{cmconstant.TraceIDHeader, cmconstant.UserInfoHeader, cmconstant.MethodHeader} {
			if vs := md.Get(name); len(vs) >= 1 {
				h[name] = vs[0]
			}
		}

		if len(h) > 0 {
			logger := cmlog.Extract(ctx)
			logDetail(logger.InfoWithFields, fieldMetadata, h)
		}
	}
}

func logDetail(logFunc func(msg string, fields ...cmlog.Field), prefix string, detail interface{}) {
	logFunc(fmt.Sprintf("see %s for detail", prefix), cmlog.Any(prefix, detail))
}
