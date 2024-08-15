# Error

## 说明

该错误库主要用来封装gRPC的错误对象

所有的服务方法要么返回`nil`，要么返回`statusError`对象。然后客户端得到也是同样的error对象。

```golang
// server.go

type server struct {
  pb.UnimplementedTestServer
}

func (s *server) SayHello(ctx context.Context, in *pb.HelloRequest) (*pb.HelloReply, error) {
  // 如果方法没有错误，就返回nil
  return &pb.HelloReply{Message: msg}, nil

  // 如果方法执行有错，就返回一个statusError对象
  // return nil, status.Errorf(codes.Unimplemented, "method SayHello not implemented")
}
```

```golang
// client.go

// 这里的err对象要么是nil，要么是statusError对象
r, err := c.SayHello(ctx, &pb.HelloRequest{Name: "abc", EchoId: 123})
```

但是按照我们的事先约定，如果是http接口，如果有错需返回正确的http状态码，并且`body`如下：
```json
{
  "code": 500000000,
  "message": "Internal Server Error"
}
```

同样，如果不是http接口，也应该能得到我们内部定义的`code`，因此需要做一个封装。

## 定义错误码

### 通用错误码

目前错误码常量定义如上面代码所示
* 错误码由9位数字组成，为3+2+4模式
* 前三位为相应的http状态码
* 中间两位为服务编码，通用错误码，中间两位为`00`
* 后四位为每个服务的自定义错误码

目前还预定义了服务编号

| 模块            | 错误码        | 说明                                |
|:----------------|:--------------|:------------------------------------|
| Default         | 00            | 公共模块                            |


如果你定义的是比较通用的错误码，请联系相关leader直接加到本代码库中，便于其他人员使用。
修改`error/error_code.go`
```golang
package error

var (
	// Default 用于公共库
	Default = NewRegister(0)
	...
)

var (
	BadRequest        = Default.DefineError(400000000, "Bad Request")
	Unauthorized      = Default.DefineError(401000000, "Unauthorized")
	Forbidden         = Default.DefineError(403000000, "Forbidden")
	NotFound          = Default.DefineError(404000000, "Not Found")
	MethodNotAllowed  = Default.DefineError(405000000, "Method Not Allowed")
	NotAcceptable     = Default.DefineError(406000000, "Not Acceptable")
	RequestTimeout    = Default.DefineError(408000000, "Request Timeout")
	...
)
```

### 服务专用错误码

请按以下建议来使用

在自己工程中建立一个`errcode`目录，然后新建一个文件`error_code.go`，内容如下
```golang
package errcode

import cmerror "gitlab.senseauto.com/beacon/app/common-go/error" // 用别名来区分

register = cmerror.NewRegister(99)

var (
  SomeError = register.DefineError(400994000, "Specific Error Message")
)
```
我们这里遵循尽早发现问题的原则，如果错误码有任何定义不规范的问题，会直接导致服务`panic`，不会默默吃掉任何错误。

对于现有的模块，我们已经预定义好了错误码注册对象，请直接使用 ：
```golang
var (
	// Default 用于公共库
	Default = NewRegister(0)
)
```

## 使用

服务器端通过以下代码发送错误信息
```golang
type server struct {
  pb.UnimplementedTestServer
}

func (s *server) SayHi(ctx context.Context, in *pb.HelloRequest) (*pb.HelloReply, error) {
  return nil, errcode.SomeError
}

func (s *server) SayHello(ctx context.Context, in *pb.HelloRequest) (*pb.HelloReply, error) {
  return nil, errcode.SomeError.WithMessage("new error message")
}
```

正如上面例子所示,错误的返回有两种方式:
* 直接返回注册的错误对象，会使用缺省的错误消息；
* 使用WithMessage()方法，使用新的错误消息；


客户端可以通过以下代码来获取错误信息
```golang
r, err := c.SayHello(ctx, &pb.HelloRequest{Name: "abc", EchoId: 123})
if err != nil {
    e := cmerror.FromStatusError(err)
    if e != nil {
        // 这里表示这个错误是我们自己服务发出的
    } else {
        // 这里表示这个错误不是我们自己封装的，很可能是系统其它错误
    }
}
```

如果是http接口，不用做任何工作，已经做了封装，能直接得到正确的http状态码，以及相应的响应体