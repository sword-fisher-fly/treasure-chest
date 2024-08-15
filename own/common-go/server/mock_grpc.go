package server

import "google.golang.org/grpc"

func NewMockRPCRegister() RPCRegister {
	type mockServer interface{}

	mockRegister := func(s grpc.ServiceRegistrar, srv mockServer) {}
	mockSvr := struct{}{}

	return RPCRegister{Register: mockRegister, Server: mockSvr}
}
