package osg

import (
	"context"
	"crypto/hmac"
	"crypto/sha1" //nolint:gosec
	"encoding/base64"
	"fmt"
	"strings"
	"time"

	"github.com/cenkalti/backoff/v4"
	"github.com/pingcap/errors"
	"google.golang.org/grpc/metadata"
)

const (
	signFmt = "%s\n\n\n%d\n/%s/%s"
)

func signObject(method, bucket, objName string, epoch int64, sk string) string {
	toSign := fmt.Sprintf(signFmt, method, epoch, bucket, objName)

	mac := hmac.New(sha1.New, []byte(sk))
	mac.Write([]byte(toSign))
	bytesSigned := mac.Sum(nil)
	based64Signed := base64.StdEncoding.EncodeToString(bytesSigned)

	return based64Signed
}

func checkSign(signature, method, bucketName, objectName string, expired time.Time, secretKey string) error {
	// 检查是否过期
	if time.Now().After(expired) {
		return errors.New("request is expired")
	}

	signRst := signObject(method, bucketName, objectName, expired.Unix(), secretKey)
	if signRst != signature {
		return errors.New("invalid signature")
	}

	return nil
}

func handleRPCErr(err error) error {
	// if err is fatal, do not need to retry
	if isFatalError(err) {
		return backoff.Permanent(err)
	}

	return errors.Annotate(err, "OSG failed")
}

func isFatalError(err error) bool {
	for _, e := range []string{PoolOverflowSnippet, InternalErrSnippet} {
		if strings.Contains(strings.ToLower(err.Error()), strings.ToLower(e)) {
			return true
		}
	}

	return false
}

func stitchBuckNameKey(bucketName, key string) string {
	return bucketName + "/" + key
}

func createContextWithNs(ctx context.Context, ns string) context.Context {
	if ns == "" {
		return ctx
	}
	// key约定: http://gitlab.sz.sensetime.com/viper/engine-public-apis#%E5%90%8D%E5%AD%97%E7%A9%BA%E9%97%B4%E6%94%AF%E6%8C%81%E8%A7%84%E8%8C%83
	pairs := metadata.Pairs("X-Ns-ID", ns)

	return metadata.NewOutgoingContext(ctx, pairs)
}

func defaultBackoffConfig() *backoff.ExponentialBackOff {
	bo := backoff.NewExponentialBackOff()
	bo.MaxInterval = UploadObjectCallTimeout
	bo.MaxElapsedTime = UploadObjectTimeout
	bo.Reset()

	return bo
}
