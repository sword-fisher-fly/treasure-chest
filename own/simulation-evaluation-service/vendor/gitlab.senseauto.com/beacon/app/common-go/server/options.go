package server

import (
	"os"
	"path/filepath"

	"github.com/grpc-ecosystem/grpc-gateway/v2/runtime"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

var (
	defaultOptions = &options{
		isLogToFile:  true,
		serverName:   filepath.Base(os.Args[0]),
		needShutdown: false,
	}
)

type options struct {
	isLogToFile         bool
	serverName          string
	logger              cmlog.Logger
	requestDeciderFunc  PayloadLoggingDecider
	responseDeciderFunc PayloadLoggingDecider
	maxRecvSize         int
	needShutdown        bool
	allowCORSopt        AllowCORSOption
	serveMuxOption      []runtime.ServeMuxOption
}

type AllowCORSOption struct {
	Enable bool
	Origin string
}

func evaluateOpt(opts []Option) *options {
	optCopy := &options{}
	*optCopy = *defaultOptions

	for _, o := range opts {
		o(optCopy)
	}

	return optCopy
}

// Option 用于自定义server的属性
type Option func(*options)

// WithLogger 用于指定日志实例
func WithLogger(logger cmlog.Logger) Option {
	return func(o *options) {
		o.logger = logger
	}
}

// IsLogToFile 如果指定了*WithLogger*，这个选项无效
func IsLogToFile(b bool) Option {
	return func(o *options) {
		o.isLogToFile = b
	}
}

// WithName 如果指定了*WithLogger*，这个选项无效
func WithName(n string) Option {
	return func(o *options) {
		o.serverName = n
	}
}

// WithRequestDecider 用于如何决定是否打印请求体日志
func WithRequestDecider(f PayloadLoggingDecider) Option {
	return func(o *options) {
		o.requestDeciderFunc = f
	}
}

// WithResponseDecider 用于如何决定是否打印响应体日志
func WithResponseDecider(f PayloadLoggingDecider) Option {
	return func(o *options) {
		o.responseDeciderFunc = f
	}
}

// WithMaxRecvSize 用于决定请求体的大小，默认4M
func WithMaxRecvSize(m int) Option {
	return func(o *options) {
		if m > 0 {
			o.maxRecvSize = m
		}
	}
}

// AddShutdown 告知服务是否要增加shutdown逻辑
func AddShutdown() Option {
	return func(o *options) {
		o.needShutdown = true
	}
}

// WithAllowCORS 用于设定是否允许跨域并配置origin
func WithAllowCORS(opt AllowCORSOption) Option {
	return func(o *options) {
		o.allowCORSopt = opt
	}
}

func WithMuxOption(opt []runtime.ServeMuxOption) Option {
	return func(o *options) {
		o.serveMuxOption = opt
	}
}
