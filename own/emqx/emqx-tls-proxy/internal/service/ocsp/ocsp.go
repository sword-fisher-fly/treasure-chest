package ocsp

import (
	"bytes"
	"context"
	"crypto"
	"crypto/x509"
	"errors"
	"io/ioutil"
	"net/http"
	"net/url"
	"time"

	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/lib/config"
	stdocsp "golang.org/x/crypto/ocsp"
)

const (
	defaultOCSPTimeout = 3 // unit: 3
)

var reasonMap = map[int]string{
	stdocsp.Good:    "good",
	stdocsp.Revoked: "revoked",
	stdocsp.Unknown: "unknown",
}

var (
	ErrCertificateRevoked                = errors.New("the certificate has been revoked")
	ErrCertificateUnknown                = errors.New("the certificate status is unknown")
	ErrUnsupportedCertificateChainLength = errors.New("the certificate chain's length must be more than 1")
)

// nolint
type OCSPCfsslClient struct {
	addr    string
	timeout time.Duration
	logger  cmlog.Logger
}

func NewOCSPCfsslClient(ctx context.Context, cfg *config.OCSPConfig) *OCSPCfsslClient {
	logger := cmlog.Extract(ctx)

	if cfg.Timeout == 0 {
		cfg.Timeout = defaultOCSPTimeout
	}

	return &OCSPCfsslClient{cfg.Addr, time.Duration(cfg.Timeout) * time.Second, logger}
}

func (oc *OCSPCfsslClient) QueryOCSPServer(cert, issuerCert *x509.Certificate) (*stdocsp.Response, error) {
	opts := &stdocsp.RequestOptions{Hash: crypto.SHA1}

	buffer, err := stdocsp.CreateRequest(cert, issuerCert, opts)
	if err != nil {
		return nil, err
	}

	ctx, cancel := context.WithTimeout(context.Background(), oc.timeout)
	defer cancel()

	httpRequest, err := http.NewRequestWithContext(ctx, http.MethodPost, oc.addr, bytes.NewBuffer(buffer))
	if err != nil {
		return nil, err
	}

	ocspURL, err := url.Parse(oc.addr)
	if err != nil {
		return nil, err
	}

	httpRequest.Header.Add("Content-Type", "application/ocsp-request")
	httpRequest.Header.Add("Accept", "application/ocsp-response")
	httpRequest.Header.Add("Host", ocspURL.Host)

	httpResponse, err := new(http.Client).Do(httpRequest)
	if err != nil {
		return nil, err
	}

	defer httpResponse.Body.Close()

	output, err := ioutil.ReadAll(httpResponse.Body)
	if err != nil {
		return nil, err
	}

	ocspResponse, err := stdocsp.ParseResponseForCert(output, cert, issuerCert)

	return ocspResponse, err
}

func (oc *OCSPCfsslClient) VerifyCert(rawCerts [][]byte, verifiedChains [][]*x509.Certificate) error {
	oc.logger.Debugf("len(rawCerts)=%d, len(verifiedChains)=%d", len(rawCerts), len(verifiedChains))

	if len(verifiedChains) == 0 || len(verifiedChains[0]) < 2 {
		return ErrUnsupportedCertificateChainLength
	}

	cert, issuerCert := verifiedChains[0][0], verifiedChains[0][1]

	ocspResp, err := oc.QueryOCSPServer(cert, issuerCert)
	if err != nil {
		oc.logger.Errorf("QueryOCSP err: %v", err)
		return err
	}

	oc.logger.Infof("certificate is %s, serial number: %s", reasonMap[ocspResp.Status], ocspResp.SerialNumber.String())

	switch ocspResp.Status {
	case stdocsp.Good:
	case stdocsp.Revoked:
		return ErrCertificateRevoked
	case stdocsp.Unknown:
		return ErrCertificateRevoked
	}

	return nil
}
