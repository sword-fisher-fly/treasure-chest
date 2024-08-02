
## Step 1: 安装tsc工具

```
npm install -g typescript
```

## Step 2: 创建tsconfig.json文件

```
tsc --init

## 设置outDir为./out
```

## Step 3: 编译ts代码

```
tsc 
## 不要加 .
```

## Step 4: 运行生成的js代码

```
node out/index.js
```