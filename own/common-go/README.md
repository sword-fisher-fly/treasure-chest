# common-go库

目前可用的公共代码如下

* [gRPC服务启动](server/README.md)
* [错误码](error/README.md)
* [配置读取](config/README.md)
* [日志库](log/README.md)
* [发号器](lib/genid/README.md)
* [客户端库](client/README.md)
* [权限](auth/README.md)

## 如何使用

### 第一次引用公共库

当要引用gitlab的私有库时，一般需要做如下配置

为了后续提交代码的方便，需要在gitlab中配置 [ssh key](https://gitlab.senseauto.com/profile/keys)，参见[文档](https://gitlab.senseauto.com/help/ssh/README.md)

然后更改git的配置，可以执行以下命令
```bash
git config --global url."git@gitlab.senseauto.com:".insteadof="https://gitlab.senseauto.com/"
```

等同于在在`.gitconfig`文件中加入以下两行内容
```
[url "git@gitlab.senseauto.com:"]
	insteadOf = https://gitlab.senseauto.com/
```

因为gitlab的原因，对于subgroup下的项目，`go get`是有问题的，因此通过以下命令是无法引用的，会说找不到`gitlab.senseauto.com/beacon/app.git`
```bash
go get gitlab.senseauto.com/beacon/app/common-go
```

因此，一定要在最后加上`.git`，也就是
```bash
go get gitlab.senseauto.com/beacon/app/common-go.git
```

但是这样在`go.mod`中就会以下面形式存在
```
require (
    // ...
    gitlab.senseauto.com/beacon/app/common-go.git v0.0.0-20210311100114-2d3dffa1063a
    // ...
)
```

那么在写代码时会不太舒服，意味着在代码中需要如此`import`
```go
import gitlab.senseauto.com/beacon/app/common-go.git
```

为了解决这个问题，需要手动在`go.mod`中修改
```
require (
	// ...
	gitlab.senseauto.com/beacon/app/common-go v0.0.0-20210311100114-2d3dffa1063a
	// ...
)

replace gitlab.senseauto.com/beacon/app/common-go => gitlab.senseauto.com/beacon/app/common-go.git v0.0.0-20210311100114-2d3dffa1063a
```

如果上面配置都完成的情况下，还是遇到类似以下的错误信息
```
fatal: could not read Username for 'https://gitlab.senseauto.com': terminal prompts disabled
```

则可以按顺序执行以下命令
```bash
export GIT_TERMINAL_PROMPT=1
go get gitlab.senseauto.com/beacon/app/common-go.git
```

在给出提示需要输入用户名和密码的时候，输入自己的用户名和密码即可，输入一次后有一段时间不用再次输入了

### 后续更新公共库

需要更新公共库的时候，先执行以下命令
```bash
go get -u gitlab.senseauto.com/beacon/app/common-go.git
```

然后在给出信息中得到新的版本字符串，然后在把该版本信息更新到`go.mod`中
```
require (
	// ...
	gitlab.senseauto.com/beacon/app/common-go /*新版本号*/
	// ...
)

replace gitlab.senseauto.com/beacon/app/common-go => gitlab.senseauto.com/beacon/app/common-go.git /*新版本号*/
```

最后`go mod tidy`以及`go mod vendor`