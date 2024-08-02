package main

import (
	"fmt"
	"log"
	"net/http"
	"os"
	"strings"
)

const (
	listenPort = ":8080"
)

var (
	backendServiceNamespace  string
	backendServiceNamePrefix string
	backendServicePort       string
)

func init() {
	backendServiceNamespace = os.Getenv("PROXY_NAMESPACE")
	backendServiceNamePrefix = os.Getenv("PROXY_SERVICE_PREFIX")
	backendServicePort = os.Getenv("PROXY_SERVICE_PORT")
}

// example: /sim-engine-service/1/step
// custemReqHandler is used to modify the server request received from the client.
// If the url path format is valid, then it will route the network traffic to the real backend service.
func custemReqHandler(req *http.Request, ctx *ProxyCtx) (*http.Request, *http.Response) {
	var (
		targetServicePort = "8080"
		serviceNamePrefix = "service-engine-"
		serviceNamespace  = "app"
	)

	if backendServiceNamePrefix != "" {
		serviceNamePrefix = backendServiceNamePrefix
	}

	if backendServiceNamespace != "" {
		serviceNamespace = backendServiceNamespace
	}

	if backendServicePort != "" {
		targetServicePort = backendServicePort
	}

	fields := strings.SplitN(req.URL.Path, "/", 4)
	if len(fields) != 4 {
		return nil, NewResponse(req, ContentTypeText, http.StatusBadRequest, "invalid request url")
	}

	reqHost := serviceNamePrefix + fields[2] + "." + serviceNamespace

	req.RequestURI = ""
	req.URL.Host = fmt.Sprintf("%s:%s", reqHost, targetServicePort)
	req.URL.Path = "/" + fields[3]

	ctx.Warnf("custem req handler => backend service name: %s, path: %s", reqHost, req.URL.Path)

	req.URL.Scheme = "http"

	return req, nil
}

// EXPERIMENTAL: only used for develop and test on local environment
func customLocalReqHandler(req *http.Request, ctx *ProxyCtx) (*http.Request, *http.Response) {
	const (
		targetServicePort = "1234"
		defaultLocalhost  = "127.0.0.1"
	)

	fields := strings.SplitN(req.URL.Path, "/", 4)
	if len(fields) != 4 {
		return nil, NewResponse(req, ContentTypeText, http.StatusBadRequest, "illegal request url")
	}

	req.RequestURI = ""
	req.URL.Host = fmt.Sprintf("%s:%s", defaultLocalhost, targetServicePort)
	req.URL.Path = "/" + fields[3] // /step

	req.URL.Scheme = "http"
	return req, nil
}

func main() {
	proxy := NewProxyHttpServer(
		WithReqHandlers(FuncReqHandler(custemReqHandler)),
		// WithReqHandlers(FuncReqHandler(customLocalReqHandler)),
		WithVerbose(true),
	)

	proxy.Logger.Printf("start proxy server on listening port %s", listenPort)

	log.Fatal(http.ListenAndServe(listenPort, proxy))
}
