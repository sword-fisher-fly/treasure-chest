## Helm命令

[官网](https://helm.sh/docs/intro/quickstart/)

|              | 命令 | 说明 |
| ------------ | ---- | ---- |
| 添加仓库     |      |      |
| 更新本地仓库 |      |      |
|              |      |      |
|              |      |      |
|              |      |      |
|              |      |      |

## 资源列表

|                  | 网址                                                                         |                                                                                                                                                                 |
| ---------------- | ---------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| CNCF project制品 | https://artifacthub.io/                                                      | [Artifact Hub](https://artifacthub.io/) is a web-based application that enables finding, installing, and publishing packages and configurations for CNCF projects. |
| charts           | https://github.com/bitnami/containers<br />https://github.com/bitnami/charts |                                                                                                                                                                 |
|                  |                                                                              |                                                                                                                                                                 |
|                  |                                                                              |                                                                                                                                                                 |
|                  |                                                                              |                                                                                                                                                                 |

# 官方文档(https://kubernetes.io/zh-cn/docs/reference/glossary/?fundamental=true)

命令文档(https://www.cjavapy.com/article/2812/)

机制解析(https://github.com/Kevin-fqh/learning-k8s-source-code/blob/master/kubectl/(11)%20kubectl%E6%80%BB%E7%BB%93.md)


# 以下demo都已实际本地构建并测试

## k8s client(https://shankisme.com/posts/clientset/)

3种k8s client的用法: restClient、clientSet和dynamicClient

RESTClient是Kubernetes最基础的Client，封装了一个http client。

restclient 是dynamic client和clientset的基础，支持json与protobuf，可以访问所有资源，实现对自定义thirdpartresource资源的获取。

clientset的用法比较简单，而且也是k8s里面用得最多的。

client-go除了提供clientset的连接方式，还提供了dynamic client 和restful api的连接方式与apiserver交互。 通过dynamic client可以访问所有资源（包括thirdpartresource所能提供的资源）。

同时可以通过Clientset生成各种资源的Client，进行相关操作。
## controller 
controller用法

## crd

crd controller的用法


## TODO

- [ ] 概念: dockershim、event、controller、crd
- [ ] 抽象机制