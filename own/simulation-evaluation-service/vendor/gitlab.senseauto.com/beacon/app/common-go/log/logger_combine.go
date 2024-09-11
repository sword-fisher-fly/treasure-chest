package log

import (
	"fmt"
	"strings"
)

const (
	DefaultKey = "default"
)

var _ Logger = &CombineLogger{}

// CombineLogger 组合日志结构体
type CombineLogger struct {
	internals map[string]Logger
}

// Set 组合新logger的方法
func (log *CombineLogger) Set(key string, l Logger) *CombineLogger {
	log.internals[strings.ToLower(key)] = l
	return log
}

// Get 统一获取内部各个logger的方法
func (log *CombineLogger) Get(key string) (Logger, bool) {
	if log == nil {
		return nil, false
	}

	l, ok := log.internals[strings.ToLower(key)]

	return l, ok
}

// Default 便利获取默认logger的方法
// 如果不存在会报panic
func (log *CombineLogger) Default() Logger {
	l, ok := log.Get(DefaultKey)
	if !ok {
		panic("No default logger")
	}

	return l
}

// Combine 便利获取组合logger的方法
func (log *CombineLogger) Combine() *CombineLogger {
	return log
}

// Sync 会调用所有子logger的Sync方法
func (log *CombineLogger) Sync() error {
	for _, l := range log.internals {
		if err := l.Sync(); err != nil {
			return err
		}
	}

	return nil
}

// WithFields 会调用所有子logger的WithFields方法
func (log *CombineLogger) WithFields(fields ...Field) Logger {
	return cloneWithFields(log, nil, fields...)
}

// WithFieldsByKey 会调用key所对应的子logger的WithFields方法
func (log *CombineLogger) WithFieldsByKey(key string, fields ...Field) Logger {
	return cloneWithFields(log, func(k string) bool { return k == strings.ToLower(key) }, fields...)
}

// GetLevel 会调用默认子logger的Level方法
func (log *CombineLogger) GetLevel() Level {
	return log.Default().GetLevel()
}

// SetLevel 会调用默认子logger的SetLevel方法
func (log *CombineLogger) SetLevel(l Level) {
	log.Default().SetLevel(l)
}

// Trace logs a message at TraceLevel.
func (log *CombineLogger) Trace(args ...interface{}) {
	log.Default().Trace(fmt.Sprint(args...))
}

// Tracef logs a message at TraceLevel.
func (log *CombineLogger) Tracef(format string, args ...interface{}) {
	log.Default().Tracef(fmt.Sprintf(format, args...))
}

// TraceWithFields logs a message at TraceLevel. The message includes any fields passed
// at the log site, as well as any fields accumulated on the logger.
func (log *CombineLogger) TraceWithFields(msg string, fields ...Field) {
	log.Default().TraceWithFields(msg, fields...)
}

// Debug 会调用默认子logger的Debug方法
func (log *CombineLogger) Debug(args ...interface{}) {
	log.Default().Debug(args...)
}

// Debugf 会调用默认子logger的Debugf方法
func (log *CombineLogger) Debugf(format string, args ...interface{}) {
	log.Default().Debugf(format, args...)
}

// DebugWithFields 会调用默认子logger的DebugWithFields方法
func (log *CombineLogger) DebugWithFields(msg string, fields ...Field) {
	log.Default().DebugWithFields(msg, fields...)
}

// Info 会调用默认子logger的Info方法
func (log *CombineLogger) Info(args ...interface{}) {
	log.Default().Info(args...)
}

// Infof 会调用默认子logger的Infof方法
func (log *CombineLogger) Infof(format string, args ...interface{}) {
	log.Default().Infof(format, args...)
}

// InfoWithFields 会调用默认子logger的InfoWithFields方法
func (log *CombineLogger) InfoWithFields(msg string, fields ...Field) {
	log.Default().InfoWithFields(msg, fields...)
}

// Warn 会调用默认子logger的Warn方法
func (log *CombineLogger) Warn(args ...interface{}) {
	log.Default().Warn(args...)
}

// Warnf 会调用默认子logger的Warnf方法
func (log *CombineLogger) Warnf(format string, args ...interface{}) {
	log.Default().Warnf(format, args...)
}

// WarnWithFields 会调用默认子logger的WarnWithFields方法
func (log *CombineLogger) WarnWithFields(msg string, fields ...Field) {
	log.Default().WarnWithFields(msg, fields...)
}

// Error 会调用默认子logger的Error方法
func (log *CombineLogger) Error(args ...interface{}) {
	log.Default().Error(args...)
}

// Errorf 会调用默认子logger的Errorf方法
func (log *CombineLogger) Errorf(format string, args ...interface{}) {
	log.Default().Errorf(format, args...)
}

// ErrorWithFields 会调用默认子logger的ErrorWithFields方法
func (log *CombineLogger) ErrorWithFields(msg string, fields ...Field) {
	log.Default().ErrorWithFields(msg, fields...)
}

// Panic 会调用默认子logger的Panic方法
func (log *CombineLogger) Panic(args ...interface{}) {
	log.Default().Panic(args...)
}

// Panicf 会调用默认子logger的Panicf方法
func (log *CombineLogger) Panicf(format string, args ...interface{}) {
	log.Default().Panicf(format, args...)
}

// PanicWithFields 会调用默认子logger的PanicWithFields方法
func (log *CombineLogger) PanicWithFields(msg string, fields ...Field) {
	log.Default().PanicWithFields(msg, fields...)
}

// Fatal 会调用默认子logger的Fatal方法
func (log *CombineLogger) Fatal(args ...interface{}) {
	log.Default().Fatal(args...)
}

// Fatalf 会调用默认子logger的Fatalf方法
func (log *CombineLogger) Fatalf(format string, args ...interface{}) {
	log.Default().Fatalf(format, args...)
}

// FatalWithFields 会调用默认子logger的FatalWithFields方法
func (log *CombineLogger) FatalWithFields(msg string, fields ...Field) {
	log.Default().FatalWithFields(msg, fields...)
}
