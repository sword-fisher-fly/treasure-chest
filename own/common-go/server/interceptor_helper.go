package server

import (
	"bytes"
	"context"
	"fmt"
	"os"
	"path/filepath"
	"runtime"

	"github.com/google/uuid"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
	"google.golang.org/grpc/metadata"
)

// ErrorObject 当从HTTP接口调用有错时，返回体中的结构
type ErrorObject struct {
	Code    int    `json:"code"`
	Message string `json:"message"`
}

func getTraceIDWithIncomingCtx(ctx context.Context) (string, context.Context) {
	if md, ok := metadata.FromIncomingContext(ctx); ok {
		if ids := md.Get(cmconstant.TraceIDHeader); len(ids) >= 1 {
			return ids[0], ctx
		}

		traceID := uuid.New().String()
		md.Append(cmconstant.TraceIDHeader, traceID)
		newCtx := metadata.NewIncomingContext(ctx, md)

		return traceID, newCtx
	}

	traceID := uuid.New().String()
	newCtx := metadata.NewIncomingContext(ctx, metadata.New(map[string]string{cmconstant.TraceIDHeader: traceID}))

	return traceID, newCtx
}

var (
	dunno     = []byte("???")
	centerDot = []byte("·")
	dot       = []byte(".")
	slash     = []byte("/")
	reset     = string([]byte{27, 91, 48, 109})
)

// stack returns a nicely formatted stack frame, skipping skip frames.
func stack(skip int) []byte {
	buf := new(bytes.Buffer) // the returned data

	// As we loop, we open files and read them. These variables record the currently
	// loaded file.
	var lines [][]byte

	var lastFile string

	for i := skip; ; i++ { // Skip the expected number of frames
		pc, file, line, ok := runtime.Caller(i)
		if !ok {
			break
		}

		// Print this much at least.  If we can't find the source, it won't show.
		fmt.Fprintf(buf, "%s:%d (0x%x)\n", file, line, pc)

		if file != lastFile {
			data, err := os.ReadFile(filepath.Clean(file))
			if err != nil {
				continue
			}

			lines = bytes.Split(data, []byte{'\n'})
			lastFile = file
		}

		fmt.Fprintf(buf, "\t%s: %s\n", function(pc), source(lines, line))
	}

	return buf.Bytes()
}

// source returns a space-trimmed slice of the n'th line.
func source(lines [][]byte, n int) []byte {
	n-- // in stack trace, lines are 1-indexed but our array is 0-indexed
	if n < 0 || n >= len(lines) {
		return dunno
	}

	return bytes.TrimSpace(lines[n])
}

// function returns, if possible, the name of the function containing the PC.
func function(pc uintptr) []byte {
	fn := runtime.FuncForPC(pc)
	if fn == nil {
		return dunno
	}

	// The name includes the path name to the package, which is unnecessary
	// since the file name is already included.  Plus, it has center dots.
	// That is, we see
	//	runtime/debug.*T·ptrmethod
	// and want
	//	*T.ptrmethod
	// Also the package path might contains dot (e.g. code.google.com/...),
	// so first eliminate the path prefix
	name := []byte(fn.Name())
	if lastslash := bytes.LastIndex(name, slash); lastslash >= 0 {
		name = name[lastslash+1:]
	}

	if period := bytes.Index(name, dot); period >= 0 {
		name = name[period+1:]
	}

	name = bytes.ReplaceAll(name, centerDot, dot)

	return name
}
