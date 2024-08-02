package service

import (
	"archive/tar"
	"compress/gzip"
	"context"
	"errors"
	"fmt"
	"io"
	"os"
	"path/filepath"
	"strconv"
	"strings"
	"time"

	"github.com/cenkalti/backoff"
	"gitlab.senseauto.com/beacon/app/mining-service/internal/lib/constant"
)

func buildRetryer(ctx context.Context, config *RetryConfig) backoff.BackOff {
	if !config.Enabled {
		return backoff.WithMaxRetries(&backoff.ZeroBackOff{}, 1)
	}

	baseInterval := time.Duration(config.Interval) * time.Second
	maxTries := uint64(config.Times)

	switch strings.ToLower(config.Strategy) {
	case "constant":
		return backoff.WithMaxRetries(
			backoff.NewConstantBackOff(baseInterval),
			maxTries,
		)
	case "exponential":
		retryer := backoff.NewExponentialBackOff()

		retryer.MaxInterval = baseInterval
		retryer.MaxElapsedTime = baseInterval * time.Duration(maxTries)

		return backoff.WithMaxRetries(retryer, maxTries)
	default:
		return backoff.WithMaxRetries(&backoff.ZeroBackOff{}, 1)
	}
}

func wrapError(msg []byte) error {
	if len(msg) > constant.MaxPipelineErrMessageLength {
		msg = msg[len(msg)-constant.MaxPipelineErrMessageLength:]
	}

	return errors.New(string(msg))
}

func timeConsumed(d time.Time) string {
	eclapsed := time.Since(d)

	if eclapsed/time.Second > 0 {
		return strconv.Itoa(int(eclapsed/time.Second)) + "s"
	}

	if eclapsed/time.Millisecond > 0 {
		return strconv.Itoa(int(eclapsed/time.Millisecond)) + "ms"
	}

	if eclapsed/time.Microsecond > 0 {
		return strconv.Itoa(int(eclapsed/time.Microsecond)) + "us"
	}

	return strconv.Itoa(int(eclapsed)) + "ns"
}

func isExistFile(file string) bool {
	_, err := os.Stat(file)
	return err == nil
}

// Reference: https://security.snyk.io/research/zip-slip-vulnerability
func sanitizeArchivePath(d, t string) (v string, err error) {
	v = filepath.Join(d, t)
	if strings.HasPrefix(v, filepath.Clean(d)) {
		return v, nil
	}

	return "", fmt.Errorf("%s: %s", "content filepath is tainted", t)
}

func tarGzUnzip(zipFile string, destDir string) error {
	fr, err := os.Open(zipFile)
	if err != nil {
		return err
	}

	defer fr.Close()

	if _, err := os.Stat(destDir); os.IsNotExist(err) {
		if err := os.MkdirAll(destDir, os.ModePerm); err != nil {
			return err
		}
	}

	gr, err := gzip.NewReader(fr)
	if err != nil {
		return err
	}
	defer gr.Close()

	tr := tar.NewReader(gr)
LOOP:
	for {
		h, err := tr.Next()
		if err == io.EOF {
			break LOOP
		}

		if err != nil {
			return err
		}

		tarFilePath, err := sanitizeArchivePath(destDir, h.Name)
		if err != nil {
			return err
		}

		if h.FileInfo().IsDir() {
			err = os.MkdirAll(tarFilePath, os.ModePerm)
			if err != nil {
				return err
			}

			continue
		}

		fw, err := os.OpenFile(tarFilePath, os.O_CREATE|os.O_WRONLY, h.FileInfo().Mode())
		if err != nil {
			return err
		}
		defer fw.Close()

		//nolint:gosec
		_, err = io.Copy(fw, tr)
		if err != nil {
			return err
		}
	}

	return nil
}
