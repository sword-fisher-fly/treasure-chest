package auth

import (
	"context"
	"errors"
	"fmt"
	"regexp"
	"strings"
	"time"

	"github.com/lestrrat-go/jwx/jwa"
	"github.com/lestrrat-go/jwx/jwt"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"google.golang.org/grpc"
	"google.golang.org/grpc/metadata"
)

const (
	payloadKey = "payload"
)

// 私钥和公钥的缓存，避免每次都要去重新读取
var keys = map[string]interface{}{}

type Payload struct {
	SessionID uint64
	LoginID   uint64
	Platform  int32
}

func init() {
	jwt.RegisterCustomField(payloadKey, Payload{})
}

type GenerateJWTConfig struct {
	SessionID      uint64
	Platform       int32
	LoginID        uint64
	Duration       time.Duration
	PrivateKeyPath string
}

func SetAuthHeader(ctx context.Context, cfg GenerateJWTConfig) error {
	logger := cmlog.Extract(ctx)

	token, err := GenerateJWT(cfg)
	if err != nil {
		return cmerror.FailedGenJWT.WithMessage(err.Error())
	}

	logger.Debug("generate jwt successfully")

	if err := grpc.SetHeader(ctx,
		metadata.Pairs(cmconstant.AuthorizationHeader, bearer(token)),
	); err != nil {
		return cmerror.InternalServerError.WithMessage(err.Error())
	}

	logger.Debug("set authorization header")

	return nil
}

func GenerateJWT(cfg GenerateJWTConfig) (string, error) {
	t := jwt.New()
	_ = t.Set(jwt.IssuerKey, "Sensetime")
	_ = t.Set(jwt.ExpirationKey, time.Now().Add(cfg.Duration).UTC())
	_ = t.Set(payloadKey, Payload{
		SessionID: cfg.SessionID,
		LoginID:   cfg.LoginID,
		Platform:  cfg.Platform,
	})

	key, ok := keys[cfg.PrivateKeyPath]
	if !ok {
		var err error

		key, err = LoadPrivateKey(cfg.PrivateKeyPath)
		if err != nil {
			return "", err
		}

		keys[cfg.PrivateKeyPath] = key
	}

	signed, err := jwt.Sign(t, jwa.RS256, key)
	if err != nil {
		return "", err
	}

	return string(signed), nil
}

type ParseJWTConfig struct {
	// SignedToken JWT字符串，不带Bearer
	// ExtractAuthHeader调用时这个参数不用填写，ParseJWT调用的时候才需要填写
	// SkipValidate参数表示是否需要跳过验证jwt token，为了能够成功解析已过期的token，增加了SkipValidate参数
	SignedToken   string
	PublicKeyPath string
	SkipValidate  bool
	SkipVerify    bool
}

func ParseJWT(cfg ParseJWTConfig) (*Payload, error) {
	var err error

	key, ok := keys[cfg.PublicKeyPath]
	if !ok {
		key, err = LoadPublicKey(cfg.PublicKeyPath)
		if err != nil {
			return nil, err
		}

		keys[cfg.PublicKeyPath] = key
	}

	opts := []jwt.ParseOption{}

	if !cfg.SkipValidate {
		opts = append(opts, jwt.WithValidate(true))
	}

	if !cfg.SkipVerify {
		opts = append(opts, jwt.WithVerify(jwa.RS256, key))
	}

	t, err := jwt.Parse([]byte(cfg.SignedToken), opts...)
	if err != nil {
		return nil, err
	}

	field, ok := t.Get(payloadKey)
	if !ok {
		return nil, errors.New("failed to get payload")
	}

	payload, ok := field.(Payload)
	if !ok {
		return nil, errors.New("failed to convert payload")
	}

	return &payload, nil
}

func bearer(token string) string {
	return fmt.Sprintf("Bearer %v", token)
}

func unbearer(token string) string {
	// Should be a bearer token
	if len(token) > 6 && strings.ToUpper(token[0:7]) == "BEARER " {
		return token[7:]
	}

	return token
}

func split(s, regxSep string) []string {
	array := regexp.MustCompile(regxSep).Split(s, -1)
	return array
}

func stripEmpty(s []string) []string {
	var r []string

	for _, str := range s {
		trim := strings.TrimSpace(str)
		if trim != "" {
			r = append(r, trim)
		}
	}

	return r
}
