package log

import (
	"os"
	"path/filepath"

	"go.uber.org/zap/zapcore"
)

type Level int8

const (
	// TraceLevel logs are typically voluminous, and are usually disabled in
	// production.
	TraceLevel Level = iota - 2
	// DebugLevel logs are typically voluminous, and are usually disabled in
	// production.
	DebugLevel
	// InfoLevel is the default logging priority.
	InfoLevel
	// WarnLevel logs are more important than Info, but don't need individual
	// human review.
	WarnLevel
	// ErrorLevel logs are high-priority. If an application is running smoothly,
	// it shouldn't generate any error-level logs.
	ErrorLevel
	// PanicLevel logs a message, then panics.
	PanicLevel
	// FatalLevel logs a message, then calls os.Exit(1).
	FatalLevel
)

var (
	defaultOptions = &options{
		isWriteToFile: false,
		filePath:      "",
		appName:       filepath.Base(os.Args[0]),
		selfLevel:     InfoLevel,
		logLevel:      zapcore.InfoLevel,
		needRotate:    false,
		rotateOpt:     RotateOption{MaxAge: 30, MaxSize: 100},
	}
)

type RotateOption struct {
	MaxAge  int // days
	MaxSize int // megabytes
}

type options struct {
	isWriteToFile bool
	filePath      string
	appName       string
	selfLevel     Level
	logLevel      zapcore.Level
	needRotate    bool
	rotateOpt     RotateOption
}

func evaluateOpt(opts []Option) *options {
	optCopy := &options{}
	*optCopy = *defaultOptions

	for _, o := range opts {
		o(optCopy)
	}

	return optCopy
}

// Option 用于自定义日志的属性
type Option func(*options)

// IsWriteToFile 指定是否要输出到文件
func IsWriteToFile(b bool) Option {
	return func(o *options) {
		o.isWriteToFile = b
	}
}

// WithFilePath 指定文件输出路径，如果指定了路径，就会覆盖默认的路径
func WithFilePath(s string) Option {
	return func(o *options) {
		o.filePath = s
	}
}

// WithAppName 指定当前程序的名字，便于日志区分
func WithAppName(n string) Option {
	return func(o *options) {
		o.appName = n
	}
}

// WithLogLevel 指定日志等级
func WithLogLevel(l Level) Option {
	return func(o *options) {
		o.selfLevel = l
		o.logLevel = mappingLevel(l)
	}
}

// NeedRotate 指定日志文件是否要rotate
func NeedRotate(b bool) Option {
	return func(o *options) {
		o.needRotate = b
	}
}

// SetRotateOption 如果日志文件需要rotate，则可以自定义rotate属性
func SetRotateOption(opt RotateOption) Option {
	return func(o *options) {
		o.rotateOpt = opt
	}
}

func mappingLevel(l Level) zapcore.Level {
	switch l {
	case TraceLevel:
		return zapcore.DebugLevel
	case DebugLevel:
		return zapcore.DebugLevel
	case InfoLevel:
		return zapcore.InfoLevel
	case WarnLevel:
		return zapcore.WarnLevel
	case ErrorLevel:
		return zapcore.ErrorLevel
	case PanicLevel:
		return zapcore.PanicLevel
	case FatalLevel:
		return zapcore.FatalLevel
	default:
		return zapcore.InfoLevel
	}
}
