package client

import (
	"gitlab.senseauto.com/beacon/app/common-go/client/cassandra"
	"gitlab.senseauto.com/beacon/app/common-go/client/elasticsearch"
	"gitlab.senseauto.com/beacon/app/common-go/client/grpc"
	"gitlab.senseauto.com/beacon/app/common-go/client/http"
	"gitlab.senseauto.com/beacon/app/common-go/client/kafka"
	"gitlab.senseauto.com/beacon/app/common-go/client/minio"
	"gitlab.senseauto.com/beacon/app/common-go/client/mqtt"
	"gitlab.senseauto.com/beacon/app/common-go/client/osg"
	"gitlab.senseauto.com/beacon/app/common-go/client/oss"
	"gitlab.senseauto.com/beacon/app/common-go/client/redis"
	"gitlab.senseauto.com/beacon/app/common-go/client/sms"
	"gitlab.senseauto.com/beacon/app/common-go/client/sqldb"
	"gitlab.senseauto.com/beacon/app/common-go/client/zookeeper"
)

var (
	SQLDB     = &sqldb.Client{}
	Cassandra = &cassandra.Client{}
	Es        = &elasticsearch.Wrapper{}
	Redis     = &redis.Client{}
	Zookeeper = &zookeeper.Wrapper{}
	Kafka     = &kafka.Client{}
	Mqtt      = &mqtt.Wrapper{}
	SMS       = &sms.Wrapper{}

	OSS   = &oss.Client{}
	Minio = &minio.Client{}
	Osg   = &osg.Client{}

	GRPC = &grpc.Wrapper{}
	HTTP = &http.Wrapper{}
)
