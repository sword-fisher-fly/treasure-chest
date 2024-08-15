# auth

## 说明

根据新的权限体系，主要封装了权限的鉴权接口，使得其他服务更容易地处理权限

## 使用

首先，需要在服务中引用权限服务
```yaml
grpc:
  auth:
    address: dns:///localhost:5088
    timeout: 10         # seconds
    max_recv_size: 100  # KB
```

并在代码里初始化，具体可以查看[客户端库](../client/README.md)中的`grpc`一节

然后可以在代码里如此调用

对于service层代码
```go
import (
    cmauth "gitlab.senseauto.com/beacon/app/common-go/auth"
)

type _someService struct {
	enforcer *cmauth.Enforcer
}

func NewSomeService() api.SomeServiceServer {
	return &_someService{
        enforcer: cmauth.NewEnforce().
			WithGRPCAuthKey(constant.CfgCRPCAuthKey).
			WithUnknowns([]string{"data.something"})	
    }
}

func (s *_someService) SomeMethod(ctx context.Context, req *some_api.SomeRequest) (*some_api.SomeReply, error) {
    // 首先通过req来进行一次enforce调用
    r, err := s.enforcer.Enforce(ctx, req)
    if err != nil {
        return nil, err
    }
	
    // 然后通过req来创建一个filter对象
    filter := model.SomeFilter {
        State: &filter.Int32Field{In: &[]int32{1}},
    }

    // 如果结果可以直接通过，就不做额外的权限动作
    if !r.IsAllowed() {
        // 然后把这个filter对象让返回结果去回填
        if err := r.Fill(&filter); err != nil {
            return nil, err
        }
    }

    v, err := s.someModel.GetSome(ctx, filter)
    // ....

    return &some_api.SomeReply{}, nil
}

// 也可以简化为
func (s *_someService) SomeMethod(ctx context.Context, req *some_api.SomeRequest) (*some_api.SomeReply, error) {
    // 首先通过req来创建一个filter对象
    filter := model.SomeFilter {
        State: &filter.Int32Field{In: &[]int32{1}},
    }
	
	// 然后通过req和filter来进行一次enforce调用
    if err := s.enforcer.EnforceFill(ctx, req, &filter); err != nil {
        return nil, err
    }
    
    v, err := s.someModel.GetSome(ctx, filter)
    // ....
    
    return &some_api.SomeReply{}, nil
}

```

对于model层代码

对于filter而言，需要被权限控制的属性需要使用`gitlab.senseauto.com/beacon/app/common-go/auth/filter`包中的相关结构，如果属性的snake_case出来的字符串和权限定义中的属性不一致，就需要通过json来额外指定属性名，比如下面的`Owner`

```go
type SomeFilter struct {
    Owner     *filter.UInt64Field `json:"created_by"`
    State     *filter.Int32Field
    CreatedAt *filter.UInt64Field
    Name      *filter.StringField
    Type      *filter.Int32Field
    Offset    int32
    Limit     int32
}

func (m *_someModel) GetSome(ctx context.Context, filter SomeFilter) error {
    // ...
    tx = filter.Owner.ToAndWhere(tx, "abc") //默认使用属性名的snake_case值，如果你需要自定义列名，就在后面添加一个
    tx = filter.State.ToAndWhere(tx)
    tx = filter.CreatedAt.ToAndWhere(tx)
    tx = filter.Name.ToAndWhere(tx)
    tx = filter.Type.ToAndWhere(tx)

    tx = filter.Type.ToOrWhere(tx) // 如果需要or条件组合就使用这个
    // process other fields, such as offset and limit
}
```