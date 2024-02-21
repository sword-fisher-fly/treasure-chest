mkdir gen_code
protoc -I ./proto --grpc_out=./gen_code --plugin=protoc-gen-grpc=`which grpc_cpp_plugin` ./proto/test1.proto
protoc -I ./proto --cpp_out=./gen_code ./proto/test1.proto