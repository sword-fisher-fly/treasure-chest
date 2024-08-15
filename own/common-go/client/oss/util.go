package oss

import (
	"net/url"
	"strconv"

	cmgrpc "gitlab.senseauto.com/beacon/app/common-go/client/grpc"
	cmminio "gitlab.senseauto.com/beacon/app/common-go/client/minio"
	cmosg "gitlab.senseauto.com/beacon/app/common-go/client/osg"
	oss_api "gitlab.senseauto.com/beacon/app/proto/api/oss-proxy/v1"
)

type BackendType int

const (
	BackendTypeAuto BackendType = iota
	BackendTypeOsg
	BackendTypeMinio
	BackendTypeProxy
)

const (
	QueryStorageType = "storage_type"
)

func withStorageType(values url.Values, storageType oss_api.StorageType) url.Values {
	values.Set(QueryStorageType, strconv.Itoa(int(storageType)))
	return values
}

type Config struct {
	MinioCfg *cmminio.Config `yaml:"minio_cfg" json:"minio_cfg"`
	OsgCfg   *cmosg.Config   `yaml:"osg_cfg" json:"osg_cfg"`
	ProxyCfg *cmgrpc.Config  `yaml:"proxy_cfg" json:"proxy_cfg"`
}

type clientNotInitError struct{}

func (e *clientNotInitError) Error() string {
	return "client is not initialized"
}

var errClientNotInit = &clientNotInitError{}
