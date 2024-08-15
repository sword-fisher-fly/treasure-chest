package log

import (
	"testing"
)

// 暂时还没想好怎么单元测试，这里用来做一些人工测试
func TestNewLogger(t *testing.T) {
	opts := []Option{
		IsWriteToFile(false),
		WithAppName("demo"),
		WithLogLevel(TraceLevel),
	}
	logger := New(opts...)
	logger.Trace("trace")
	logger.Debug("debug")
	logger.Info("info")

	logger.SetLevel(DebugLevel)
	logger.Trace("trace2")
	logger.Debug("debug2")
	logger.Info("info2")

	logger.SetLevel(InfoLevel)
	logger.Trace("trace3")
	logger.Debug("debug3")
	logger.Info("info3")
}

func TestLogWithFields(t *testing.T) {
	opts := []Option{
		IsWriteToFile(false),
		WithAppName("demo"),
	}
	logger := New(opts...)
	logger.Info("first with no fields")

	loggerA := logger.WithFields(String("field1", "value1"))
	loggerA.Info("first with field1")

	logger.Info("second with no fields")
}
