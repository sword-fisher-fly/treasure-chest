# Server

## 说明

为了简化代码，因此封装了grpc和http服务的启动代码，为了便于调试问题并且减少上层代码，深度集成了[Log库](../log/README.md)。

默认会打印的日志如下
* 对于任何http接口的调用日志
* 对于任何grpc接口的调用日志
* 对于任何grpc接口的请求体以及出错的响应体的日志，开启debug才会打印正常响应体的日志
* 以上日志都包含trace_id以及其他必要的信息

默认日志只会往标准输出写入，一行为一个完整的json字符串。

以下为一个标准输出的示例，表示从http接口调用服务的日志打印情况
```text
# 先打印从哪个http接口访问
{"level":"info","ts":"2021-03-06T19:54:13.376+0800","caller":"server/interceptor_client.go:26","msg":"POST \t /v1/test/echo \t q=2","host":"CN0614006934M.local","app":"demo","http.method":"POST","http.url":"/v1/test/echo","http.header":{"X-Sensetime-Trace-Id":["eb9fb9a8-bd74-4c32-88d8-7789211aba6d"]},"trace.trace_id":"eb9fb9a8-bd74-4c32-88d8-7789211aba6d"}
# 打印请求体
{"level":"info","ts":"2021-03-06T19:54:13.377+0800","caller":"server/interceptor_server.go:248","msg":"see grpc.request for detail","host":"CN0614006934M.local","app":"demo","trace.trace_id":"eb9fb9a8-bd74-4c32-88d8-7789211aba6d","grpc.start_time":"2021-03-06T19:54:13+08:00","grpc.full_method":"/sensetime.falcon.common.server.pb.Test/Echo","peer.address":"[::1]:64827","grpc.request":"{\"req_message\":\"abc\"}"}
# 打印metadata
{"level":"info","ts":"2021-03-06T19:54:13.377+0800","caller":"server/interceptor_server.go:248","msg":"see grpc.metadata for detail","host":"CN0614006934M.local","app":"demo","trace.trace_id":"eb9fb9a8-bd74-4c32-88d8-7789211aba6d","grpc.start_time":"2021-03-06T19:54:13+08:00","grpc.full_method":"/sensetime.falcon.common.server.pb.Test/Echo","peer.address":"[::1]:64827","grpc.metadata":{"X-Sensetime-Trace-Id":"eb9fb9a8-bd74-4c32-88d8-7789211aba6d"}}
# 打印响应体（如果日志等级是debug才会打印响应体）
{"level":"debug","ts":"2021-03-06T19:54:13.377+0800","caller":"server/interceptor_server.go:248","msg":"see grpc.response for detail","host":"CN0614006934M.local","app":"demo","trace.trace_id":"eb9fb9a8-bd74-4c32-88d8-7789211aba6d","grpc.start_time":"2021-03-06T19:54:13+08:00","grpc.full_method":"/sensetime.falcon.common.server.pb.Test/Echo","peer.address":"[::1]:64827","grpc.response":"{\"resp_message\":\"abc\"}"}
# 打印该次请求结果
{"level":"info","ts":"2021-03-06T19:54:13.377+0800","caller":"server/interceptor_server.go:107","msg":"finished unary call with code OK","host":"CN0614006934M.local","app":"demo","trace.trace_id":"eb9fb9a8-bd74-4c32-88d8-7789211aba6d","grpc.start_time":"2021-03-06T19:54:13+08:00","grpc.full_method":"/sensetime.falcon.common.server.pb.Test/Echo","peer.address":"[::1]:64827","grpc.code":"OK","grpc.duration":0.000287258}
```

如果不使用当前库来处理日志，这里给出目前日志的通用格式
```json5
{
  // 日志打印级别
  "level": "info",
  // 日志打印时间
  "ts": "2021-03-06T19:54:13+08:00",
  // 日志打印的代码文件和行数
  "caller": "server/interceptor_client.go:26",
  // 日志的关键信息
  "msg": "xxxxxxxxxxxxxx",
  // 本机host名字，如果是k8s上会直接使用HOSTNAME这个环境变量，一般是pod名字
  "host": "xxxx",
  // 一般填写应用名称，就是日志初始化的appName
  "app": "demo",
  // trace_id，目前简单起见为uuid
  "trace.trace_id": "e35e3231-c983-4c44-a48c-fc95b066004c",
  // 远程客户端ip
  "peer.address":"[::1]:49844"
}
```

如果是http请求，可以额外加上
```json5
{
  "http.method": "GET",
  "http.url": "/v1/test/echo"
}
```

如果是grpc请求，可以额外加上
```json5
{
  "grpc.start_time": "2021-03-06T19:54:13+08:00",
  "grpc.full_method": "/pb.Test/Echo",
  "grpc.request": "xxxxxxxxxx",
  "grpc.response": "xxxxxxxxxx",
  "grpc.metadata": {"key": "value"},
  "grpc.code": "OK",
  "grpc.duration": 0.000287258
}
```

如果还需要额外的属性记录，可以自行添加

**TODO**:
* 缺少对于级联调用grpc的trace_id处理
* 以后实现更细粒度的日志脱敏

## 使用

假设已经定义好了pb文件（其中定义了一个`Test`服务）

在`server/main.go`中
```golang
func main() {
  // 建议程序先初始化日志实例，便于后续可以调用同一套日志方法
  logger := cmlog.New(
    // 请填写自己的服务名称，便于日志查询
    cmlog.WithAppName("demo"),
  )

  opts := []cmserver.Option{
    // 集成日志库，如果这里不传入日志实例，程序内部会自己产生一个日志实例
    cmserver.WithLogger(logger),
    
    // 选填，可以用来决定哪些请求的请求体不需要打印，避免把敏感信息记入日志，默认全打印
    cmserver.WithRequestDecider(func(ctx context.Context, fullMethodName string, server interface{}) bool {
        // 实现一个简单示例
        if strings.Contains(fullMethodName, "SayHello") {
            return false
        }
        return true
    }),
    
    // 选填，可以用来决定哪些请求的响应体不需要打印，避免把敏感信息记入日志，默认全打印
    cmserver.WithResponseDecider(func(ctx context.Context, fullMethodName string, server interface{}) bool {
        return true
    }),

    // 选填，可以用来决定是否使用自带的shutdown方法，默认不用
    cmserver.AddShutdown(),
  }

  cmserver.New(opts...).
    RPC(50051, pb.RegisterTestServer, &server{}).
    // 如果不需要启动http，可以不加下面这一行
    HTTP(8088, pb.RegisterTestHandlerFromEndpoint).
    // 另外一种开启使用自带的shutdown的方法，并可以加上自己的逻辑
    Shutdown(func() {
      // do some other shutdown code
    }).
    Run()
}
```

如果在pb文件中定义了多个服务，比如`Test`和`Test2`

可以有两种方法，一种是定义两个对象

```golang
type server struct {
  pb.UnimplementedTestServer
}

type server2 struct {
  pb.UnimplementedTest2Server
}

cmserver.New(opts...).
  ChainRPC(50051, 
    RPCRegister{pb.RegisterTestServer, &server{}},
    RPCRegister{pb.RegisterTest2Server, &server2{}},
  ).
  // 如果不需要启动http，可以不加下面这一行
  ChainHTTP(8088,
    HTTPRegister{pb.RegisterTestHandlerFromEndpoint},
    HTTPRegister{pb.RegisterTest2HandlerFromEndpoint},
  ).
  Run()
```

另一种是可以只定义一个对象

```golang
type server struct {
  pb.UnimplementedTestServer
  pb.UnimplementedTest2Server
}

s := server{}
cmserver.New(opts...).
  ChainRPC(50051, 
    RPCRegister{pb.RegisterTestServer, &s},
    RPCRegister{pb.RegisterTest2Server, &s},
  ).
  // 如果不需要启动http，可以不加下面这一行
  ChainHTTP(8088,
    HTTPRegister{pb.RegisterTestHandlerFromEndpoint},
    HTTPRegister{pb.RegisterTest2HandlerFromEndpoint},
  ).
  Run()
```

在`server/handler.go`中

```golang
type server struct {
  pb.UnimplementedTestServer
}

func (s *server) Echo(ctx context.Context, in *pb.EchoRequest) (*pb.EchoReply, error) {
  // 如果想要在方法中间记录日志
  logger := cmlog.Extract(ctx)
  logger.Info("hello world")

  // 如果想增加属性，有两种方案
  // 一个是只是当前日志加属性
  logger.InfoWithFields(
    "demo 1",
    cmlog.String("extra_field", "extra field"),
  )
  // 一个是后面日志都增加属性
  logger.WithFields(
    cmlog.String("extra_field", "extra field"),
  ).Info("demo 2")

  // 如果想记录审计日志
  logger.InfoAudit(...)
  // 或者
  logger.Combine().Audit().InfoAudit(...)

  // 如果想让日志对象在后面使用时携带更多的信息
  // 所有的子对象都增加相同的信息
  newCtx := cmlog.Inject(ctx, logger.WithFields(...))
  // 或者只有某些子对象增加信息
  newCtx := cmlog.Inject(ctx, logger.Combine().WithFieldsByKey(cmlog.AuditKey, ...))
  
  
  return &pb.EchoReply{Message: in.Message}, nil
}
```