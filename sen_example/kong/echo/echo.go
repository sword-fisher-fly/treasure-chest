package main

import (
	"fmt"
	"net"
	"net/http"
	"net/http/httputil"
	"regexp"
	"time"
)

func echoHandler(w http.ResponseWriter, r *http.Request) {
	dumpReq, err := httputil.DumpRequest(r, true)
	if err != nil {
		w.WriteHeader(500)
		w.Write([]byte("dump request failed\n"))
		return
	}

	now := time.Now()
	fmt.Printf("Time: %s, Received request: \n%s\n", now, string(dumpReq))
	w.WriteHeader(200)
	fmt.Fprintf(w, "Time: %s, Return request: \n%s\n", now, string(dumpReq))
}

func regexTemplateHandler(w http.ResponseWriter, r *http.Request) {
	dumpReq, err := httputil.DumpRequest(r, true)
	if err != nil {
		w.WriteHeader(500)
		w.Write([]byte("dump request failed\n"))
		return
	}

	fmt.Printf("Received request: \n%s\n", string(dumpReq))
	w.WriteHeader(200)
	fmt.Fprintf(w, "Return request: \n%s\n", string(dumpReq))
}

func route() http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		for _, route := range routePath {
			ok, err := regexp.Match(route.path, []byte(r.URL.Path))
			if err != nil {
				fmt.Println(err)
			}

			if ok {
				route.handler(w, r)
				return
			}
		}
		fmt.Println("==============")
		fmt.Printf("r.URL.Path: %s\n", r.URL.Path)
		fmt.Println("==============")
		w.WriteHeader(404)
		w.Write([]byte("Not found"))
	}
}

type routeInfo struct {
	path    string
	handler http.HandlerFunc
}

var routePath = []routeInfo{
	{path: "^/echo$", handler: echoHandler},
	{path: "^/v(\\d+){0,3}/rsu/cert/([0-9a-zA-Z]){6}/download$", handler: regexTemplateHandler},
}

func main() {
	// http.HandleFunc("/echo", echoHandler)

	// _ = http.ListenAndServe(":10888", nil)

	l, _ := net.Listen("tcp", ":10888")
	http.Serve(l, route())
}
