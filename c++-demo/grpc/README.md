## Stage 1

*** 安装grpc环境 ***

#### https://grpc.io/docs/languages/cpp/quickstart/

```

git clone --recurse-submodules -b v1.60.0 --depth 1 --shallow-submodules https://github.com/grpc/grpc


cd grpc
mkdir -p cmake/build
pushd cmake/build
cmake -DgRPC_INSTALL=ON \
      -DgRPC_BUILD_TESTS=OFF \
      -DCMAKE_INSTALL_PREFIX=$MY_INSTALL_DIR \
      ../..
make -j 4
make install
popd

*** Contained in the grpc source ***
sudo apt -y install protobuf-compiler-grpc


```



## Stage 2

*** 编写proto文件及编写client/server代码 ***

#### https://www.cnblogs.com/wangtianning1223/p/16040626.html