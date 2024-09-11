package server

import (
	"bytes"
	"context"
	"io"
	"net/http"
	"reflect"
	"sync"

	"github.com/grpc-ecosystem/grpc-gateway/v2/runtime"
	"github.com/olahol/melody"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"google.golang.org/grpc"
	"google.golang.org/grpc/grpclog"
)

const (
	// melody session 上下文信息
	sessionCtxInBoundMarshaler  = "inbound_marshaler"
	sessionCtxOutBoundMarshaler = "outbound_marshaler"
	sessionCtxStreamConn        = "stream_conn"
	sessionCtxOnce              = "stream_once"
)

type NewClientFunc func(conn *grpc.ClientConn) interface{}
type CallerFunc func(ctx context.Context, client interface{}) (grpc.ClientStream, error)

type WebSocketInfo struct {
	Method        string
	PathPattern   string
	RPCMethodName string
	ReqType       interface{}
	RespType      interface{}
	Logger        cmlog.Logger
}

func WebSocketRegister(
	clientFunc NewClientFunc, callerFunc CallerFunc,
	info WebSocketInfo,
) HTTPRegisterFunc {
	return func(ctx context.Context, mux *runtime.ServeMux, endpoint string, opts []grpc.DialOption) error {
		conn, err := grpc.Dial(endpoint, opts...)
		if err != nil {
			return err
		}

		defer func() {
			if err != nil {
				if cerr := conn.Close(); cerr != nil {
					grpclog.Infof("Failed to close conn to %s: %v", endpoint, cerr)
				}

				return
			}

			go func() {
				<-ctx.Done()

				if cerr := conn.Close(); cerr != nil {
					grpclog.Infof("Failed to close conn to %s: %v", endpoint, cerr)
				}
			}()
		}()

		client := clientFunc(conn)

		return createWebsocketRegister(ctx, mux, callerFunc, client, info)
	}
}

//nolint:funlen
func createWebsocketRegister(
	_ context.Context,
	mux *runtime.ServeMux,
	callerFunc CallerFunc, client interface{},
	info WebSocketInfo,
) error {
	m := melody.New()
	m.Upgrader.Subprotocols = []string{cmconstant.AuthorizationHeader, cmconstant.TenantIDHeader}

	m.HandleMessage(func(s *melody.Session, b []byte) {
		v, ok := s.Get(sessionCtxStreamConn)
		if !ok {
			info.Logger.Errorf("stream conn for %s not found", s.RemoteAddr())
			return
		}

		stream := v.(grpc.ClientStream)

		// ws --> grpc
		// copy websocket message to grpc stream conn
		req := reflect.New(reflect.TypeOf(info.ReqType)).Interface()

		im, ok := s.Get(sessionCtxInBoundMarshaler)
		if !ok {
			info.Logger.Error("failed to get inbound marshaler")
			return
		}

		if err := im.(runtime.Marshaler).NewDecoder(bytes.NewReader(b)).Decode(req); err != nil && err != io.EOF {
			info.Logger.Errorf("marshaler websocket message %s,  error: %v", string(b), err)
			return
		}

		if err := stream.SendMsg(req); err != nil {
			info.Logger.Errorf("send grpc request error: %v", err)
			return
		}

		// grpc -> ws
		// copy grpc stream response to websocket conn
		vo, ok := s.Get(sessionCtxOnce)
		if ok {
			vo.(*sync.Once).Do(func() {
				resp := reflect.New(reflect.TypeOf(info.RespType)).Interface()
				om, ok := s.Get(sessionCtxOutBoundMarshaler)
				if !ok {
					info.Logger.Error("failed to get outbound marshaler")
					return
				}

				go func() {
					for {
						if err := stream.RecvMsg(resp); err != nil {
							info.Logger.Errorf("recv grpc response error: %v", err)
							return
						}

						buf, err := om.(runtime.Marshaler).Marshal(resp)
						if err != nil {
							info.Logger.Errorf("marshaler grpc response error: %v", err)
							return
						}

						if err := m.BroadcastMultiple(buf, []*melody.Session{s}); err != nil {
							info.Logger.Errorf("broadcast message to session failed, err: %v", err)
							return
						}
					}
				}()
			})
		}
	})

	if err := mux.HandlePath(info.Method, info.PathPattern,
		func(w http.ResponseWriter, req *http.Request, _ map[string]string) {
			inboundMarshaler, outboundMarshaler := runtime.MarshalerForRequest(mux, req)

			ctx, cancel := context.WithCancel(context.Background())
			defer cancel()

			rctx, err := runtime.AnnotateContext(ctx, mux, req, info.RPCMethodName, runtime.WithHTTPPathPattern(info.PathPattern))
			if err != nil {
				info.Logger.Errorf("create websocket failed [AnnotateContext]: %v", err)
				runtime.HTTPError(ctx, mux, outboundMarshaler, w, req, err)

				return
			}

			rctx = cmlog.Inject(rctx, info.Logger)

			stream, err := callerFunc(rctx, client)
			if err != nil {
				info.Logger.Errorf("create websocket failed [callerFunc]: %v", err)
				runtime.HTTPError(ctx, mux, outboundMarshaler, w, req, err)

				return
			}

			if err := m.HandleRequestWithKeys(w, req, map[string]interface{}{
				sessionCtxOnce:              &sync.Once{},
				sessionCtxStreamConn:        stream,
				sessionCtxInBoundMarshaler:  inboundMarshaler,
				sessionCtxOutBoundMarshaler: outboundMarshaler,
			}); err != nil {
				info.Logger.Errorf("handler request failed: %v", err)

				return
			}
		}); err != nil {
		panic(err)
	}

	return nil
}
