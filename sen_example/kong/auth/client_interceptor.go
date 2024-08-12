package main

import (
	"fmt"
	"net/textproto"
	"strings"

	"github.com/grpc-ecosystem/grpc-gateway/v2/runtime"
	"github.com/samber/lo"
)

const (
	headerContentType = "Content-Type"

	ForwardedHeaderPrefix = "X-Forwarded-"
	TraceIDHeader         = "X-Sensetime-Trace-Id"
	AuthorizationHeader   = "Authorization"
)

func CustomOutgoingHeaderMatcher(key string) (string, bool) {
	key = textproto.CanonicalMIMEHeaderKey(key)
	switch key {
	case headerContentType:
		return "", false
	case headerAuth:
		return key, true
	default:
		return fmt.Sprintf("%s%s", runtime.MetadataHeaderPrefix, key), true
	}
}

func CustomIncomingHeaderMatcher(key string) (string, bool) {
	if k, ok := runtime.DefaultHeaderMatcher(key); ok {
		return k, ok
	}

	key = textproto.CanonicalMIMEHeaderKey(key)
	if strings.HasPrefix(key, ForwardedHeaderPrefix) || lo.Contains([]string{
		TraceIDHeader,
		AuthorizationHeader,
	}, key) {
		return key, true
	}

	return runtime.MetadataPrefix + key, true
}
