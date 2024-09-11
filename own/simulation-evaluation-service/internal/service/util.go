package service

import (
	"context"
	"fmt"
	"strings"

	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	cmerror "gitlab.senseauto.com/beacon/app/common-go/error"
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
