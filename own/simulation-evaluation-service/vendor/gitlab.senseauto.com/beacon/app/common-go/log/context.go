package log

import (
	"context"
)

type ctxMarker struct{}

type ctxLogger struct {
	logger Logger
	fields []Field
}

var (
	ctxMarkerKey = &ctxMarker{}
	nullLogger   = NewNop()
)

// AddFields adds zap fields to the logger.
func AddFields(ctx context.Context, fields ...Field) {
	l, ok := ctx.Value(ctxMarkerKey).(*ctxLogger)
	if !ok || l == nil {
		return
	}

	l.fields = append(l.fields, fields...)
}

// Extract takes the call-scoped Logger from the context.
func Extract(ctx context.Context) Logger {
	l, ok := ctx.Value(ctxMarkerKey).(*ctxLogger)
	if !ok || l == nil {
		return nullLogger
	}

	return l.logger
}

// Inject adds the zap.Logger to the context for extraction later.
// Returning the new context that has been created.
func Inject(ctx context.Context, logger Logger) context.Context {
	l := &ctxLogger{
		logger: logger,
	}

	return context.WithValue(ctx, ctxMarkerKey, l)
}
