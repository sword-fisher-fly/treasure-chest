package main

import (
	"context"
	"io/ioutil"
	"os"
	"path/filepath"
	"time"

	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
	"gitlab.senseauto.com/beacon/app/common-go/client/osg"
	cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

func main() {
	logger := cmlog.New(cmlog.WithAppName("test.osg"))
	ctx := cmlog.Inject(context.Background(), logger)

	dir, err := os.Getwd()
	if err != nil {
		logger.Panic(err)
	}

	cfgPath := filepath.Join(dir, "client/osg/example/config.yaml")
	if err := cmconfig.Load(cfgPath); err != nil {
		logger.Panic(err)
	}

	osgCfg := osg.Config{}
	if err := cmconfig.Global().UnmarshalKey("osg", &osgCfg); err != nil {
		logger.Panic(err)
	}

	cmclient.Osg.Global(ctx, osgCfg)

	bucket := cmconfig.Global().Get("osg.buckets.resource").(string)
	if err := cmclient.Osg.EnsureBucket(ctx, bucket); err != nil {
		logger.Panic(err)
	}

	// 绝对路径 || 项目相对路径
	images, err := ioutil.ReadFile(
		filepath.Join(dir, "client/osg/example", "O2022103108291125000000000000012345119318.jpg"),
	)
	if err != nil {
		logger.Panic("image read error ", err)
	}

	uri, err := cmclient.Osg.PutObject(ctx, osg.PutObjectRequest{
		StoreObject: &osg.StoreObject{
			BucketName: bucket,
			Content:    images,
		},
		ContentType: "image/jpeg",
	})
	if err != nil {
		logger.Panicf("put osg object failed: %v", err)
	}

	logger.Info("put object result ", uri)
	objectName := filepath.Base(uri)

	urlSign, err := cmclient.Osg.PresignedGetObject(ctx, bucket, objectName, time.Hour*2, "")
	if err != nil {
		logger.Panic("sign err ", err)
	}

	logger.Info("sign result ", urlSign.String())
}
