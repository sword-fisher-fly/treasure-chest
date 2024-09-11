package minio

import (
	"context"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"strings"

	"github.com/go-resty/resty/v2"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

type Object struct {
	BucketName string
	ObjectName string
	Header     http.Header
	Reader     io.Reader
}

func (c *Client) GetPresignedObject(ctx context.Context, presignedURL string) (*Object, error) {
	logger := cmlog.Extract(ctx)
	logger.Infof("GetPresignedObject: [%v]", presignedURL)

	bucketName, objectName, err := c.parseInfoFromURL(ctx, presignedURL)
	if err != nil {
		return nil, err
	}

	resp, err := resty.New().R().SetDoNotParseResponse(true).Get(presignedURL)
	if err != nil {
		return nil, fmt.Errorf("access url [%v]：%w", presignedURL, err)
	}

	return &Object{
		BucketName: bucketName,
		ObjectName: objectName,
		Header:     resp.Header(),
		Reader:     resp.RawBody(),
	}, nil
}

func (c *Client) PutPresignedObject(ctx context.Context, presignedURL string, reader io.Reader) (string, error) {
	logger := cmlog.Extract(ctx)
	logger.Infof("PutPresignedObject: [%v]", presignedURL)

	urlObj, err := url.Parse(presignedURL)
	if err != nil {
		return "", fmt.Errorf("invalid url [%v]：%w", presignedURL, err)
	}

	resp, err := resty.New().R().SetContentLength(true).SetBody(reader).Put(presignedURL)
	if err != nil {
		return "", fmt.Errorf("access url [%v]：%w", presignedURL, err)
	}

	if resp.StatusCode() < 200 || resp.StatusCode() > 299 {
		return "", fmt.Errorf("access url [%v]：%v", presignedURL, string(resp.Body()))
	}

	return urlObj.Path, nil
}

func (c *Client) parseInfoFromURL(_ context.Context, inputURL string) (string, string, error) {
	urlObj, err := url.Parse(inputURL)
	if err != nil {
		return "", "", fmt.Errorf("parse url [%v]：%w", inputURL, err)
	}

	pathSegments := strings.Split(strings.Trim(urlObj.Path, "/ "), "/")
	if len(pathSegments) < 2 {
		return "", "", fmt.Errorf("parse url [%v]: no enough parts", inputURL)
	}

	bucketName := pathSegments[0]
	objectName := pathSegments[1]

	return bucketName, objectName, nil
}
