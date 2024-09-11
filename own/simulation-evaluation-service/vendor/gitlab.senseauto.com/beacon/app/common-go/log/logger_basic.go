package log

import (
	"fmt"

	"go.uber.org/zap"
)

var _ Logger = &BasicLogger{}

// BasicLogger 基础日志结构体
type BasicLogger struct {
	internal  *zap.Logger
	amLevel   zap.AtomicLevel
	selfLevel Level
}

// Combine 便利获取组合logger的方法
func (log *BasicLogger) Combine() *CombineLogger {
	panic("This isn't combine logger")
}

// Sync calls the underlying Core's Sync method, flushing any buffered log
// entries. Applications should take care to call Sync before exiting.
func (log *BasicLogger) Sync() error {
	return log.internal.Sync()
}

// WithFields creates a child logger and adds structured context to it. Fields added
// to the child don't affect the parent, and vice versa.
func (log *BasicLogger) WithFields(fields ...Field) Logger {
	return cloneWithFields(log, nil, fields...)
}

// GetLevel returns the minimum enabled log level.
func (log *BasicLogger) GetLevel() Level {
	return log.selfLevel
}

// SetLevel alters the logging level.
func (log *BasicLogger) SetLevel(l Level) {
	log.selfLevel = l
	log.amLevel.SetLevel(mappingLevel(l))
}

// Trace logs a message at TraceLevel.
func (log *BasicLogger) Trace(args ...interface{}) {
	if log.selfLevel <= TraceLevel {
		log.internal.Debug(fmt.Sprint(args...))
	}
}

// Tracef logs a message at TraceLevel.
func (log *BasicLogger) Tracef(format string, args ...interface{}) {
	if log.selfLevel <= TraceLevel {
		log.internal.Debug(fmt.Sprintf(format, args...))
	}
}

// TraceWithFields logs a message at TraceLevel. The message includes any fields passed
// at the log site, as well as any fields accumulated on the logger.
func (log *BasicLogger) TraceWithFields(msg string, fields ...Field) {
	if log.selfLevel <= TraceLevel {
		log.internal.Debug(msg, fields...)
	}
}

// Debug logs a message at DebugLevel.
func (log *BasicLogger) Debug(args ...interface{}) {
	log.internal.Debug(fmt.Sprint(args...))
}

// Debugf logs a message at DebugLevel.
func (log *BasicLogger) Debugf(format string, args ...interface{}) {
	log.internal.Debug(fmt.Sprintf(format, args...))
}

// DebugWithFields logs a message at DebugLevel. The message includes any fields passed
// at the log site, as well as any fields accumulated on the logger.
func (log *BasicLogger) DebugWithFields(msg string, fields ...Field) {
	log.internal.Debug(msg, fields...)
}

// Info logs a message at InfoLevel.
func (log *BasicLogger) Info(args ...interface{}) {
	log.internal.Info(fmt.Sprint(args...))
}

// Infof logs a message at InfoLevel.
func (log *BasicLogger) Infof(format string, args ...interface{}) {
	log.internal.Info(fmt.Sprintf(format, args...))
}

// InfoWithFields logs a message at InfoLevel. The message includes any fields passed
// at the log site, as well as any fields accumulated on the logger.
func (log *BasicLogger) InfoWithFields(msg string, fields ...Field) {
	log.internal.Info(msg, fields...)
}

// Warn logs a message at WarnLevel.
func (log *BasicLogger) Warn(args ...interface{}) {
	log.internal.Warn(fmt.Sprint(args...))
}

// Warnf logs a message at WarnLevel.
func (log *BasicLogger) Warnf(format string, args ...interface{}) {
	log.internal.Warn(fmt.Sprintf(format, args...))
}

// WarnWithFields logs a message at WarnLevel. The message includes any fields passed
// at the log site, as well as any fields accumulated on the logger.
func (log *BasicLogger) WarnWithFields(msg string, fields ...Field) {
	log.internal.Warn(msg, fields...)
}

// Error logs a message at ErrorLevel.
func (log *BasicLogger) Error(args ...interface{}) {
	log.internal.Error(fmt.Sprint(args...))
}

// Errorf logs a message at ErrorLevel.
func (log *BasicLogger) Errorf(format string, args ...interface{}) {
	log.internal.Error(fmt.Sprintf(format, args...))
}

// ErrorWithFields logs a message at ErrorLevel. The message includes any fields passed
// at the log site, as well as any fields accumulated on the logger.
func (log *BasicLogger) ErrorWithFields(msg string, fields ...Field) {
	log.internal.Error(msg, fields...)
}

// Panic logs a message at PanicLevel.
func (log *BasicLogger) Panic(args ...interface{}) {
	log.internal.Panic(fmt.Sprint(args...))
}

// Panicf logs a message at PanicLevel.
func (log *BasicLogger) Panicf(format string, args ...interface{}) {
	log.internal.Panic(fmt.Sprintf(format, args...))
}

// PanicWithFields logs a message at PanicLevel. The message includes any fields passed
// at the log site, as well as any fields accumulated on the logger.
func (log *BasicLogger) PanicWithFields(msg string, fields ...Field) {
	log.internal.Panic(msg, fields...)
}

// Fatal logs a message at FatalLevel.
func (log *BasicLogger) Fatal(args ...interface{}) {
	log.internal.Fatal(fmt.Sprint(args...))
}

// Fatalf logs a message at FatalLevel.
func (log *BasicLogger) Fatalf(format string, args ...interface{}) {
	log.internal.Fatal(fmt.Sprintf(format, args...))
}

// FatalWithFields logs a message at FatalLevel. The message includes any fields passed
// at the log site, as well as any fields accumulated on the logger.
func (log *BasicLogger) FatalWithFields(msg string, fields ...Field) {
	log.internal.Fatal(msg, fields...)
}
