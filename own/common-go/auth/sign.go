package auth

import (
	"context"
	"crypto"
	"crypto/rand"
	"crypto/rsa"
	"crypto/sha256"
	"encoding/base64"
	"fmt"
	"time"

	"github.com/pkg/errors"
	"gitlab.senseauto.com/beacon/app/common-go/client"
	"gitlab.senseauto.com/beacon/app/common-go/log"
)

type Signature struct {
	privateKey *rsa.PrivateKey
	publicKey  *rsa.PublicKey
}

func NewSignature() *Signature {
	return &Signature{}
}

func (s *Signature) SetPrivateKeyByFile(filePath string) error {
	privateKey, err := LoadPrivateKey(filePath)
	if err != nil {
		return err
	}

	s.privateKey = privateKey

	return nil
}

func (s *Signature) SetPublicKeyByFile(filePath string) error {
	publicKey, err := LoadPublicKey(filePath)
	if err != nil {
		return err
	}

	s.publicKey = publicKey

	return nil
}

func (s *Signature) Sign(payload []byte) (string, error) {
	h := sha256.New()
	if _, err := h.Write(payload); err != nil {
		return "", errors.Wrap(err, "failed to write payload using SignPKCS1v15")
	}

	sign, err := rsa.SignPKCS1v15(rand.Reader, s.privateKey, crypto.SHA256, h.Sum(nil))

	if err != nil {
		return "", err
	}

	return base64.RawURLEncoding.EncodeToString(sign), nil
}

func (s *Signature) Verify(payload []byte, signature string) error {
	sign, err := base64.RawURLEncoding.DecodeString(signature)
	if err != nil {
		return err
	}

	h := sha256.New()
	if _, err := h.Write(payload); err != nil {
		return errors.Wrap(err, "failed to write payload using PKCS1v15")
	}

	return rsa.VerifyPKCS1v15(s.publicKey, crypto.SHA256, h.Sum(nil), sign)
}

func CheckReplyAttack(ctx context.Context, timestamp int64, nonce string) error {
	logger := log.Extract(ctx)
	// 如果时间超过2小时，则不再接受这次请求
	send := time.Unix(0, timestamp*1000*1000)

	duration, err := time.ParseDuration("2h")
	if err != nil {
		return err
	}

	expire := send.Add(duration)
	if expire.Before(time.Now()) {
		return errors.Errorf("Timestamp is expired")
	}

	exist, err := checkNonce(ctx, nonce, duration)
	if err != nil {
		// 如果查询nonce出错，则只是记录
		logger.Error(err)
	}

	if exist {
		return errors.Errorf("Nonce has been used")
	}

	return nil
}

func checkNonce(ctx context.Context, nonce string, duration time.Duration) (bool, error) {
	key := fmt.Sprintf("verify-sign:nonce:%v", nonce)
	// 先将key设置为0，并且不会重复设置
	boolCmd := client.Redis.Client.SetNX(ctx, key, 0, duration)
	if boolCmd.Err() != nil {
		return false, boolCmd.Err()
	}

	// 然后+1
	intCmd := client.Redis.Client.Incr(ctx, key)
	if intCmd.Err() != nil {
		return false, intCmd.Err()
	}

	// 如果值为1，则说明第一次添加，如果超过1则表明曾经使用过了
	return intCmd.Val() > 1, nil
}
