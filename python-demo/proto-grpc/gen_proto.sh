#! /bin/bash

SRC_DIR=./
DST_DIR=gen_code
PROTO_DIR=proto

# 1) only for proto
protoc -I=$SRC_DIR --python_out=$DST_DIR ${PROTO_DIR}/person.proto

# 2) for proto and gRPC
#  I) generate gRPC interface basically
# mkdir gen_code && cd gen_code
# python3 -m grpc_tools.protoc -I../proto --python_out=. --pyi_out=. --grpc_python_out=. ../proto/route_guide.proto

# II) generating gRPC interfaces with custom package path, the following command is an example and the generated files will be placed in `gen_code`
# python3 -m grpc_tools.protoc -Igen_code=./proto --python_out=. --pyi_out=. --grpc_python_out=. ./proto/route_guide.proto


