# simulation-evaluation-service

## 项目描述

A demo for boilerplate project

## 如何开发

请先根据 [配置文档](https://gitlab.senseauto.com/beacon/app/boilr-beacon-app) 对开发环境进行配置。

* 执行lint检查

```bash
make lint
```

* 执行单元测试

```bash
make test
```

* 本地编译，然后可以在bin目录下可以找到可执行文件

```bash
make build
```

* 本地打包镜像

```bash
make image
```

* 检查k8s部署文件是否正确，然后在`test`目录下找到生成的部署文件

```bash
make helm-install
```

### 目录说明

**cmd**

本服务的入口函数所在地，该目录下的每一个子目录包含了一个可执行入口

**conf**

该目录存放对于本服务本身的配置文件，一般用于本地测试。部署到服务器上一般会由独立的配置文件覆盖。

**migrations**

该目录主要用于存放对于不同数据库的定义文件，便于服务独立进行数据库的幂等初始化(详见[文档](https://github.com/golang-migrate/migrate))

**internal**

该目录存放本服务的主逻辑代码。根据go的惯例，`internal`目录下的代码其他项目无法引用。

## 镜像

```
docker run -it --rm -p 8080:8080 -e GRPC_ADDRESS=localhost:9090 registry.sensetime.com/beacon/simeval/engine-ws:latest

docker run -it --rm -e WS_ADDRESS=10.155.132.57:8080 --gpus=all registry.sensetime.com/beacon/simeval/model:latest
```