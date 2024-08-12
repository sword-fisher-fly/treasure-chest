package main

import (
	"context"
	"fmt"
	"strings"
	"time"

	auth_api "gitlab.senseauto.com/beacon/app/proto/api/auth-service/v1"
	"google.golang.org/grpc"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/metadata"
	"google.golang.org/grpc/status"
)

const (
	headerAuth = "X-Auth-User-Info"

	defaultUserInfo = `{"platform":1,"user_id":10000}`
)

type AuthServer struct {
	auth_api.UnimplementedAuthServiceServer
}

func NewAuthServer() *AuthServer {
	return &AuthServer{}
}

func (s *AuthServer) Auth(ctx context.Context, req *auth_api.AuthRequest) (*auth_api.AuthReply, error) {
	md, ok := metadata.FromIncomingContext(ctx)
	if !ok {
		return nil, status.Error(codes.Unauthenticated, "no metadata from incomming context")
	}

	values := md.Get(strings.ToLower(AuthorizationHeader))
	if len(values) == 0 || values[0] == "" {
		return nil, status.Error(codes.Unauthenticated, "header authorization is needed")
	}

	now := time.Now()
	fmt.Printf("Time: %s, Auth metadata: %v\n", now, md)

	if err := grpc.SetHeader(ctx,
		metadata.Pairs(headerAuth, defaultUserInfo),
	); err != nil {
		return nil, err
	}

	return &auth_api.AuthReply{}, nil
}
