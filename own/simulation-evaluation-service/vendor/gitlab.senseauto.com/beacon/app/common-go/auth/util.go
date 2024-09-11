package auth

import (
	"crypto/rsa"
	"crypto/x509"
	"encoding/pem"
	"errors"
	"fmt"
	"io/ioutil"
	"os"
	"path/filepath"
)

func LoadPublicKey(fileName string) (*rsa.PublicKey, error) {
	file, err := os.OpenFile(filepath.Clean(fileName), os.O_RDONLY, 0600)
	if err != nil {
		return nil, err
	}

	bytes, err := ioutil.ReadAll(file)
	if err != nil {
		return nil, err
	}

	return LoadPublicKeyFromPEM(bytes)
}

func LoadPrivateKey(fileName string) (*rsa.PrivateKey, error) {
	file, err := os.OpenFile(filepath.Clean(fileName), os.O_RDONLY, 0600)
	if err != nil {
		return nil, err
	}

	bytes, err := ioutil.ReadAll(file)
	if err != nil {
		return nil, err
	}

	return LoadPrivateKeyFromPEM(bytes)
}

func LoadPrivateKeyFromPEM(pemBytes []byte) (*rsa.PrivateKey, error) {
	block, rest := pem.Decode(pemBytes)
	if block == nil {
		return nil, fmt.Errorf("pem decode fail due to an invalid content:[%v]", string(rest))
	}

	switch block.Type {
	case "RSA PRIVATE KEY":
		return x509.ParsePKCS1PrivateKey(block.Bytes)
	case "PRIVATE KEY":
		key, err := x509.ParsePKCS8PrivateKey(block.Bytes)
		return key.(*rsa.PrivateKey), err
	default:
		return nil, errors.New("unsupported private key type")
	}
}

func LoadPublicKeyFromPEM(pemBytes []byte) (*rsa.PublicKey, error) {
	block, rest := pem.Decode(pemBytes)
	if block == nil {
		return nil, fmt.Errorf("pem decode fail due to an invalid content:[%v]", string(rest))
	}

	switch block.Type {
	case "PUBLIC KEY":
		key, err := x509.ParsePKIXPublicKey(block.Bytes)
		return key.(*rsa.PublicKey), err
	default:
		return nil, errors.New("unsupported public key type")
	}
}
