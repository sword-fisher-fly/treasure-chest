package oss

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"io"
	"strings"

	"github.com/minio/minio-go/v7"
	cmosg "gitlab.senseauto.com/beacon/app/common-go/client/osg"
	cmconstant "gitlab.senseauto.com/beacon/app/common-go/lib/constant"
)

type GetObjectRequest struct {
	BackendType BackendType
	BucketName  string
	ObjectName  string
}

type GetPresignedObjectRequest struct {
	BackendType  BackendType
	PresignedURL string
}

type ObjectInfo struct {
	Reader      io.Reader
	BackendType BackendType
	BucketName  string
	ObjectName  string
	Size        int64
	ContentType string
	Metadata    map[string]string
}

func (c *Client) GetObject(ctx context.Context, request GetObjectRequest) (*ObjectInfo, error) {
	switch request.BackendType {
	case BackendTypeAuto:
		if uri, err := c.getObjectByMinio(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		if uri, err := c.getObjectByOsg(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		return nil, fmt.Errorf("GetObject: %w", errClientNotInit)
	case BackendTypeMinio:
		return c.getObjectByMinio(ctx, request)
	case BackendTypeOsg:
		return c.getObjectByOsg(ctx, request)
	case BackendTypeProxy:
		fallthrough
	default:
		return nil, fmt.Errorf("GetObject: don't support backend type [%v]", request.BackendType)
	}
}

func (c *Client) getObjectByMinio(ctx context.Context, request GetObjectRequest) (*ObjectInfo, error) {
	if c.minioClient == nil {
		return nil, fmt.Errorf("getObjectByMinio: %w", errClientNotInit)
	}

	obj, err := c.minioClient.GetObject(ctx, request.BucketName, request.ObjectName, minio.GetObjectOptions{})
	if err != nil {
		return nil, err
	}

	objInfo, err := obj.Stat()
	if err != nil {
		return nil, err
	}

	return &ObjectInfo{
		Reader:      obj,
		BackendType: request.BackendType,
		BucketName:  request.BucketName,
		ObjectName:  request.ObjectName,
		Size:        objInfo.Size,
		ContentType: objInfo.ContentType,
		Metadata:    objInfo.UserMetadata,
	}, nil
}

func (c *Client) getObjectByOsg(ctx context.Context, request GetObjectRequest) (*ObjectInfo, error) {
	if c.osgClient == nil {
		return nil, fmt.Errorf("getObjectByOsg: %w", errClientNotInit)
	}

	obj, err := c.osgClient.GetObject(ctx, cmosg.GetObjectRequest{
		BucketName: request.BucketName,
		ObjectName: request.ObjectName,
	})
	if err != nil {
		return nil, err
	}

	return &ObjectInfo{
		Reader:      bytes.NewReader(obj.Blob),
		BackendType: request.BackendType,
		BucketName:  obj.BucketName,
		ObjectName:  obj.ObjectName,
		Size:        int64(obj.Size),
		ContentType: obj.ContentType,
		Metadata:    obj.MetaData,
	}, nil
}

func (c *Client) GetPresignedObject(ctx context.Context, request GetPresignedObjectRequest) (*ObjectInfo, error) {
	switch request.BackendType {
	case BackendTypeAuto:
		if uri, err := c.getPresignedObjectByMinio(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		if uri, err := c.getPresignedObjectByOsg(ctx, request); !errors.As(err, &errClientNotInit) {
			// 只有err为空或者不是初始化错误才会执行到这里
			return uri, err
		}

		return nil, fmt.Errorf("GetPresignedObject: %w", errClientNotInit)
	case BackendTypeMinio:
		return c.getPresignedObjectByMinio(ctx, request)
	case BackendTypeOsg:
		return c.getPresignedObjectByOsg(ctx, request)
	case BackendTypeProxy:
		fallthrough
	default:
		return nil, fmt.Errorf("GetPresignedObject: don't support backend type [%v]", request.BackendType)
	}
}

func (c *Client) getPresignedObjectByMinio(ctx context.Context, request GetPresignedObjectRequest) (*ObjectInfo, error) {
	if c.minioClient == nil {
		return nil, fmt.Errorf("getPresignedObjectByMinio: %w", errClientNotInit)
	}

	obj, err := c.minioClient.GetPresignedObject(ctx, request.PresignedURL)
	if err != nil {
		return nil, err
	}

	metaData := make(map[string]string, len(obj.Header))
	for k, v := range obj.Header {
		metaData[k] = strings.Join(v, " ")
	}

	contentType := obj.Header.Get(cmconstant.ContentTypeHeader)

	return &ObjectInfo{
		Reader:      obj.Reader,
		BackendType: request.BackendType,
		BucketName:  obj.BucketName,
		ObjectName:  obj.ObjectName,
		ContentType: contentType,
		Metadata:    metaData,
	}, nil
}

func (c *Client) getPresignedObjectByOsg(ctx context.Context, request GetPresignedObjectRequest) (*ObjectInfo, error) {
	if c.osgClient == nil {
		return nil, fmt.Errorf("getPresignedObjectByOsg: %w", errClientNotInit)
	}

	obj, err := c.osgClient.GetPresignedObject(ctx, cmosg.GetPresignedObjectRequest{PresignedURL: request.PresignedURL})
	if err != nil {
		return nil, err
	}

	return &ObjectInfo{
		Reader:      bytes.NewReader(obj.Blob),
		BackendType: request.BackendType,
		BucketName:  obj.BucketName,
		ObjectName:  obj.ObjectName,
		Size:        int64(obj.Size),
		ContentType: obj.ContentType,
		Metadata:    obj.MetaData,
	}, nil
}
