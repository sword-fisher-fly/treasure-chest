package osg

import (
	"context"
	"errors"
	"fmt"
	"io"
	"net/url"
	"strconv"
	"strings"
	"time"

	"github.com/cenkalti/backoff/v4"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	osg_api "gitlab.senseauto.com/beacon/app/proto/api/viper/infra-object-storage-gateway"
	"google.golang.org/grpc"
	"google.golang.org/grpc/credentials/insecure"
)

const (
	PoolOverflowSnippet = "every pool is full"
	InternalErrSnippet  = "internal err"

	UploadObjectTimeout     = 30 * time.Second
	UploadObjectCallTimeout = 8 * time.Second
	DefaultExpired          = time.Hour * 2

	QueryExpires   = "expires"
	QueryAccessKey = "access_key"
	QuerySignature = "signature"
)

type Object struct {
	BucketName  string
	ObjectName  string
	ContentType string
	MetaData    map[string]string
	Size        int32
	Blob        []byte
}

type StoreObject struct {
	BucketNs   string // BucketNs 是多租户需求中的namespace ID.
	BucketName string
	Content    []byte
	Metadata   map[string]string
}

type GetObjectRequest struct {
	BucketName string
	ObjectName string
}

type GetPresignedObjectRequest struct {
	PresignedURL string
}

type PutObjectRequest struct {
	StoreObject *StoreObject
	ContentType string
}

type PutPresignedObjectRequest struct {
	PresignedURL string
	Reader       io.Reader
	ContentType  string
	MetaData     map[string]string
}

type Storage struct {
	client osg_api.ObjectStorageGatewayClient
	cfg    Config
	// 仅在验证签名时使用
	signatureMap map[string]string
	expired      time.Duration // for sign
}

func NewStorage(ctx context.Context, cfg Config) (*Storage, error) {
	logger := cmlog.Extract(ctx)
	cfg = cfg.MergeEnvs()
	endpoint := cfg.Endpoint

	conn, err := grpc.Dial(
		endpoint,
		grpc.WithTransportCredentials(insecure.NewCredentials()),
	)
	if err != nil {
		return nil, err
	}

	client := osg_api.NewObjectStorageGatewayClient(conn)

	logger.Infof("Connect to osg: %v", endpoint)

	signatureMap := make(map[string]string, len(cfg.Signatures))
	for _, signature := range cfg.Signatures {
		signatureMap[signature.AccessKey] = signature.SecretKey
	}

	return &Storage{
		client:       client,
		cfg:          cfg,
		signatureMap: signatureMap,
		expired:      DefaultExpired,
	}, nil
}

// EnsureBucket 确保指定bucket存在，如果不存在，会根据参数来决定是否自动创建
func (s *Storage) EnsureBucket(ctx context.Context, bucketName string) error {
	logger := cmlog.Extract(ctx)
	logger.Infof("to ensure bucket [%v] existence", bucketName)

	ensureBucketFunc := func() error {
		ctx, cancel := context.WithTimeout(context.Background(), UploadObjectCallTimeout)
		defer cancel()

		bucketResp, err := s.client.ListBuckets(ctx, &osg_api.ListBucketsRequest{})
		if err != nil {
			return handleRPCErr(err)
		}

		for _, bucket := range bucketResp.GetBuckets() {
			if bucket.Name == bucketName {
				return nil
			}
		}

		createBucketResp, err := s.client.CreateBucket(ctx, &osg_api.CreateBucketRequest{
			BucketInfo: &osg_api.BucketInfo{
				Name: bucketName,
			},
		})
		if err != nil {
			return handleRPCErr(err)
		}

		logger.Infof("CreateBucket success: %v", createBucketResp.GetBucketInfo())

		return nil
	}

	// TODO: backoff逻辑需要优化，只有特定错误，比如网络错误才需要重试
	err := backoff.Retry(ensureBucketFunc, defaultBackoffConfig())
	if err != nil {
		logger.Error("EnsureBucket final error: ", err)
	}

	return err
}

func (s *Storage) GetObject(ctx context.Context, request GetObjectRequest) (*Object, error) {
	logger := cmlog.Extract(ctx)

	ctx, cancel := context.WithTimeout(ctx, UploadObjectTimeout)
	defer cancel()

	resp, err := s.client.GetObject(
		ctx,
		&osg_api.GetObjectRequest{
			BucketName: request.BucketName,
			ObjectKey:  request.ObjectName,
		},
		grpc.MaxCallRecvMsgSize(512*1024*1024))
	if err != nil {
		logger.Errorf("GetObject final error: %v", err)
		return nil, err
	}

	return &Object{
		BucketName:  request.BucketName,
		ObjectName:  request.ObjectName,
		ContentType: resp.ObjectInfo.Metadata.ContentType,
		Size:        resp.ObjectInfo.Metadata.Size,
		MetaData:    resp.ObjectInfo.Metadata.Attrs,
		Blob:        resp.Blob,
	}, nil
}

func (s *Storage) GetPresignedObject(ctx context.Context, request GetPresignedObjectRequest) (*Object, error) {
	bucketName, objectName, err := s.parseInfoFromURL(ctx, "GET", request.PresignedURL)
	if err != nil {
		return nil, err
	}

	return s.GetObject(ctx, GetObjectRequest{
		BucketName: bucketName,
		ObjectName: objectName,
	})
}

func (s *Storage) PutObject(ctx context.Context, request PutObjectRequest) (string, error) {
	logger := cmlog.Extract(ctx)

	var uri string

	putObjFunc := func() error {
		imgReq := request.StoreObject

		retURL, err := s.putObject(ctx, imgReq, request.ContentType)
		if err != nil {
			return err
		}

		uri = retURL

		return nil
	}

	// TODO: backoff逻辑需要优化，只有特定错误，比如网络错误才需要重试
	if err := backoff.Retry(putObjFunc, defaultBackoffConfig()); err != nil {
		logger.Errorf("PutObject final error: %v", err)
		return "", err
	}

	return uri, nil
}

func (s *Storage) PutPresignedObject(ctx context.Context, request PutPresignedObjectRequest) (string, error) {
	bucketName, _, err := s.parseInfoFromURL(ctx, "PUT", request.PresignedURL)
	if err != nil {
		return "", err
	}

	data, err := io.ReadAll(request.Reader)
	if err != nil {
		return "", err
	}

	return s.PutObject(ctx, PutObjectRequest{
		StoreObject: &StoreObject{
			BucketName: bucketName,
			Content:    data,
			Metadata:   request.MetaData,
		},
		ContentType: request.ContentType,
	})
}

func (s *Storage) putObject(ctx context.Context, imgReq *StoreObject, contentType string) (string, error) {
	ctx, cancel := context.WithTimeout(ctx, UploadObjectCallTimeout)
	defer cancel()

	resp, err := s.client.PutObject(
		createContextWithNs(ctx, imgReq.BucketNs),
		&osg_api.PutObjectRequest{
			BucketName: imgReq.BucketName,
			ObjectInfo: &osg_api.ObjectInfo{
				Metadata: &osg_api.MetaData{
					Size:        int32(len(imgReq.Content)),
					Attrs:       imgReq.Metadata,
					ContentType: contentType,
				},
			},
			Blob: imgReq.Content,
		})
	if err != nil {
		return "", handleRPCErr(err)
	}

	uri := stitchBuckNameKey(imgReq.BucketName, resp.ObjectInfo.Key)

	return uri, nil
}

func (s *Storage) PresignedGetObject(
	_ context.Context,
	bucket, object string, expires time.Duration,
	accessKey string,
) (*url.URL, error) {
	secretKey := ""

	for i, sig := range s.cfg.Signatures {
		// 如果传入的ak为空，就默认取第一个sk
		if accessKey == "" && i == 0 {
			secretKey = sig.SecretKey
			accessKey = sig.AccessKey

			break
		}

		if sig.AccessKey == accessKey {
			secretKey = sig.SecretKey
			break
		}
	}

	if secretKey == "" {
		return nil, fmt.Errorf("PresignedGetObject: can't find sk by ak %v", accessKey)
	}

	expiredUnix := time.Now().Add(expires).Unix()
	signature := signObject("GET", bucket, object, expiredUnix, secretKey)

	urlObj, err := url.Parse(fmt.Sprintf("/%s/%s", bucket, object))
	if err != nil {
		return nil, err
	}

	urlQuery := urlObj.Query()
	urlQuery.Set(QuerySignature, signature)
	urlQuery.Set(QueryExpires, strconv.Itoa(int(expiredUnix)))
	urlQuery.Set(QueryAccessKey, accessKey)
	urlObj.RawQuery = urlQuery.Encode()

	return urlObj, nil
}

func (s *Storage) parseInfoFromURL(_ context.Context, method, inputURL string) (string, string, error) {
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

	query := urlObj.Query()
	signature := query.Get(QuerySignature)
	accessKey := query.Get(QueryAccessKey)
	strExpires := query.Get(QueryExpires)

	i64Expires, err := strconv.ParseInt(strExpires, 10, 64)
	if err != nil {
		return "", "", fmt.Errorf("parse expires [%v]: %w", strExpires, err)
	}

	expiredTime := time.Unix(i64Expires, 0)

	secretKey, ok := s.signatureMap[accessKey]
	if !ok {
		return "", "", errors.New("invalid access key")
	}

	// 验证签名
	if err := checkSign(signature, method, bucketName, objectName, expiredTime, secretKey); err != nil {
		return "", "", fmt.Errorf("check signature failed: %w", err)
	}

	return bucketName, objectName, nil
}
