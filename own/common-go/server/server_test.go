package server

import (
	"context"
	"encoding/json"
	"fmt"
	"os"
	"testing"

	"github.com/go-resty/resty/v2"
	"github.com/google/uuid"
	"github.com/stretchr/testify/require"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/common-go/server/pb"
	"google.golang.org/grpc"
	"google.golang.org/grpc/credentials/insecure"
)

type mockServer struct {
	pb.UnimplementedTestServer
}

func (s *mockServer) Echo(ctx context.Context, in *pb.EchoRequest) (*pb.EchoReply, error) {
	l := cmlog.Extract(ctx)
	l.InfoWithFields("hello world", cmlog.String("test", "abc"))

	return &pb.EchoReply{RespMessage: in.ReqMessage}, nil
}

func (s *mockServer) EchoError(ctx context.Context, in *pb.EchoRequest) (*pb.EchoReply, error) {
	return nil, cmerror.InternalServerError
}

type mockServer2 struct {
	pb.UnimplementedTest2Server
}

func (s *mockServer2) Bye(ctx context.Context, in *pb.EchoRequest) (*pb.EchoReply, error) {
	l := cmlog.Extract(ctx)
	l.InfoWithFields("bye world", cmlog.String("test", "abc"))

	return &pb.EchoReply{RespMessage: in.ReqMessage}, nil
}

func (s *mockServer2) ByeError(ctx context.Context, in *pb.EchoRequest) (*pb.EchoReply, error) {
	return nil, cmerror.InternalServerError
}

const _rpcPort = 50055
const _httpPort = 8080

func TestMain(m *testing.M) {
	srv := newChainServer(_rpcPort, _httpPort)
	exitCode := m.Run()

	srv.Close()
	os.Exit(exitCode)
}

func TestWrongRPCRegister(t *testing.T) {
	wrongRegister := func(i int) {
		println(i)
	}
	rpcPort := 50055
	s := &Server{
		rpcPort:      rpcPort,
		rpcRegisters: []RPCRegister{{wrongRegister, &mockServer{}}},
	}
	err := s.checkRPC()
	require.Error(t, err)
}

func TestRPC(t *testing.T) {
	testRPCClient(t, 1, _rpcPort, false)
}

func TestRPCError(t *testing.T) {
	testRPCClient(t, 1, _rpcPort, true)
}

func TestHTTP(t *testing.T) {
	testHTTPClient(t, 1, _httpPort, false)
}

func TestHTTPError(t *testing.T) {
	testHTTPClient(t, 1, _httpPort, true)
}

func TestRPCChain(t *testing.T) {
	testRPCClient(t, 1, _rpcPort, false)
	testRPCClient(t, 2, _rpcPort, false)
}

func TestRPCChainError(t *testing.T) {
	testRPCClient(t, 1, _rpcPort, true)
	testRPCClient(t, 2, _rpcPort, true)
}

func TestHTTPChain(t *testing.T) {
	testHTTPClient(t, 1, _httpPort, false)
	testHTTPClient(t, 2, _httpPort, false)
}

func TestHTTPChainError(t *testing.T) {
	testHTTPClient(t, 1, _httpPort, true)
	testHTTPClient(t, 2, _httpPort, true)
}

func newChainServer(rpcPort int, httpPort int) *Server {
	logger := cmlog.New(
		cmlog.WithAppName("demo"),
		cmlog.IsWriteToFile(false),
		cmlog.WithLogLevel(cmlog.DebugLevel),
	)

	srv := New(
		WithLogger(logger),
		WithMaxRecvSize(1*1024*1024),
	)

	go func() {
		if httpPort != 0 {
			srv.
				ChainRPC(rpcPort,
					RPCRegister{pb.RegisterTestServer, &mockServer{}},
					RPCRegister{pb.RegisterTest2Server, &mockServer2{}},
				).
				ChainHTTP(httpPort,
					HTTPRegister{Register: pb.RegisterTestHandlerFromEndpoint},
					HTTPRegister{Register: pb.RegisterTest2HandlerFromEndpoint},
				).
				Run()
		} else {
			srv.
				ChainRPC(rpcPort,
					RPCRegister{pb.RegisterTestServer, &mockServer{}},
					RPCRegister{pb.RegisterTest2Server, &mockServer2{}},
				).
				Run()
		}
	}()

	return srv
}

func testRPCClient(t *testing.T, clientNo int, port int, causeError bool) {
	conn, err := grpc.Dial(fmt.Sprintf("localhost:%v", port), grpc.WithTransportCredentials(insecure.NewCredentials()), grpc.WithBlock())
	require.NoError(t, err)

	defer conn.Close()

	msg := "abc"

	if clientNo == 1 {
		c := pb.NewTestClient(conn)

		if causeError {
			_, err = c.EchoError(context.Background(), &pb.EchoRequest{ReqMessage: msg})
			require.Error(t, err)

			e := cmerror.FromStatusError(err)
			require.Error(t, e)
			require.Equal(t, e.Code(), cmerror.InternalServerError.Code())
		} else {
			r, err := c.Echo(context.Background(), &pb.EchoRequest{ReqMessage: msg})
			require.NoError(t, err)
			require.Equal(t, msg, r.GetRespMessage())
		}
	} else {
		c := pb.NewTest2Client(conn)

		if causeError {
			_, err = c.ByeError(context.Background(), &pb.EchoRequest{ReqMessage: msg})
			require.Error(t, err)

			e := cmerror.FromStatusError(err)
			require.Error(t, e)
			require.Equal(t, e.Code(), cmerror.InternalServerError.Code())
		} else {
			r, err := c.Bye(context.Background(), &pb.EchoRequest{ReqMessage: msg})
			require.NoError(t, err)
			require.Equal(t, msg, r.GetRespMessage())
		}
	}
}

func testHTTPClient(t *testing.T, clientNo int, port int, causeError bool) {
	type ReqM struct {
		Message string `json:"req_message"`
	}

	type RespM struct {
		Message string `json:"resp_message"`
	}

	msg := "abc"
	traceID := uuid.New().String()

	api := "echo"
	if clientNo != 1 {
		api = "bye"
	}

	url := fmt.Sprintf("http://localhost:%v/v1/test/%v?q=2", port, api)
	if causeError {
		url = fmt.Sprintf("http://localhost:%v/v1/test/%v-error?q=2", port, api)
	}

	resp, err := resty.New().R().
		SetHeader(cmconstant.TraceIDHeader, traceID).
		SetBody(ReqM{Message: msg}).
		Post(url)
	require.NoError(t, err)

	if !causeError {
		m := RespM{}
		err = json.Unmarshal(resp.Body(), &m)
		require.NoError(t, err)
		require.Equal(t, m.Message, msg)
	} else {
		e := ErrorObject{}
		err = json.Unmarshal(resp.Body(), &e)
		require.NoError(t, err)
		require.Equal(t, uint32(e.Code), cmerror.InternalServerError.Code())
	}

	require.Equal(t, traceID, resp.Header().Get(cmconstant.TraceIDHeader))
}
