# Proto3

```
SRC_DIR=./
DST_DIR=gen_code
PROTO_DIR=proto

# 1) only for proto
protoc -I=$SRC_DIR --python_out=$DST_DIR ${PROTO_DIR}/person.proto
```

# Proto3 + grpc

[Reference](https://grpc.io/docs/languages/python/basics/)

```
pip install grpcio-tools

python3 -m grpc_tools.protoc -I../proto --python_out=. --pyi_out=. --grpc_python_out=. ../proto/route_guide.proto

```
