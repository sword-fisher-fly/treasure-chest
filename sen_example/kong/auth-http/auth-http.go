package main

import (
	"fmt"
	"net/http"
	"net/http/httputil"
	"time"
)

const (
	AuthorizationHeader = "Authorization"
)

func authHandler(w http.ResponseWriter, r *http.Request) {
	dumpReq, err := httputil.DumpRequest(r, true)
	if err != nil {
		w.WriteHeader(500)
		w.Write([]byte("dump request failed\n"))
		return
	}
	now := time.Now()
	fmt.Printf("Time: %s, Received request: \n%s\n", now, string(dumpReq))

	if authHeader := r.Header.Get(AuthorizationHeader); authHeader == "" {
		w.WriteHeader(401)
		w.Write([]byte("Unauthorized\n"))
		return
	}

	// now := time.Now()
	// fmt.Printf("Time: %s, Received request: \n%s\n", now, string(dumpReq))
	w.WriteHeader(200)
	fmt.Fprintf(w, "Time: %s, Return request: \n%s\n", now, string(dumpReq))
}

func main() {
	http.HandleFunc("/v1/auth", authHandler)

	_ = http.ListenAndServe(":8081", nil)
}
