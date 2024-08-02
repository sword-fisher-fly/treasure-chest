package proxy

import (
	"context"
	"crypto/tls"
	"errors"
	"io"
	"net"
	"time"

	"github.com/eclipse/paho.mqtt.golang/packets"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/service/mqtt"
	"gitlab.senseauto.com/beacon/app/emqx-tls-proxy/internal/service/ocsp"
)

const (
	defaultEMQXDialTimout = 3 * time.Second
)

var (
	ErrUnsupportedControlPacket = errors.New("unsupported control packet messge type")
)

type TLSProxy struct {
	addr           string
	emqxAddr       string
	emqxDialTimout time.Duration
	tlsCfg         *tls.Config
	verifyPeer     bool
	ocspClient     *ocsp.OCSPCfsslClient
	logger         cmlog.Logger
}

func NewTLSProxy(ctx context.Context, opts ...Option) *TLSProxy {
	logger := cmlog.Extract(ctx)

	s := &TLSProxy{logger: logger}
	for _, opt := range opts {
		opt(s)
	}

	if s.emqxDialTimout == 0 {
		s.emqxDialTimout = defaultEMQXDialTimout
	}

	return s
}

func (t *TLSProxy) Serve() error {
	l, err := tls.Listen("tcp", t.addr, t.tlsCfg)
	if err != nil {
		return err
	}
	defer l.Close()

	t.logger.Info("TLS proxy starting...")

	for {
		conn, err := l.Accept()
		if err != nil {
			continue
		}

		go t.transferEMQXMessage(conn)
	}
}

func (t *TLSProxy) transferEMQXMessage(conn net.Conn) {
	defer func() {
		t.logger.Infof("Client: (%s) <=> EMQX: (%s) connection closed", conn.RemoteAddr(), t.addr)
		conn.Close()
	}()

	tlsConn := conn.(*tls.Conn)

	emqxConn, err := net.DialTimeout("tcp", t.emqxAddr, t.emqxDialTimout)
	if err != nil {
		t.logger.Errorf("dial emqx server failed, err: %v", err)
		return
	}

	defer emqxConn.Close()

	closer := make(chan struct{}, 2)

	// From client --> emqx
	if !t.isMutalTLSVerify() {
		t.logger.Infof("single way to verify certificate, remote client: %s", conn.RemoteAddr())

		go t.directTransfer(emqxConn, conn, closer)
	} else {
		t.logger.Infof("mutual way to verify certificates, remote client: %s", conn.RemoteAddr())

		if err := tlsConn.Handshake(); err != nil {
			t.logger.Errorf("failed to tls handshake, err: %v", err)
			return
		}

		connState := tlsConn.ConnectionState()

		var commonName string
		if len(connState.PeerCertificates) > 0 {
			commonName = connState.PeerCertificates[0].Subject.CommonName
		}

		t.logger.Infof("mutual way to verify certificates, common name: %s", commonName)

		go func(dst io.Writer, src io.Reader) {
			defer func() {
				closer <- struct{}{}
			}()

			for {
				header, err := mqtt.ReadPacketHeader(src)
				if err != nil {
					t.logger.Errorf("failed to read package header, err: %v", err)
					return
				}

				t.logger.Infof("message type: %s, remaining size: %d", packets.PacketNames[header.MessageType], header.RemainingLength)

				if header.IsConnectMessage() {
					cp := &mqtt.Connect{Header: *header}
					if err := cp.Unpack(src); err != nil {
						t.logger.Errorf("failed to unpack CONNECT message, err: %v", err)
						return
					}

					if !cp.CanAccept() {
						t.logger.Errorf("illegal CONNECT message, %#v", *cp)
						return
					}

					cp.UsernameFlag = true
					cp.Username = commonName

					if _, err := cp.WriteTo(dst); err != nil {
						t.logger.Errorf("failed to re-write CONNECT message body, err: %v", err)
						return
					}
				} else {
					if err := header.WriteTo(dst); err != nil {
						t.logger.Errorf("failed to re-write NON-CONNECT message header, err: %v", err)
						return
					}

					written, err := io.CopyN(dst, src, int64(header.RemainingLength))
					if err != nil || written != int64(header.RemainingLength) {
						t.logger.Errorf("failed to re-write NON-CONNECT message body, err: %v", err)
						return
					}
				}
			}
		}(emqxConn, conn)
	}

	// To emqx --> client
	go t.directTransfer(conn, emqxConn, closer)

	<-closer
}

func (t *TLSProxy) isMutalTLSVerify() bool {
	return t.verifyPeer
}

func (t *TLSProxy) directTransfer(dst io.Writer, src io.Reader, close chan struct{}) {
	defer func() {
		close <- struct{}{}
	}()

	if _, err := io.Copy(dst, src); err != nil {
		t.logger.Errorf("copy data failed, err: %v", err)
		return
	}
}
