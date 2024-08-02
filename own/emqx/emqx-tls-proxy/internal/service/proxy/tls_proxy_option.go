package proxy

import (
	"context"
	"crypto/tls"
	"crypto/x509"
	"fmt"
	"io/ioutil"
	"time"

	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/lib/config"
	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/service/ocsp"
)

type Option func(*TLSProxy)

func WithListenPort(port int) Option {
	return func(t *TLSProxy) {
		t.addr = fmt.Sprintf(":%d", port)
	}
}

func WithEMQXConfig(cfg *config.EMQXConfig) Option {
	return func(t *TLSProxy) {
		t.emqxAddr = cfg.Addr
		t.emqxDialTimout = time.Duration(cfg.Timeout) * time.Second
	}
}

func WithEMQXDialTimeout(timeout time.Duration) Option {
	return func(t *TLSProxy) {
		t.emqxDialTimout = timeout
	}
}

func WithOCSPClient(ctx context.Context, cfg *config.OCSPConfig) Option {
	logger := cmlog.Extract(ctx)

	return func(t *TLSProxy) {
		if !cfg.Enabled {
			return
		}

		oc := ocsp.NewOCSPCfsslClient(ctx, cfg)

		t.ocspClient = oc
		if t.tlsCfg != nil {
			logger.Infof("set ocsp verify guard")

			t.tlsCfg.VerifyPeerCertificate = t.ocspClient.VerifyCert
		}
	}
}

func WithTLSConfig(cfg *config.TLSConfig) Option {
	serverCert, err := tls.LoadX509KeyPair(cfg.CertFile, cfg.KeyFile)
	if err != nil {
		panic("failed to load cert and key file of the server")
	}

	return func(t *TLSProxy) {
		// #nosec G402
		t.tlsCfg = &tls.Config{
			Certificates: []tls.Certificate{serverCert},
			//MinVersion:   tls.VersionTLS12,
		}

		if cfg.VerifyPeer {
			caPEM, err := ioutil.ReadFile(cfg.CAFile)
			if err != nil {
				panic("failed to read ca file")
			}

			caCerts := x509.NewCertPool()
			if ok := caCerts.AppendCertsFromPEM(caPEM); !ok {
				panic("failed to add ca to cert pool")
			}

			t.tlsCfg.ClientAuth = tls.RequireAndVerifyClientCert
			t.tlsCfg.ClientCAs = caCerts
			t.tlsCfg.CipherSuites = GetSafeCipherSuites()
			t.verifyPeer = true
		}
	}
}

func GetSafeCipherSuites() (ret []uint16) {
	suites := tls.CipherSuites()
	for _, suite := range suites {
		ret = append(ret, suite.ID)
	}

	return
}
