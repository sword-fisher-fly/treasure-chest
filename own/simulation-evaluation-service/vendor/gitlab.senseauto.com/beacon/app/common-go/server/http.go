package server

import (
	"context"
	"net/http"

	"github.com/grpc-ecosystem/grpc-gateway/v2/runtime"
)

func HandleHTTPMethod(
	httpMethod, pathPattern, rpcMethodName string, mux *runtime.ServeMux,
	f func(ctx context.Context, w http.ResponseWriter, r *http.Request, pathParams map[string]string) error,
) error {
	return mux.HandlePath(httpMethod, pathPattern, func(w http.ResponseWriter, r *http.Request, pathParams map[string]string) {
		ctx, cancel := context.WithCancel(r.Context())
		defer cancel()

		_, outboundMarshaler := runtime.MarshalerForRequest(mux, r)

		rctx, err := runtime.AnnotateIncomingContext(ctx, mux, r, rpcMethodName, runtime.WithHTTPPathPattern(pathPattern))
		if err != nil {
			runtime.HTTPError(r.Context(), mux, outboundMarshaler, w, r, err)
			return
		}

		if err := f(rctx, w, r, pathParams); err != nil {
			runtime.HTTPError(r.Context(), mux, outboundMarshaler, w, r, err)
			return
		}
	})
}
