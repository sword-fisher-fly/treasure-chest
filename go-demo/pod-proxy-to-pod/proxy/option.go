package main

import (
	"net/http"
)

type ProxyHttpServerOption func(*ProxyHttpServer)

func WithVerbose(v bool) ProxyHttpServerOption {
	return func(p *ProxyHttpServer) {
		p.Verbose = v
	}
}

func WithHttpClient(c *http.Client) ProxyHttpServerOption {
	return func(p *ProxyHttpServer) {
		p.httpClient = c
	}
}

func WithReqHandlers(hs ...ReqHandler) ProxyHttpServerOption {
	return func(p *ProxyHttpServer) {
		p.reqHandlers = append(p.reqHandlers, hs...)
	}
}
