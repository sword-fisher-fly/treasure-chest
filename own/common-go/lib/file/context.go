package file

import "context"

type ctxMarker struct{}

var ctxMarkerKey = &ctxMarker{}

func SetInsecureSkipVerify(ctx context.Context, value bool) context.Context {
	return context.WithValue(ctx, ctxMarkerKey, value)
}

func getInsecureSkipVerify(ctx context.Context) bool {
	v, ok := ctx.Value(ctxMarkerKey).(bool)
	if !ok {
		return false
	}

	return v
}
