FROM golang:1.18.10 AS builder

ARG GATEWAY_VERSION
ARG VALIDATE_VERSION
ARG LIBPROTOC_VERSION

RUN apt update && apt-get install -y curl make git unzip protobuf-compiler
RUN go env -w GOPROXY=https://goproxy.cn,direct && \
    go install google.golang.org/protobuf/cmd/protoc-gen-go@v1.28.0 && \
    go install google.golang.org/grpc/cmd/protoc-gen-go-grpc@v1.2.0 && \
    go install github.com/grpc-ecosystem/grpc-gateway/v2/protoc-gen-grpc-gateway@${GATEWAY_VERSION} &&\
    go install github.com/grpc-ecosystem/grpc-gateway/v2/protoc-gen-openapiv2@${GATEWAY_VERSION} &&\
    go install github.com/envoyproxy/protoc-gen-validate@${VALIDATE_VERSION}
RUN cd /go/src && git clone https://github.com/googleapis/googleapis.git
RUN mkdir -p /tmp/include && cd /go/pkg/mod/github.com/envoyproxy/protoc-gen-validate@${VALIDATE_VERSION} && \
    make build && \
    find ./validate/ -name "*.proto" | xargs -I {} cp --parent {} /tmp/include
RUN cd /go/src/googleapis && \
    find . -name "*.proto" | xargs -I {} cp --parent {} /tmp/include
RUN cd /go/pkg/mod/github.com/grpc-ecosystem/grpc-gateway/v2@${GATEWAY_VERSION} && \
    find ./protoc-gen-openapiv2 -name "*.proto" | xargs -I {} cp --parent {} /tmp/include
RUN curl -Lo protoc.zip "https://github.com/protocolbuffers/protobuf/releases/download/v${LIBPROTOC_VERSION}/protoc-${LIBPROTOC_VERSION}-linux-x86_64.zip" && \
    unzip -q protoc.zip -d protoc && \
    cp -r protoc/bin /usr/local && \
    cp -r protoc/include/* /tmp/include/ && \
    chmod a+x /usr/local/bin/protoc && \
    curl -Lo /tmp/protoc-gen-grpc-java-1.51.0-linux-x86_64.exe https://pkg.sensetime.com/repository/maven-central/io/grpc/protoc-gen-grpc-java/1.51.0/protoc-gen-grpc-java-1.51.0-linux-x86_64.exe && \
    chmod +x /tmp/protoc-gen-grpc-java-1.51.0-linux-x86_64.exe


FROM registry.sensetime.com/library/ubuntu:20.04-r1

COPY --from=builder /go/bin/ /usr/local/bin/
COPY --from=builder /tmp/include/ /usr/include/
COPY --from=builder /usr/local/bin/protoc /usr/local/bin/protoc
COPY --from=builder /tmp/protoc-gen-grpc-java-1.51.0-linux-x86_64.exe /usr/local/bin/protoc-gen-grpc-java-1.51.0-linux-x86_64.exe
