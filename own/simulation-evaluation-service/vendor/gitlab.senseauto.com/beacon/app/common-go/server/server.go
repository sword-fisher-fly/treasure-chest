package server

import (
	"context"
	"errors"
	"fmt"
	"net"
	"net/http"
	"os"
	"os/signal"
	"reflect"
	"syscall"
	"time"

	grpc_middleware "github.com/grpc-ecosystem/go-grpc-middleware"
	grpc_validator "github.com/grpc-ecosystem/go-grpc-middleware/validator"
	"github.com/grpc-ecosystem/grpc-gateway/v2/runtime"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"google.golang.org/grpc"
	"google.golang.org/grpc/credentials/insecure"
	"google.golang.org/protobuf/encoding/protojson"
)

const (
	enumMIMEType = "application/json+enum"
)

// Server 定义了服务的结构对象
type Server struct {
	options       *options
	rpcPort       int
	rpcRegisters  []RPCRegister
	rpcSrv        *grpc.Server
	httpPort      int
	httpRegisters []HTTPRegister
	httpSrv       *http.Server
	shutdownFunc  func()
}

// RPCRegister 定义了RPC注册函数结构
type RPCRegister struct {
	Register interface{}
	Server   interface{}
}

type HTTPRegisterFunc func(ctx context.Context, mux *runtime.ServeMux, endpoint string, opts []grpc.DialOption) error

// HTTPRegister 定义了HTTP注册函数结构
type HTTPRegister struct {
	Register HTTPRegisterFunc
}

// New 新增Server实例
func New(opts ...Option) *Server {
	o := evaluateOpt(opts)
	return &Server{options: o}
}

// RPC 定义RPC的注册服务函数，支持单个RPC服务，`RPC`和`ChainRPC`必须至少有一个
func (s *Server) RPC(port int, register interface{}, srv interface{}) *Server {
	s.rpcPort = port
	s.appendRPCRegister(RPCRegister{Register: register, Server: srv})

	return s
}

// ChainRPC 定义RPC的注册服务函数，支持多个RPC服务，`RPC`和`ChainRPC`必须至少有一个
func (s *Server) ChainRPC(port int, registers ...RPCRegister) *Server {
	s.rpcPort = port
	s.appendRPCRegister(registers...)

	return s
}

func (s *Server) appendRPCRegister(registers ...RPCRegister) {
	if s.rpcRegisters == nil {
		s.rpcRegisters = []RPCRegister{}
	}

	s.rpcRegisters = append(s.rpcRegisters, registers...)
}

// HTTP 定义HTTP的注册服务函数，支持单个HTTP服务，可选，如果没有调用就不会有http服务
func (s *Server) HTTP(port int, register HTTPRegisterFunc) *Server {
	s.httpPort = port
	s.appendHTTPRegister(HTTPRegister{Register: register})

	return s
}

// ChainHTTP 定义HTTP的注册服务函数，支持多个HTTP服务，可选，如果没有调用就不会有http服务
func (s *Server) ChainHTTP(port int, registers ...HTTPRegister) *Server {
	s.httpPort = port
	s.appendHTTPRegister(registers...)

	return s
}

func (s *Server) appendHTTPRegister(registers ...HTTPRegister) {
	if s.httpRegisters == nil {
		s.httpRegisters = []HTTPRegister{}
	}

	s.httpRegisters = append(s.httpRegisters, registers...)
}

// Shutdown 定义了遇到系统信号关闭时，额外要执行的逻辑
// 如果传入函数不为空，自动执行option中AddShutdown的逻辑
func (s *Server) Shutdown(shutdownFunc func()) *Server {
	s.shutdownFunc = shutdownFunc
	s.options.needShutdown = true

	return s
}

// Run 启动服务
func (s *Server) Run() {
	if s.options.logger == nil {
		s.options.logger = cmlog.New(
			cmlog.WithAppName(s.options.serverName),
			cmlog.IsWriteToFile(s.options.isLogToFile),
		)
	}
	defer s.options.logger.Sync() //nolint:errcheck

	process := func(f func(), routine bool) {
		if routine {
			go f()
		} else {
			f()
		}
	}

	if s.options.needShutdown {
		quit := make(chan os.Signal, 1)
		signal.Notify(quit, os.Interrupt, syscall.SIGINT, syscall.SIGQUIT, syscall.SIGTERM)

		process(s.processHTTP, true)
		process(s.processRPC, true)

		<-quit
		s.shutdownEx()
	} else {
		process(s.processHTTP, true)
		process(s.processRPC, false)
	}
}

// Close 关闭服务
func (s *Server) Close() {
	if s.httpSrv != nil {
		if err := s.httpSrv.Close(); err != nil {
			if !errors.Is(err, http.ErrServerClosed) {
				s.options.logger.Panic(err)
			}
		}

		s.httpSrv = nil
	}

	if s.rpcSrv != nil {
		s.rpcSrv.Stop()
		s.rpcSrv = nil
	}
}

func (s *Server) processRPC() {
	if len(s.rpcRegisters) == 0 {
		s.options.logger.Panic("grpc failed: no register function")
	}

	if err := s.checkRPC(); err != nil {
		s.options.logger.Panic(err)
	}

	if err := s.runRPC(); err != nil {
		s.options.logger.Panic(err)
	}
}

func (s *Server) checkRPC() error {
	for i, rpcRegister := range s.rpcRegisters {
		mt := reflect.TypeOf(rpcRegister.Register)
		if mt.Kind() != reflect.Func {
			return fmt.Errorf("the [%v]th rpc register must be function", i)
		}

		// check register must be like func RegisterXXXXServer(s grpc.ServiceRegistrar, srv XXXXServer)
		in := mt.NumIn()
		out := mt.NumOut()

		if in != 2 || out != 0 {
			return fmt.Errorf("the number of inputs or outputs of the [%v]th rpc register is not correct", i)
		}

		msgFmt := "the definition of the [%v]th rpc register is not correct: %v"

		for i := 0; i < in; i++ {
			arg := mt.In(i)

			switch i {
			case 0:
				it := reflect.TypeOf((*grpc.ServiceRegistrar)(nil)).Elem()
				if reflect.TypeOf(arg).Implements(it) {
					return fmt.Errorf(msgFmt, i, "1st arg is not \"grpc.ServiceRegistrar\"")
				}
			case 1:
				if !reflect.TypeOf(rpcRegister.Server).Implements(arg) {
					return fmt.Errorf(msgFmt, i, "2nd arg is not \"XXXXServer\"")
				}
			}
		}
	}

	return nil
}

func (s *Server) runRPC() error {
	l, err := net.Listen("tcp", fmt.Sprintf(":%v", s.rpcPort))
	if err != nil {
		return err
	}

	opts := []grpc.ServerOption{
		grpc_middleware.WithUnaryServerChain(
			UnaryServerRecoveryHandler(s.options.logger),
			grpc_validator.UnaryServerInterceptor(),
			UnaryServerCallHandler(s.options.logger),
			UnaryServerLogPayload(s.options.requestDeciderFunc, s.options.responseDeciderFunc),
			UnaryServerErrorHandler(),
		),
		grpc_middleware.WithStreamServerChain(
			StreamServerRecoveryHandler(s.options.logger),
			grpc_validator.StreamServerInterceptor(),
			StreamServerCallHandler(s.options.logger),
			StreamServerErrorHandler(),
		),
	}

	if s.options.maxRecvSize > 0 {
		opts = append(opts, grpc.MaxRecvMsgSize(s.options.maxRecvSize))
	}

	rpcSrv := grpc.NewServer(opts...)
	s.rpcSrv = rpcSrv

	for _, rpcRegister := range s.rpcRegisters {
		register := reflect.ValueOf(rpcRegister.Register)
		args := make([]reflect.Value, 2)
		args[0] = reflect.ValueOf(rpcSrv)
		args[1] = reflect.ValueOf(rpcRegister.Server)
		register.Call(args)
	}

	s.options.logger.Infof("starting rpc server on port [%v]", s.rpcPort)

	return rpcSrv.Serve(l)
}

func (s *Server) processHTTP() {
	if len(s.httpRegisters) != 0 {
		if err := s.runHTTP(); err != nil {
			if !errors.Is(err, http.ErrServerClosed) {
				s.options.logger.Panic(err)
			} else {
				s.options.logger.Errorf("process http failed: %v", err)
			}
		}
	}
}

func (s *Server) runHTTP() error {
	ctx := context.Background()
	ctx, cancel := context.WithCancel(ctx)

	defer cancel()

	strEnumMarshaler := &runtime.JSONPb{
		MarshalOptions:   protojson.MarshalOptions{UseProtoNames: true, EmitUnpopulated: true},
		UnmarshalOptions: protojson.UnmarshalOptions{},
	}

	numEnumMarshaler := &runtime.JSONPb{
		MarshalOptions:   protojson.MarshalOptions{UseProtoNames: true, EmitUnpopulated: true, UseEnumNumbers: true},
		UnmarshalOptions: protojson.UnmarshalOptions{},
	}
	muxOpts := []runtime.ServeMuxOption{
		runtime.WithMarshalerOption(enumMIMEType, strEnumMarshaler),
		runtime.WithMarshalerOption(runtime.MIMEWildcard, numEnumMarshaler),
		runtime.WithIncomingHeaderMatcher(CustomIncomingHeaderMatcher),
		runtime.WithOutgoingHeaderMatcher(CustomOutgoingHeaderMatcher),
		runtime.WithForwardResponseOption(AllowCORSHandler(s.options.allowCORSopt)),
		runtime.WithForwardResponseOption(ForwardHandler),
		runtime.WithErrorHandler(ErrorHandler(s.options.allowCORSopt)),
	}

	if len(s.options.serveMuxOption) > 0 {
		muxOpts = append(muxOpts, s.options.serveMuxOption...)
	}

	mux := runtime.NewServeMux(
		muxOpts...,
	)
	opts := []grpc.DialOption{
		grpc.WithTransportCredentials(insecure.NewCredentials()),
	}

	if s.options.maxRecvSize > 0 {
		opts = append(opts, grpc.WithDefaultCallOptions(grpc.MaxCallRecvMsgSize(s.options.maxRecvSize)))
	}

	for _, httpRegister := range s.httpRegisters {
		if err := httpRegister.Register(ctx, mux, fmt.Sprintf("localhost:%v", s.rpcPort), opts); err != nil {
			return err
		}
	}

	// Start HTTP rpcsrv (and proxy calls to gRPC rpcsrv endpoint)
	s.options.logger.Infof("starting http server on port [%v]", s.httpPort)

	httpSrv := &http.Server{
		Addr:              fmt.Sprintf(":%v", s.httpPort),
		Handler:           WrapMux(s.options.logger, mux, s.options.allowCORSopt),
		ReadHeaderTimeout: time.Minute,
	}
	s.httpSrv = httpSrv

	return httpSrv.ListenAndServe()
}

func (s *Server) shutdownEx() {
	s.Close()

	if s.shutdownFunc != nil {
		s.shutdownFunc()
	}

	s.options.logger.Info("server is closed")
}
