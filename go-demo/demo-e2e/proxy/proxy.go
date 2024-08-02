package main

import (
	"bufio"
	"crypto/tls"
	"io"
	"log"
	"net"
	"net/http"
	"net/url"
	"os"
	"strings"
)

type ProxyHttpServer struct {
	Verbose     bool
	Logger      Logger
	httpClient  *http.Client
	reqHandlers []ReqHandler
}

func NewProxyHttpServer(opts ...ProxyHttpServerOption) *ProxyHttpServer {
	s := &ProxyHttpServer{
		Verbose: true,
		Logger:  log.New(os.Stderr, "", log.LstdFlags),
	}

	for _, o := range opts {
		o(s)
	}

	if s.httpClient == nil {
		s.httpClient = http.DefaultClient
	}

	return s
}

func copyHeaders(dst, src http.Header, keepDestHeaders bool) {
	if !keepDestHeaders {
		for k := range dst {
			dst.Del(k)
		}
	}

	for k, vs := range src {
		for _, v := range vs {
			dst.Add(k, v)
		}
	}
}

func (proxy *ProxyHttpServer) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	ctx := &ProxyCtx{Proxy: proxy}

	req, resp := proxy.preHandleRequest(ctx, r)
	if resp != nil {
		copyHeaders(w.Header(), resp.Header, true)
		w.WriteHeader(resp.StatusCode)

		nr, err := io.Copy(w, resp.Body)
		if err := resp.Body.Close(); err != nil {
			ctx.Warnf("Can't close response body %v", err)
		}

		ctx.Logf("Copied %v bytes to client error=%v", nr, err)

		return
	}

	if isWebSocketRequest(req) {
		proxy.serveWebsocket(ctx, w, r)
		return
	}

	proxy.serveSimpleHttp(ctx, w, r)
}

func headerContains(header http.Header, name string, value string) bool {
	for _, v := range header[name] {
		for _, s := range strings.Split(v, ",") {
			if strings.EqualFold(value, strings.TrimSpace(s)) {
				return true
			}
		}
	}
	return false
}

func isWebSocketRequest(r *http.Request) bool {
	return headerContains(r.Header, "Connection", "upgrade") &&
		headerContains(r.Header, "Upgrade", "websocket")
}

func (proxy *ProxyHttpServer) serveSimpleHttp(ctx *ProxyCtx, w http.ResponseWriter, req *http.Request) {
	resp, err := proxy.httpClient.Do(req)
	if err != nil {
		ctx.Warnf("failed to  make a request to %s", req.URL.String())
		w.Write([]byte(err.Error()))
		w.WriteHeader(http.StatusBadGateway)
		return
	}

	defer resp.Body.Close()

	nr, err := io.Copy(w, resp.Body)
	if err != nil {
		ctx.Warnf("copy response body to client writer, err: %v", err)
	}

	ctx.Logf("copy %d bytes from response body to client response writer", nr)

	copyHeaders(w.Header(), resp.Header, true)
}

func (proxy *ProxyHttpServer) serveWebsocketTLS(ctx *ProxyCtx, w http.ResponseWriter, req *http.Request, tlsConfig *tls.Config, clientConn *tls.Conn) {
	targetURL := url.URL{Scheme: "wss", Host: req.URL.Host, Path: req.URL.Path}

	// Connect to upstream
	targetConn, err := tls.Dial("tcp", targetURL.Host, tlsConfig)
	if err != nil {
		ctx.Warnf("Error dialing target site: %v", err)
		return
	}
	defer targetConn.Close()

	// Perform handshake
	if err := proxy.websocketHandshake(ctx, req, targetConn, clientConn); err != nil {
		ctx.Warnf("Websocket handshake error: %v", err)
		return
	}

	// Proxy wss connection
	proxy.proxyWebsocket(ctx, targetConn, clientConn)
}

// TODO: use it in a simple way
func (proxy *ProxyHttpServer) connectDial(ctx *ProxyCtx, network, addr string) (net.Conn, error) {
	return net.Dial(network, addr)
}

func (proxy *ProxyHttpServer) serveWebsocket(ctx *ProxyCtx, w http.ResponseWriter, req *http.Request) {
	ctx.Logf("websocket => host: %s, path: %s", req.URL.Host, req.URL.Path)

	targetURL := url.URL{Scheme: "ws", Host: req.URL.Host, Path: req.URL.Path}

	targetConn, err := proxy.connectDial(ctx, "tcp", targetURL.Host)
	if err != nil {
		ctx.Warnf("Error dialing target site: %v", err)
		return
	}
	defer targetConn.Close()

	// Connect to Client
	hj, ok := w.(http.Hijacker)
	if !ok {
		panic("httpserver does not support hijacking")
	}
	clientConn, _, err := hj.Hijack()
	if err != nil {
		ctx.Warnf("Hijack error: %v", err)
		return
	}

	// Perform handshake
	if err := proxy.websocketHandshake(ctx, req, targetConn, clientConn); err != nil {
		ctx.Warnf("Websocket handshake error: %v", err)
		return
	}

	// Proxy ws connection
	proxy.proxyWebsocket(ctx, targetConn, clientConn)
}

func (proxy *ProxyHttpServer) websocketHandshake(ctx *ProxyCtx, req *http.Request, targetSiteConn io.ReadWriter, clientConn io.ReadWriter) error {
	// write handshake request to target
	err := req.Write(targetSiteConn)
	if err != nil {
		ctx.Warnf("Error writing upgrade request: %v", err)
		return err
	}

	targetTLSReader := bufio.NewReader(targetSiteConn)

	// Read handshake response from target
	resp, err := http.ReadResponse(targetTLSReader, req)
	if err != nil {
		ctx.Warnf("Error reading handhsake response  %v", err)
		return err
	}

	// Run response through handlers
	// resp = proxy.filterResponse(resp, ctx)

	// Proxy handshake back to client
	err = resp.Write(clientConn)
	if err != nil {
		ctx.Warnf("Error writing handshake response: %v", err)
		return err
	}
	return nil
}

func (proxy *ProxyHttpServer) proxyWebsocket(ctx *ProxyCtx, dest io.ReadWriter, source io.ReadWriter) {
	errChan := make(chan error, 2)
	cp := func(dst io.Writer, src io.Reader) {
		_, err := io.Copy(dst, src)
		// TODO:
		ctx.Warnf("Websocket error: %v", err)
		errChan <- err
	}

	// Start proxying websocket data
	go cp(dest, source)
	go cp(source, dest)
	<-errChan
}

func (proxy *ProxyHttpServer) preHandleRequest(ctx *ProxyCtx, r *http.Request) (req *http.Request, resp *http.Response) {
	req = r
	for _, h := range proxy.reqHandlers {
		req, resp = h.Handle(r, ctx)
		// non-nil resp means the handler decided to skip sending the request
		// and return canned response instead.
		if resp != nil {
			break
		}
	}
	return
}
