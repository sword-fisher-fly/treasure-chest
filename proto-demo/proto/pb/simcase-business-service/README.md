# swagger接口文件合并：
### 安装插件
```
go install github.com/g3co/go-swagger-merger@latest
或
go get github.com/g3co/go-swagger-merger@latest
```
若安装成功，执行go-swagger-merger命令报: commend not found，首先考虑go path有无加入系统环境变量

### 执行swagger json合并
```
go-swagger-merger -o swagger.yaml case.swagger.json task.swagger.json file.swagger.json case-group.swagger.json tag.swagger.json
```

### yaml 转 json
上一步命令会生成swagger.yaml文件，需要再转换成json文件
```
1、打开网站：https://editor.swagger.io/
2、将yaml文件内容拷贝到左侧窗口
3、执行“file/convert and save as json”命令，导出json文件
```
