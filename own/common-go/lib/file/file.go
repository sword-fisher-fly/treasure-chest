package file

import (
	"context"
	"crypto/tls"
	"fmt"
	"io"
	"mime/multipart"
	"net/http"
	"net/url"
	"os"
	"path"
	"path/filepath"

	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

const (
	tokenHeader       = "Token"
	contentTypeHeader = "Content-Type"
	objParam          = "object_name"
	fileParam         = "attachment"
)

func UploadFileBySymphony(ctx context.Context, baseAddress, token, registryID, bucketName, objectName string, filePath string) error {
	logger := cmlog.Extract(ctx)
	logger.Infof("upload file [%s] to cloud with symphony [%s/%s]", filePath, bucketName, objectName)

	pr, pw := io.Pipe()
	m := multipart.NewWriter(pw)

	fileName := filepath.Base(filePath)

	go func() {
		defer pw.Close()
		defer m.Close()

		part, err := m.CreateFormFile(fileParam, fileName)
		if err != nil {
			logger.Error(err)
			return
		}

		file, err := os.Open(filePath)
		if err != nil {
			logger.Error(err)
			return
		}

		defer file.Close()

		if _, err = io.Copy(part, file); err != nil {
			logger.Error(err)
			return
		}
	}()

	urlBase, err := url.Parse(baseAddress)
	if err != nil {
		return err
	}

	urlPath := fmt.Sprintf("/v1/registries/%s/buckets/%s/files", registryID, bucketName)
	urlBase.Path = path.Join(urlBase.Path, urlPath)

	req, err := http.NewRequestWithContext(ctx, "POST", urlBase.String(), pr)
	if err != nil {
		return err
	}

	query := req.URL.Query()
	query.Add(objParam, objectName)
	req.URL.RawQuery = query.Encode()

	req.Header.Set(contentTypeHeader, m.FormDataContentType())
	req.Header.Set(tokenHeader, token)

	insecureSkipVerify := getInsecureSkipVerify(ctx)
	tr := http.DefaultTransport.(*http.Transport).Clone()
	tr.TLSClientConfig = &tls.Config{InsecureSkipVerify: insecureSkipVerify} //nolint:gosec
	client := &http.Client{Transport: tr}

	resp, err := client.Do(req)
	if err != nil {
		return err
	}
	defer resp.Body.Close()

	if resp.StatusCode != 200 {
		return fmt.Errorf("http upload returns %v", resp.Status)
	}

	return nil
}
