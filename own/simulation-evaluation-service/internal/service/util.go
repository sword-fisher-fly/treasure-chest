package service

import (
	"context"
	"fmt"
	"path"
	"strings"

	"github.com/minio/minio-go/v7"
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
	"gitlab.senseauto.com/beacon/app/simulation-evaluation-service/internal/lib/constant"
)

func buildSimulationTaskCaseLockID(taskID uint64) string {
	return fmt.Sprintf(constant.SimulationTaskCaseLockIDFormat, taskID)
}

// For example:
// /simeval/164591392599863735/142348498560352454/cut_in_P.hmi.zip
// ?X-Amz-Algorithm=AWS4-HMAC-SHA256
// &X-Amz-Credential=admin%2F20230831%2F%2Fs3%2Faws4_request
// &X-Amz-Date=20230831T112655Z
// &X-Amz-Expires=3600
// &X-Amz-SignedHeaders=host
// &X-Amz-Signature=e0cc504ee7a987879cefceb7b26206954f1caf1c7f22ee2773b6919a6a20e2a9

func preSignURL(ctx context.Context, filePath string) (string, error) {
	urls := strings.SplitN(strings.TrimPrefix(filePath, "/"), "/", 2)
	if len(urls) != 2 {
		return "", cmerror.BadRequest.WithMessage("invalid oss path")
	}

	bucketName, objectPrefix := urls[0], urls[1]

	preSignedURL, err := cmclient.Minio.PresignedGetObject(ctx, bucketName, objectPrefix, constant.OssExpireTime, nil)
	if err != nil {
		return "", cmerror.InternalServerError.WithError(err)
	}

	subURL := preSignedURL.Path + "?" + preSignedURL.RawQuery

	return subURL, nil
}

func getCaseNameFromCasePath(casePath string) string {
	baseName := path.Base(casePath)
	realName := strings.SplitN(baseName, ".", 2)[0]

	return realName
}

func buildHMIS3Path(taskID, caseID uint64, caseName string) string {
	return fmt.Sprintf(constant.SimHMIS3PathFormat, taskID, caseID, caseName)
}

func buildLogS3Path(taskID, caseID uint64, caseName string) string {
	return fmt.Sprintf(constant.SimLogS3PathFormat, taskID, caseID, caseName)
}

func buildRoadSimLogS3Path(taskID uint64) string {
	return fmt.Sprintf(constant.RoadSimLogS3PathFormat, taskID, taskID)
}

func deleteOssResource(ctx context.Context, ossPath string) error {
	fields := strings.SplitN(strings.TrimPrefix(ossPath, "/"), "/", 2)
	if len(fields) != 2 {
		return cmerror.BadRequest.WithMessage(fmt.Sprintf("%s is an invalid path", ossPath))
	}

	return cmclient.Minio.RemoveObject(ctx, fields[0], fields[1])
}

func deleteOssResources(ctx context.Context, ossPaths []string) error {
	logger := cmlog.Extract(ctx)

	if len(ossPaths) == 0 {
		return nil
	}

	fields := strings.SplitN(strings.TrimPrefix(ossPaths[0], "/"), "/", 2)
	if len(fields) != 2 {
		return cmerror.BadRequest.WithMessage("invalid oss path")
	}

	bucketName := fields[0]

	objectInfoCh := make(chan minio.ObjectInfo, 10)

	defer close(objectInfoCh)

	go func() {
		for _, ossPath := range ossPaths {
			fields := strings.SplitN(strings.TrimPrefix(ossPath, "/"), "/", 2)
			if len(fields) != 2 {
				continue
			}

			objectInfoCh <- minio.ObjectInfo{Key: fields[1]}
		}
	}()

	errCh := cmclient.Minio.RemoveObjects(ctx, bucketName, objectInfoCh, minio.RemoveObjectsOptions{})

	for e := range errCh {
		if e.Err != nil {
			logger.Warnf("[deleteOssResources] failed to delete %s, err: %v", e.ObjectName, e.Err)
		}
	}

	return nil
}
