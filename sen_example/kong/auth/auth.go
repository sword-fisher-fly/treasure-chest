package main

import (
	"context"
	"log"
	"net"
	"net/http"
	_ "net/http/pprof"

	grpcMiddleware "github.com/grpc-ecosystem/go-grpc-middleware"
	grpcValidator "github.com/grpc-ecosystem/go-grpc-middleware/validator"
	"github.com/grpc-ecosystem/grpc-gateway/v2/runtime"
	"google.golang.org/grpc"
	"google.golang.org/grpc/health"

	auth_api "gitlab.senseauto.com/beacon/app/proto/api/auth-service/v1"
	healthPB "google.golang.org/grpc/health/grpc_health_v1"

	"google.golang.org/grpc/reflection"
	"google.golang.org/protobuf/encoding/protojson"
)

const (
	GRPCPort = ":5051"
	HTTPPort = ":8081"
)

func main() {
	go func() {
		_ = http.ListenAndServe(":6061", nil)
	}()

	s := grpc.NewServer(
		grpc.UnaryInterceptor(
			grpcMiddleware.ChainUnaryServer(
				grpcValidator.UnaryServerInterceptor(),
			),
		),
	)

	auth_api.RegisterAuthServiceServer(s, NewAuthServer())
	healthPB.RegisterHealthServer(s, health.NewServer())

	reflection.Register(s)
	lis, err := net.Listen("tcp", GRPCPort)
	if err != nil {
		log.Fatalf("failed to listen: %v", err)
	}

	log.Printf("Start grpc server on port[:%s]...", GRPCPort)
	grpcError := make(chan error)
	go func() {
		if err := s.Serve(lis); err != nil {
			grpcError <- err
		}
	}()

	ctx, cancel := context.WithCancel(context.Background())
	defer cancel()

	mux := runtime.NewServeMux(
		runtime.WithMarshalerOption(runtime.MIMEWildcard, &runtime.JSONPb{
			MarshalOptions: protojson.MarshalOptions{
				UseProtoNames:   true,
				EmitUnpopulated: false,
			},
			UnmarshalOptions: protojson.UnmarshalOptions{
				DiscardUnknown: true,
			},
		}),
		runtime.WithIncomingHeaderMatcher(CustomIncomingHeaderMatcher),
		runtime.WithOutgoingHeaderMatcher(CustomOutgoingHeaderMatcher),
	)
	opts := []grpc.DialOption{grpc.WithInsecure()}

	if err := auth_api.RegisterAuthServiceHandlerFromEndpoint(ctx, mux, GRPCPort, opts); err != nil {
		log.Fatalf("failed to register auth service handler from endpoint")
	}

	log.Printf("Start http server on port[:%s]", HTTPPort)
	httpError := make(chan error)
	go func() {
		if err := http.ListenAndServe(HTTPPort, mux); err != nil {
			httpError <- err
		}
	}()

	select {
	case err := <-grpcError:
		log.Fatalf("Failed to start grpc server: %v", err)
	case err := <-httpError:
		log.Fatalf("Failed to start http server: %v", err)
	}
}
