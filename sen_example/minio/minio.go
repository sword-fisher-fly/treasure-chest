package main

import (
	"context"
	"log"
	"time"

	"github.com/minio/minio-go/v7"
	"github.com/minio/minio-go/v7/pkg/credentials"
)

/*
endpoint: minio-default.component.svc.cluster.local:9000
http://10.4.196.107:31097/simeval/164591392599863735/142348498560352454/cut_in_P.hmi.zip?
X-Amz-Algorithm=AWS4-HMAC-SHA256&X-Amz-Credential=admin%2F20240506%2Fus-east-1%2Fs3%2Faws4_request&X-Amz-Date=20240506T092443Z&X-Amz-Expires=604800&X-Amz-SignedHeaders=host&X-Amz-Signature=70bc765a5ba4a0448ba8114ba364f17b0b94a753d35ef21ac031d71a85df633f
*/
const (
	MINIO_ENDPOINT = "minio-default.component.svc.cluster.local:9000"
	// MINIO_ENDPOINT  = "10.4.196.107:31097"
	MINIO_ACCESSKEY = "admin"
	MINIO_SECRETKEY = "BufBF2diE6tivUL"

	BUCKET = "simeval"
	OBJECT = "164591392599863735/142348498560352454/cut_in_P.hmi.zip"

	EXPIRATION = 1 * time.Hour
)

func main() {
	client, err := minio.New(MINIO_ENDPOINT, &minio.Options{
		Creds:  credentials.NewStaticV4(MINIO_ACCESSKEY, MINIO_SECRETKEY, ""),
		Secure: false,
	})
	if err != nil {
		panic(err)
	}

	preSignedGetURL, err := client.PresignedGetObject(context.TODO(), BUCKET, OBJECT, EXPIRATION, nil)
	if err != nil {
		panic(err)
	}

	log.Printf("PresignedGetURL: %s", preSignedGetURL)

	preSignedPutURL, err := client.PresignedPutObject(context.TODO(), BUCKET, OBJECT, EXPIRATION)
	if err != nil {
		panic(err)
	}

	log.Printf("PresignedPutURL: %s", preSignedPutURL)
}
