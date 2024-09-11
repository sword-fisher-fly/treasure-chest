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
	cpo := *o
	return newLogger(&cpo)
}

func newLogger(o *options) *BasicLogger {
	podName, inPod := getPodName()

	amLevel := zap.NewAtomicLevel()
	amLevel.SetLevel(o.logLevel)

	var core zapcore.Core

	if o.isWriteToFile {
		fileName := createFileName(podName, o.appName, o.filePath, inPod)
		core = zapcore.NewTee(
			createFileCore(o, fileName, amLevel),
			createConsoleCore(amLevel),
		)
	} else {
		core = createConsoleCore(amLevel)
	}

	l := zap.New(core, zap.AddCaller(), zap.AddCallerSkip(2)).
		With(
			zap.String("pod", podName),
			zap.String("app", o.appName),
		)

	return &BasicLogger{internal: l, selfLevel: o.selfLevel, amLevel: amLevel}
}

func getPodName() (podName string, inPod bool) {
	podName = ""
	inPod = false

	if envPodName, ok := os.LookupEnv("POD_NAME"); ok {
		// 理论上只有k8s上的pod才会走到这里
		podName = envPodName
		inPod = true
	}

	return
}

func createFileName(hostName, appName, optFilePath string, inPod bool) string {
	filePath := ""

	if inPod {
		filePath = "/var/log"
	}

	if optFilePath != "" {
		filePath = optFilePath
	}

	fileName := fmt.Sprintf("%s.log", appName)
	if hostName != "" {
		fileName = fmt.Sprintf("%s-%s.log", appName, hostName)
	}

	return path.Join(filePath, fileName)
}

func createFileCore(o *options, fileName string, logLevel zapcore.LevelEnabler) zapcore.Core {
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

func createConsoleCore(logLevel zapcore.LevelEnabler) zapcore.Core {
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
		copyLogger := *l
		copyLogger.internal = l.internal.With(fields...)
		copyLogger.amLevel = l.amLevel

		return &copyLogger
	case *CombineLogger:
		copyLogger := *l
		copyLogger.internals = make(map[string]Logger)

		for k, l := range l.internals {
			if f(k) {
				copyLogger.internals[k] = l.WithFields(fields...)
			} else {
				copyLogger.internals[k] = l
			}
		}

		return &copyLogger
	}

	panic("No such logger")
}
