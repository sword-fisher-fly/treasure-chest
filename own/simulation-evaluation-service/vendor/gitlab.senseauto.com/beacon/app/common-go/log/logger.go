package log

// Logger 日志对象接口
type Logger interface {
	// Combine 语法糖，便于直接访问组合日志对象
	Combine() *CombineLogger

	Sync() error
	WithFields(fields ...Field) Logger

	GetLevel() Level
	SetLevel(l Level)

	Trace(args ...interface{})
	Tracef(format string, args ...interface{})
	TraceWithFields(msg string, fields ...Field)

	Debug(args ...interface{})
	Debugf(format string, args ...interface{})
	DebugWithFields(msg string, fields ...Field)

	Info(args ...interface{})
	Infof(format string, args ...interface{})
	InfoWithFields(msg string, fields ...Field)

	Warn(args ...interface{})
	Warnf(format string, args ...interface{})
	WarnWithFields(msg string, fields ...Field)

	Error(args ...interface{})
	Errorf(format string, args ...interface{})
	ErrorWithFields(msg string, fields ...Field)

	Panic(args ...interface{})
	Panicf(format string, args ...interface{})
	PanicWithFields(msg string, fields ...Field)

	Fatal(args ...interface{})
	Fatalf(format string, args ...interface{})
	FatalWithFields(msg string, fields ...Field)
}
