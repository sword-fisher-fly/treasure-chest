package log

import (
	"fmt"
	"os"
	"path"

	"go.uber.org/zap"
	"go.uber.org/zap/zapcore"
	"gopkg.in/natefinch/lumberjack.v2"
)

// New 新增日志实例
func New(opts ...Option) Logger {
	o := evaluateOpt(opts)
	combine := newCombine()

	basic := newBasic(o)
	combine.Set(DefaultKey, basic)

	return combine
}

// NewNop 新增空的日志实例，主要用于测试
func NewNop() Logger {
	combine := newCombine()
	combine.Set(DefaultKey, &BasicLogger{internal: zap.NewNop(), amLevel: zap.NewAtomicLevel()})

	return combine
}

func newCombine() *CombineLogger {
	return &CombineLogger{internals: map[string]Logger{}}
}

func newBasic(o *options) *BasicLogger {
	// 默认日志强制不写文件
	cpo := *o
	cpo.isWriteToFile = false

	return newLogger(&cpo)
}

func newLogger(o *options) *BasicLogger {
	hostName, inPod := getHostName()

	amLevel := zap.NewAtomicLevel()
	amLevel.SetLevel(o.logLevel)

	var core zapcore.Core

	if o.isWriteToFile {
		fileName := createFileName(hostName, o.appName, inPod)
		core = zapcore.NewTee(
			creatFileCore(o, fileName, amLevel),
			creatConsoleCore(amLevel),
		)
	} else {
		core = creatConsoleCore(amLevel)
	}

	l := zap.New(core, zap.AddCaller(), zap.AddCallerSkip(2)).
		With(
			zap.String("host", hostName),
			zap.String("app", o.appName),
		)

	return &BasicLogger{internal: l, amLevel: amLevel}
}

func getHostName() (hostName string, inPod bool) {
	hostName, _ = os.Hostname()
	inPod = false

	if envHostName, ok := os.LookupEnv("HOSTNAME"); ok {
		// 理论上只有k8s上的pod才会走到这里
		hostName = envHostName
		inPod = true
	}

	return
}

func createFileName(hostName, appName string, inPod bool) string {
	pre := ""
	filePath := ""

	if inPod {
		filePath = "/var/log"
	}

	fileName := fmt.Sprintf("%s%s.log", pre, appName)
	if hostName != "" {
		fileName = fmt.Sprintf("%s%s-%s.log", pre, appName, hostName)
	}

	return path.Join(filePath, fileName)
}

func creatFileCore(o *options, fileName string, logLevel zapcore.LevelEnabler) zapcore.Core {
	var writer zapcore.WriteSyncer
	if o.needRotate {
		writer = zapcore.AddSync(&lumberjack.Logger{
			Filename: fileName,
			MaxSize:  o.rotateOpt.MaxSize,
			MaxAge:   o.rotateOpt.MaxAge,
		})
	} else {
		var err error
		writer, _, err = zap.Open(fileName)
		if err != nil {
			panic(err)
		}
	}

	return createCore(writer, logLevel)
}

func creatConsoleCore(logLevel zapcore.LevelEnabler) zapcore.Core {
	return createCore(os.Stdout, logLevel)
}

func createCore(writer zapcore.WriteSyncer, logLevel zapcore.LevelEnabler) zapcore.Core {
	config := zap.NewProductionEncoderConfig()
	config.EncodeTime = zapcore.ISO8601TimeEncoder
	encoder := zapcore.NewJSONEncoder(config)

	return zapcore.NewCore(encoder, writer, logLevel)
}

func cloneWithFields(log Logger, f func(k string) bool, fields ...Field) Logger {
	if len(fields) == 0 {
		return log
	}

	if f == nil {
		f = func(k string) bool { return true }
	}

	switch l := log.(type) {
	case *BasicLogger:
		copy := *l
		copy.internal = l.internal.With(fields...)
		copy.amLevel = l.amLevel

		return &copy
	case *CombineLogger:
		copy := *l
		copy.internals = make(map[string]Logger)

		for k, l := range l.internals {
			if f(k) {
				copy.internals[k] = l.WithFields(fields...)
			} else {
				copy.internals[k] = l
			}
		}

		return &copy
	}

	panic("No such logger")
}
