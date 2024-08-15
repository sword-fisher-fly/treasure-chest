package oss

import (
	"context"
	"errors"
	"fmt"
	"time"

	oss_api "gitlab.senseauto.com/beacon/app/proto/api/oss-proxy/v1"
	"google.golang.org/protobuf/types/known/durationpb"
)

type PresignedObject struct {
	StorageType oss_api.StorageType // 只有BackendType为Proxy时才有效
	BucketName  string
	ObjectName  string
	Expiry      time.Duration
	AccessKey   string // 只针对osg才有效
}

type BatchPresignedGetObjectRequest struct {
	BackendType BackendType
	Objects     []PresignedObject
}

func (c *Client) BatchPresignedGetObject(ctx context.Context, request BatchPresignedGetObjectRequest) ([]string, error) {
	switch request.BackendType {
	case BackendTypeAuto:
		if uri, err := c.batchPresignedGetObjectByMinio(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		if uri, err := c.batchPresignedGetObjectByOsg(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		if uri, err := c.batchPresignedGetObjectByProxy(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		return nil, fmt.Errorf("PresignedGetObject: %w", errClientNotInit)
	case BackendTypeMinio:
		return c.batchPresignedGetObjectByMinio(ctx, request)
	case BackendTypeOsg:
		return c.batchPresignedGetObjectByOsg(ctx, request)
	case BackendTypeProxy:
		return c.batchPresignedGetObjectByProxy(ctx, request)
	default:
		return nil, fmt.Errorf("PresignedGetObject: don't support backend type [%v]", request.BackendType)
	}
}

func (c *Client) batchPresignedGetObjectByMinio(ctx context.Context, request BatchPresignedGetObjectRequest) ([]string, error) {
	if c.minioClient == nil {
		return nil, fmt.Errorf("batchPresignedGetObjectByMinio: %w", errClientNotInit)
	}

	urls := []string{}

	for _, obj := range request.Objects {
		presignedURL, err := c.minioClient.PresignedGetObject(ctx, obj.BucketName, obj.ObjectName, obj.Expiry, nil)
		if err != nil {
			return nil, err
		}

		q := withStorageType(presignedURL.Query(), oss_api.StorageType_STORAGE_TYPE_MINIO)
		presignedURL.RawQuery = q.Encode()

		urls = append(urls, presignedURL.String())
	}

	return urls, nil
}

func (c *Client) batchPresignedGetObjectByOsg(ctx context.Context, request BatchPresignedGetObjectRequest) ([]string, error) {
	if c.osgClient == nil {
		return nil, fmt.Errorf("batchPresignedGetObjectByOsg: %w", errClientNotInit)
	}

	urls := []string{}

	for _, obj := range request.Objects {
		presignedURL, err := c.osgClient.PresignedGetObject(ctx, obj.BucketName, obj.ObjectName, obj.Expiry, obj.AccessKey)
		if err != nil {
			return nil, err
		}

		q := withStorageType(presignedURL.Query(), oss_api.StorageType_STORAGE_TYPE_OSG)
		presignedURL.RawQuery = q.Encode()

		urls = append(urls, presignedURL.String())
	}

	return urls, nil
}

func (c *Client) batchPresignedGetObjectByProxy(ctx context.Context, request BatchPresignedGetObjectRequest) ([]string, error) {
	if c.proxyClient == nil {
		return nil, fmt.Errorf("batchPresignedGetObjectByProxy: %w", errClientNotInit)
	}

	objReqs := []*oss_api.BatchPresignedObjectRequest_Info_Object{}
	for _, obj := range request.Objects {
		objReqs = append(objReqs, &oss_api.BatchPresignedObjectRequest_Info_Object{
			Method:      oss_api.BatchPresignedObjectRequest_Info_METHOD_GET,
			BucketName:  obj.BucketName,
			ObjectName:  obj.ObjectName,
			StorageType: obj.StorageType,
			Expiry:      durationpb.New(obj.Expiry),
		})
	}

	reply, err := c.proxyClient.BatchPresignedObject(ctx, &oss_api.BatchPresignedObjectRequest{
		Info: &oss_api.BatchPresignedObjectRequest_Info{
			Objects: objReqs,
		},
	})
	if err != nil {
		return nil, fmt.Errorf("batchPresignedGetObjectByProxy: %w", err)
	}

	return reply.GetUrls(), nil
}
