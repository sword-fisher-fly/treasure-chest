package oss

import (
	"context"
	"errors"
	"fmt"
	"io"

	"github.com/minio/minio-go/v7"
	cmosg "gitlab.senseauto.com/beacon/app/common-go/client/osg"
)

type PutObjectRequest struct {
	Reader      io.Reader
	BackendType BackendType
	BucketName  string
	ObjectName  string // 在OSG类型时无效，OSG不支持指定对象名
	Size        int64  // 只在minio时有效
	ContentType string
	Metadata    map[string]string
}

type PutPresignedObjectRequest struct {
	Reader       io.Reader
	BackendType  BackendType
	PresignedURL string
	ContentType  string
	Metadata     map[string]string
}

func (c *Client) PutObject(ctx context.Context, request PutObjectRequest) (string, error) {
	switch request.BackendType {
	case BackendTypeAuto:
		if uri, err := c.putObjectByMinio(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		if uri, err := c.putObjectByOsg(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		return "", fmt.Errorf("PutObject: %w", errClientNotInit)
	case BackendTypeMinio:
		return c.putObjectByMinio(ctx, request)
	case BackendTypeOsg:
		return c.putObjectByOsg(ctx, request)
	case BackendTypeProxy:
		fallthrough
	default:
		return "", fmt.Errorf("PutObject: don't support backend type [%v]", request.BackendType)
	}
}

func (c *Client) putObjectByMinio(ctx context.Context, request PutObjectRequest) (string, error) {
	if c.minioClient == nil {
		return "", fmt.Errorf("putObjectByMinio: %w", errClientNotInit)
	}

	uploadInfo, err := c.minioClient.PutObject(ctx,
		request.BucketName, request.ObjectName,
		request.Reader, request.Size,
		minio.PutObjectOptions{
			UserMetadata: request.Metadata,
			ContentType:  request.ContentType,
		},
	)
	if err != nil {
		return "", err
	}

	return fmt.Sprintf("%s/%s", uploadInfo.Bucket, uploadInfo.Key), nil
}

func (c *Client) putObjectByOsg(ctx context.Context, request PutObjectRequest) (string, error) {
	if c.osgClient == nil {
		return "", fmt.Errorf("putObjectByOsg: %w", errClientNotInit)
	}

	data, err := io.ReadAll(request.Reader)
	if err != nil {
		return "", fmt.Errorf("putObjectByOsg: %w", err)
	}

	return c.osgClient.PutObject(ctx, cmosg.PutObjectRequest{
		StoreObject: &cmosg.StoreObject{
			BucketName: request.BucketName,
			Content:    data,
			Metadata:   request.Metadata,
		},
		ContentType: request.ContentType,
	})
}

func (c *Client) PutPresignedObject(ctx context.Context, request PutPresignedObjectRequest) (string, error) {
	switch request.BackendType {
	case BackendTypeAuto:
		if uri, err := c.putPresignedObjectByMinio(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		if uri, err := c.putPresignedObjectByOsg(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		return "", fmt.Errorf("PutPresignedObject: %w", errClientNotInit)
	case BackendTypeMinio:
		return c.putPresignedObjectByMinio(ctx, request)
	case BackendTypeOsg:
		return c.putPresignedObjectByOsg(ctx, request)
	case BackendTypeProxy:
		fallthrough
	default:
		return "", fmt.Errorf("PutPresignedObject: don't support backend type [%v]", request.BackendType)
	}
}

func (c *Client) putPresignedObjectByMinio(ctx context.Context, request PutPresignedObjectRequest) (string, error) {
	if c.minioClient == nil {
		return "", fmt.Errorf("putPresignedObjectByMinio: %w", errClientNotInit)
	}

	return c.minioClient.PutPresignedObject(ctx, request.PresignedURL, request.Reader)
}

func (c *Client) putPresignedObjectByOsg(ctx context.Context, request PutPresignedObjectRequest) (string, error) {
	if c.osgClient == nil {
		return "", fmt.Errorf("putObjectByOsg: %w", errClientNotInit)
	}

	return c.osgClient.PutPresignedObject(ctx, cmosg.PutPresignedObjectRequest{
		PresignedURL: request.PresignedURL,
		Reader:       request.Reader,
		ContentType:  request.ContentType,
		MetaData:     request.Metadata,
	})
}
