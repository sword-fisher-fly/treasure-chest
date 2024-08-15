# client

## 说明

用于封装一些比较常用的客户端操作，目前支持以下几种

* sqldb
* cassandra
* elasticsearch
* redis
* zookeeper
* kafka
* mqtt
* sms
* oss
* minio
* osg
* grpc
* http

## 使用

所有客户端都遵循同一种构造模式

* New 创建一个新的实例
* Global 用于初始化一个全局实例

以`sqldb`为例
```go
import (
	cmclient "gitlab.senseauto.com/beacon/app/common-go/client"
    cmsqldb "gitlab.senseauto.com/beacon/app/common-go/client/sqldb"
)

// 一般都先从配置文件获取配置对象
sqldbCfg := cmsqldb.Config{}
if err := cmconfig.Global().UnmarshalKey(constant.CfgSQLDB, &sqldbCfg); err != nil {
    logger.Panic(err)
}

// 如果想创建单独实例
db := cmsqldb.New(ctx, cfg)
// 可以使用该实例进行数据库操作
db.Where("name = ?", "abc").First(&user)

// 如果想创建全局实例
cmclient.SQLDB.Global(ctx, sqldbCfg)
// 可是使用全局对象操作数据库
cmclient.SQLDB.Where("name = ?", "abc").First(&user)
```

每种客户端都是对于第三方库的封装，因此想要具体知道每种客户端支持哪些方法，请去查阅相关第三方库的文档

以下对一些客户端的特殊地方进行补充说明

#### grpc

这里并没有直接提供一般的客户端对象，只是一个`conn`对象，需要在使用的过程中根据连接生成相应的客户端对象

```go
cli := device_api.NewDeviceServiceClient(cmclient.GRPC.GetConn(CfgGRPCDeviceKey))
newCtx, cancel := cmclient.GRPC.NewContext(ctx)

defer cancel()

xxx, err := cli.GetDevice(newCtx, req)
```

#### zookeeper

针对zk普遍用法一般不需要设置全局对象，而是只设置全局配置

```go
zkCfg := cmzk.Config{}
if err := cmconfig.Global().UnmarshalKey(constant.CfgZookeeper, &zkCfg); err != nil {
    logger.Panic(err)
}

cmclient.Zookeeper.SetConfig(ctx, zkCfg)
```

然后在需要的地方来新建客户端
```go
cli := cmclient.Zookeeper.New(ctx)
```