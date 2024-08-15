package auth

import (
	"context"
	"strings"

	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	"google.golang.org/grpc/metadata"
)

func ExtractMethodHeader(ctx context.Context) (string, error) {
	md, ok := metadata.FromIncomingContext(ctx)
	if !ok {
		return "", cmerror.BadRequest.WithMessage("empty metadata")
	}

	strMethods := md.Get(strings.ToLower(cmconstant.MethodHeader))
	if len(strMethods) == 0 {
		return "", cmerror.BadRequest.WithMessage("empty method")
	}

	return strMethods[0], nil
}
