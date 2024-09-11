# Log

## 说明

本库虽然可以单独使用，但是主要是为了配合Server库一起使用，所以详情请参阅[Server库说明](../server/README.md)

## 使用

* 新增日志实例
```golang
logger := cmlog.New(
  cmlog.WithAppName("demo"),
  cmlog.WithLogLevel(cmlog.InfoLevel), // 修改日志等级
)
```

其实`logger`内部实现是一个组合对象`CombineLogger`，可以由多个日志对象组成，默认情况下就只有一个`default`的日志对象。

* 不需要额外增加fields的常用法，包含`Debug`，`Info`，`Warn`，`Error`，`Panic`，默认情况下都是调用`default`对象
```golang
// 以下两行代码等价
logger.Info("hello world")

logger.Combine().Default().Info("hello world")

// 以下两行代码等价
logger.Infof("hello world, %v", "minions")

logger.Combine().Default().Infof("hello world, %v", "minions")
```

* 需要临时增加fields的用法，包含`DebugWithFields`，`InfoWithFields`，`WarnWithFields`，`ErrorWithFields`，`PanicWithFields`，默认情况下都是调用`default`对象
```golang
// 以下两行代码等价
logger.InfoWithFields(
  "hello world",
  cmlog.String("extra_field", "extra field"),
)

logger.Combine().Default().InfoWithFields(
  "hello world",
  cmlog.String("extra_field", "extra field"),
)
```

* 需要后面复用增加fields的用法，直接对组合对象使用`WithFields`会对所有子日志对象增加这些`Fields`
```golang
logger.WithFields(
  cmlog.String("extra_field", "extra field"),
).Info("hello world")
```

* 如果需要对某些子对象增加fields，则使用`WithFieldsByKey`方法
```golang
// 只是针对默认子日志对象增加属性
newlogger := logger.Combine().WithFieldsByKey(
  cmlog.DefaultKey,
  cmlog.String("extra_field", "extra field"),
)
newlogger.Info("somethings")