# Config

## 说明

为了方便地读取各种配置，目前只是对于 [viper](https://github.com/spf13/viper) 的简单封装。

该库支持几乎所有常见配置文件的读取，比如JSON、TOML、YAML、HCL、INI等等

## 使用

假设有一个配置文件`config/test.yaml`
```yaml
http_port: 8080
rpc_port: 50051
```

代码中有两种方法可以读取

* 更灵活的方式

```go
import cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"

if err := cmconfig.Load("config/test.yaml"); err != nil {
  log.Panic(err)
}

rpcPort := cmconfig.Global().GetInt("rpc_port")
httpPort := cmconfig.Global().GetInt("http_port")
```

* 更传统的方式

```go
import cmconfig "gitlab.senseauto.com/beacon/app/common-go/config"

type cfg struct {
  HTTPPort int `mapstructure:"http_port"`
  RPCPort  int `mapstructure:"rpc_port"`
}

if err := cmconfig.Load("config/test.yaml"); err != nil {
  log.Panic(err)
}

m := cfg{}
if err := cmconfig.Global().Unmarshal(&m); err != nil {
  log.Panic(err)
}
```

更多用法请看viper库的文档。