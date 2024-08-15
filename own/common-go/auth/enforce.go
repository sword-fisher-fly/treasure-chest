package auth

import (
	"context"
	"encoding/json"
	"fmt"

	"github.com/grpc-ecosystem/grpc-gateway/v2/runtime"
	"github.com/open-policy-agent/opa/rego"
	"gitlab.senseauto.com/beacon/app/common-go/client"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	auth_api "gitlab.senseauto.com/beacon/app/proto/api/auth-service/v1"
	"google.golang.org/genproto/googleapis/api/httpbody"
	"google.golang.org/grpc"
	"google.golang.org/grpc/metadata"
)

type Output struct {
	Result  rego.ResultSet       `json:"result,omitempty"`
	Partial *rego.PartialQueries `json:"partial,omitempty"`
}

type Enforce struct {
	grpcAuthKey string
	unknowns    []string
}

func NewEnforce() *Enforce {
	return &Enforce{}
}

func (f *Enforce) WithGRPCAuthKey(v string) *Enforce {
	f.grpcAuthKey = v
	return f
}

func (f *Enforce) WithUnknowns(v []string) *Enforce {
	f.unknowns = v
	return f
}

func (f *Enforce) EnforceData(ctx context.Context, req interface{}, data map[string]interface{}) error {
	r, err := f.Enforce(ctx, req)
	if err != nil {
		return err
	}

	if !r.IsAllowed() {
		if err := r.Eval(ctx, data); err != nil {
			return err
		}
	}

	return nil
}

func (f *Enforce) EnforceFill(ctx context.Context, req interface{}, filters ...interface{}) error {
	r, err := f.Enforce(ctx, req)
	if err != nil {
		return err
	}

	if !r.IsAllowed() {
		for _, filter := range filters {
			if err := r.Fill(filter); err != nil {
				return err
			}
		}
	}

	return nil
}

func (f *Enforce) Enforce(ctx context.Context, req interface{}) (*EnforceResult, error) {
	userInfo, err := ExtractUserInfoHeader(ctx)
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	// 如果是系统发起的，直接同意
	if userInfo.IsSystem {
		return &EnforceResult{isDirectAllowed: true}, nil
	}

	reqRaw, err := json.Marshal(req)
	if err != nil {
		return nil, cmerror.BadRequest.WithError(err)
	}

	conn := client.GRPC.GetConn(f.grpcAuthKey)
	if conn == nil {
		return nil, cmerror.InternalServerError.WithMessage("not config auth grpc")
	}

	cli := auth_api.NewAuthServiceClient(conn)

	newCtx, cancel := client.GRPC.NewContext(ctx, f.grpcAuthKey)
	defer cancel()

	newCtx = metadata.AppendToOutgoingContext(newCtx, cmconstant.MethodHeader, f.getMethodName(ctx))

	reply, err := cli.Enforce(newCtx, &auth_api.EnforceRequest{Info: &auth_api.EnforceRequest_Info{
		Body:     &httpbody.HttpBody{Data: reqRaw},
		Unknowns: f.unknowns,
	}})
	if err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	var output Output
	if err := json.Unmarshal(reply.Body.Data, &output); err != nil {
		return nil, cmerror.InternalServerError.WithError(err)
	}

	switch reply.Type {
	case auth_api.EnforceReply_DENIED:
		return nil, cmerror.Unauthorized
	case auth_api.EnforceReply_ALLOWED:
		return &EnforceResult{isDirectAllowed: true}, nil
	case auth_api.EnforceReply_PARTIAL:
		return &EnforceResult{isDirectAllowed: false, result: output, unknowns: f.unknowns}, nil
	default:
		return nil, cmerror.InternalServerError.WithMessage(fmt.Sprintf("enforce type %v is undefined", reply.Type))
	}
}

func (f *Enforce) getMethodName(ctx context.Context) string {
	full, ok := grpc.Method(ctx)
	if ok {
		return full
	}

	full, ok = runtime.RPCMethod(ctx)
	if ok {
		return full
	}

	return ""
}
