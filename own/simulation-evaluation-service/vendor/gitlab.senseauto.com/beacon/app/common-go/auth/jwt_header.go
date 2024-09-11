package auth

import (
	"context"
	"fmt"
	"strconv"
	"strings"

	"github.com/grpc-ecosystem/grpc-gateway/v2/runtime"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	"google.golang.org/grpc/metadata"
)

func ExtractAuthHeader(ctx context.Context) (string, error) {
	authorization := extractItemFromHeader(ctx, cmconstant.AuthorizationHeader, "")
	if authorization == "" {
		return "", nil
	}

	return unbearer(authorization), nil
}

func ExtractClientIDFromHeader(ctx context.Context) (string, error) {
	clientID := extractItemFromHeader(ctx, cmconstant.ClientIDHeader, "")
	if clientID == "" {
		return "", fmt.Errorf("client id is empty")
	}

	return clientID, nil
}

func ExtractSwitchTokenHeader(ctx context.Context) (string, error) {
	authorization := extractItemFromHeader(ctx, cmconstant.SwitchTokenHeader, "")
	if authorization == "" {
		return "", nil
	}

	return unbearer(authorization), nil
}

func ExtractTenantHeader(ctx context.Context, defaultTenantID uint64) (uint64, error) {
	strTenantID := extractItemFromHeader(ctx, cmconstant.TenantIDHeader, "")
	if strTenantID == "" {
		return defaultTenantID, nil
	}

	tenantID, err := strconv.ParseUint(strTenantID, 10, 64)
	if err != nil {
		return defaultTenantID, err
	}

	return tenantID, err
}

func HasClientIDHeader(ctx context.Context) bool {
	if _, err := ExtractClientIDFromHeader(ctx); err != nil {
		return false
	}

	return true
}

func extractItemFromHeader(ctx context.Context, headerName string, defaultValue string) string {
	md, ok := metadata.FromIncomingContext(ctx)
	if !ok {
		return defaultValue
	}

	values := md.Get(strings.ToLower(headerName))
	values = stripEmpty(values)

	if len(values) == 0 {
		wsProtocols := md.Get(strings.ToLower(runtime.MetadataPrefix + cmconstant.WebsocketProtocolHeader))
		if len(wsProtocols) == 0 {
			return defaultValue
		}

		idx := -1

		splitProtocols := split(wsProtocols[0], "[,\\s]+")
		for i, v := range splitProtocols {
			if strings.EqualFold(v, headerName) {
				idx = i
				break
			}
		}

		if idx >= 0 {
			values = splitProtocols[idx+1:]
		}

		if len(values) == 0 {
			return defaultValue
		}
	}

	return values[0]
}
