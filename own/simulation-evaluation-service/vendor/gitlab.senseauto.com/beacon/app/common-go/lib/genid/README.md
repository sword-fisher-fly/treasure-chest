# genid

## 说明

分布式发号器库（使用了`github.com/sony/sonyflake`）

## 使用

```golang
import "gitlab.senseauto.com/beacon/app/common-go/lib/genid"

# 在整个程序启动的时候，调用以下代码做初始化
genid.Setup(ctx, os.Getenv("POD_IP"))


# 每次取id
id, err := genid.NextID()
```