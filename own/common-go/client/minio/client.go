package minio

import (
	"context"
	"errors"
	"fmt"
	"os"
	"path"
	"path/filepath"

	"github.com/minio/minio-go/v7"
	"github.com/minio/minio-go/v7/pkg/credentials"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

type Client struct {
	*minio.Client
}

func New(ctx context.Context, cfg Config) *Client {
	logger := cmlog.Extract(ctx)

	cfg = cfg.MergeEnvs()

	client, err := minio.New(cfg.Endpoint, &minio.Options{
		Creds:  credentials.NewStaticV4(cfg.AccessKey, cfg.SecretKey, cfg.Token),
		Secure: cfg.Secure,
	})
	if err != nil {
		logger.Panic(err)
	}

	return &Client{
		Client: client,
	}
}

func (c *Client) Global(ctx context.Context, cfg Config) {
	// 确保receiver的引用内容变更
	*c = *New(ctx, cfg)
}

func (c *Client) Core() *minio.Core {
	return &minio.Core{
		Client: c.Client,
	}
}

func (c *Client) Endpoint() string {
	if c == nil || c.Client == nil {
		return ""
	}

	return c.Client.EndpointURL().String()
}

// EnsureBucket 确保指定bucket存在，如果不存在，会根据参数来决定是否自动创建
func (c *Client) EnsureBucket(ctx context.Context, bucketName string, setters ...OptionSetter) error {
	opt := EvaluateOpts(setters)

	logger := cmlog.Extract(ctx)
	logger.Infof("to ensure bucket [%v] existence", bucketName)

	exist, err := c.Client.BucketExists(ctx, bucketName)
	if err != nil {
		return err
	}

	// 如果存在，直接退出
	if exist {
		return nil
	}

	// 如果不存在，且不需要自动创建，则报错
	if !opt.GetAutoCreate() {
		return fmt.Errorf("buckct [%v] does not exist", bucketName)
	}

	// 如果不存在，且需要自动创建
	logger.Infof("create bucket [%v]", bucketName)

	if err := c.Client.MakeBucket(ctx, bucketName, minio.MakeBucketOptions{
		Region:        opt.GetRegion(),
		ObjectLocking: false,
	}); err != nil {
		return err
	}

	if opt.GetPolicy() != "" {
		if err := c.Client.SetBucketPolicy(ctx, bucketName, opt.GetPolicy()); err != nil {
			return err
		}
	}

	return nil
}

// FPutObject 从filePath上传指定文件或目录到minio
//
//	如果filePath是文件，那么objectPath代表文件名
//	如果filePath是目录，那么objectPath代表目录
func (c *Client) FPutObject(ctx context.Context, bucketName, objectPath, filePath string) error {
	logger := cmlog.Extract(ctx)
	logger.Infof("put object from file [%v] to minio [%v/%v]", filePath, bucketName, objectPath)

	info, err := os.Stat(filePath)
	if err != nil {
		return err
	}

	// 如果srcPath是一个文件
	if !info.IsDir() {
		return c.putFile(ctx, bucketName, objectPath, filePath)
	}

	// 如果srcPath是一个目录
	return c.putDir(ctx, bucketName, objectPath, filePath)
}

// FGetObject 从minio获取指定文件或目录到filePath
//
//	如果objectPath是文件，那么filePath代表文件名
//	如果objectPath是目录，那么filePath代表目录
func (c *Client) FGetObject(ctx context.Context, bucketName, objectPath, filePath string) error {
	logger := cmlog.Extract(ctx)
	logger.Infof("get object from minio [%v/%v] to file [%v]", bucketName, objectPath, filePath)

	isPrefix, err := c.isObjectPrefix(ctx, bucketName, objectPath)
	if err != nil {
		return err
	}

	// 如果objectPath是一个对象
	if !isPrefix {
		if err := c.getFile(ctx, bucketName, objectPath, filePath); err != nil {
			return err
		}
	}

	// 如果objectPath是一个前缀
	return c.getDir(ctx, bucketName, objectPath, filePath)
}

// RemoveObject 从minio删除指定文件或目录
func (c *Client) RemoveObject(ctx context.Context, bucketName, objectPath string) error {
	logger := cmlog.Extract(ctx)
	logger.Infof("remove object from minio [%v/%v]", bucketName, objectPath)

	isPrefix, err := c.isObjectPrefix(ctx, bucketName, objectPath)
	if err != nil {
		return err
	}

	if !isPrefix {
		if err := c.removeFile(ctx, bucketName, objectPath); err != nil {
			return err
		}
	}

	// 如果objectPath是一个前缀
	return c.removeDir(ctx, bucketName, objectPath)
}

func (c *Client) isObjectPrefix(ctx context.Context, bucketName, objectName string) (bool, error) {
	opts := minio.StatObjectOptions{}
	if _, err := c.Client.StatObject(ctx, bucketName, objectName, opts); err != nil {
		e, ok := err.(minio.ErrorResponse)
		if !ok || e.Code != "NoSuchKey" {
			return false, err
		}

		return true, nil
	}

	return false, nil
}

func (c *Client) putFile(ctx context.Context, bucketName, objectName, filePath string) error {
	putOpts := minio.PutObjectOptions{}

	fileSuffix := path.Ext(objectName)
	if fileSuffix == ".mp4" || fileSuffix == ".m4v" {
		putOpts.ContentType = "video/mpeg4"
	}

	if fileSuffix == ".ydoc" || fileSuffix == ".gz" {
		putOpts.ContentType = "application/gzip"
	}

	if _, err := c.Client.FPutObject(ctx, bucketName, objectName, filePath, putOpts); err != nil {
		return err
	}

	return nil
}

func (c *Client) putDir(ctx context.Context, bucketName, objectPrefix, dirPath string) error {
	return filepath.Walk(dirPath, func(filePath string, info os.FileInfo, err error) error {
		if err != nil {
			return err
		}

		if info.IsDir() {
			return nil
		}

		relPath, err := filepath.Rel(dirPath, filePath)
		if err != nil {
			return err
		}

		return c.putFile(ctx, bucketName, filepath.Join(objectPrefix, relPath), filePath)
	})
}

func (c *Client) getFile(ctx context.Context, bucketName, objectName, filePath string) error {
	getOpts := minio.GetObjectOptions{}
	return c.Client.FGetObject(ctx, bucketName, objectName, filePath, getOpts)
}

func (c *Client) getDir(ctx context.Context, bucketName, objectPrefix, dirPath string) error {
	objectNames, err := c.listFiles(ctx, bucketName, objectPrefix)
	if err != nil {
		return err
	}

	for _, obj := range objectNames {
		relPath, err := filepath.Rel(objectPrefix, obj)
		if err != nil {
			return err
		}

		if err := c.getFile(ctx, bucketName, obj, filepath.Join(dirPath, relPath)); err != nil {
			return err
		}
	}

	return nil
}

func (c *Client) removeFile(ctx context.Context, bucketName, objectName string) error {
	return c.Client.RemoveObject(ctx, bucketName, objectName, minio.RemoveObjectOptions{})
}

func (c *Client) removeDir(ctx context.Context, bucketName, objectPrefix string) error {
	logger := cmlog.Extract(ctx)

	objectsCh := make(chan minio.ObjectInfo)

	go func() {
		defer close(objectsCh)

		for object := range c.Client.ListObjects(ctx, bucketName, minio.ListObjectsOptions{
			Prefix:    objectPrefix,
			Recursive: true,
		}) {
			if object.Err != nil {
				logger.Error(object.Err)
			}

			objectsCh <- object
		}
	}()

	hasErr := false
	for removeErr := range c.Client.RemoveObjects(ctx, bucketName, objectsCh, minio.RemoveObjectsOptions{}) {
		hasErr = true

		logger.Errorf("deleting %v occurs error: %v", removeErr.ObjectName, removeErr.Err)
	}

	if hasErr {
		return errors.New("delete some files failed")
	}

	return nil
}

func (c *Client) listFiles(ctx context.Context, bucketName, objectPrefix string) ([]string, error) {
	objectNames := []string{}

	objectCh := c.Client.ListObjects(ctx, bucketName, minio.ListObjectsOptions{
		Prefix:    objectPrefix,
		Recursive: true,
	})
	for object := range objectCh {
		if object.Err != nil {
			return nil, object.Err
		}

		objectNames = append(objectNames, object.Key)
	}

	return objectNames, nil
}
