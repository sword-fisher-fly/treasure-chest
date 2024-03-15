# proto

## 如何开发

`pb`目录下存放所有服务的接口定义文件，该目录下的文件有任何修改，请立即执行`gen-pb.sh`进行新的代码生成。

关于`validate`的语法请看这个[文档](https://github.com/envoyproxy/protoc-gen-validate)

若仅改动了部分服务的 proto 文件，如 pb/data-manager-service，则可以执行：

```
./gen-pb.sh data-manager-service
```

以更新该部分pb文件

## Proto 编写约定

编辑 proto 文件请遵循[官方推荐的一些约定](https://developers.google.com/protocol-buffers/docs/style):

### 标准文件格式

- 保持行长为 80 个字符
- 使用 2 个空格的缩进
- 建议对字符串使用双引号

### 文件结构

文件应该命名`lower_snake_case.proto`

所有文件应按以下方式排序：

1. 许可证标题（如果适用）
2. 文件概览
3. syntax
4. package
5. import（排序）
6. option
7. 其他

### 包

包名应该是小写的。包名称应具有基于项目名称的唯一名称，并且可能基于包含协议缓冲区类型定义的文件的路径。

### 消息和字段名称

使用 CamelCase（首字母大写）作为消息名称 - 例如，`SongServerRequest`. 使用 underscore_separated_names 作为字段名称（包括 oneof 字段和扩展名）——例如，`song_name`.

```proto
message SongServerRequest {
  optional string song_name = 1;
}
```

对字段名称使用此命名约定可为您提供如下访问器：

```
C++:
  const string& song_name() { ... }
  void set_song_name(const string& x) { ... }

Java:
  public String getSongName() { ... }
  public Builder setSongName(String v) { ... }
```

如果您的字段名称包含数字，则该数字应出现在字母之后而不是下划线之后。例如，使用`song_name1`代替`song_name_1`

### 重复字段

对重复的字段使用复数名称。

```proto
  repeated string keys = 1;
  ...
  repeated MyMessage accounts = 17;
```

### 枚举

枚举类型名称使用 CamelCase（首字母大写），值名称使用 CAPITALS_WITH_UNDERSCORES：

```proto
enum FooBar {
  FOO_BAR_UNSPECIFIED = 0;
  FOO_BAR_FIRST_VALUE = 1;
  FOO_BAR_SECOND_VALUE = 2;
}
```

每个枚举值都应该以分号结尾，而不是逗号。建议为枚举值添加前缀，而不是将它们包围在封闭的消息中。零值枚举应该有后缀`UNSPECIFIED`。

### 服务

如果您`.proto`定义了一个 RPC 服务，您应该使用 CamelCase（首字母大写）作为服务名称和任何 RPC 方法名称：

```proto
service FooService {
  rpc GetSomething(GetSomethingRequest) returns (GetSomethingResponse);
  rpc ListSomething(ListSomethingRequest) returns (ListSomethingResponse);
}
```
### Windows 环境 git 提交注意事项
`git` 中有个配置 `git config core.autocrlf` 一般默认值为 `true`,  这个配置在 `Windows` 中在 `checkout` 文件的时候会自动将 `CRLF` 转换为 `LF`。
为了避免这个问题，需要先配置一下 `git config --global core.autocrlf input`, 防止`Windows`和 `Linux/Mac OS X` 之间的换行符混淆，避免在合并代码时出现问题
如果本地仓库之前已经有 `checkout`，建议重新 `git clone`。

对于新增文件，需要在 `IDEA/GOLAND` 进行以下配置：
- 打开`IDEA/GOLAND`，点击菜单栏中的 `File->Settings`。
- 在弹出的窗口中，选择 `Editor->Code Style->Line Separator`。
- 在右侧的下拉框中选择`Unix and macOS(\n)`，然后点击右下角的`OK`按钮即可。

### 关于 `grpc gateway` 的一些注意事项
gateway 插件的生成的代码中有时候会生成一些随便别名，类似地如下：
```
-	"gitlab.senseauto.com/beacon/app/proto/api/user-service/v1"
+	v1_0 "gitlab.senseauto.com/beacon/app/proto/api/user-service/v1"
```

对于这一部分的改动需要 `discard` 掉, 不一起进行提交
