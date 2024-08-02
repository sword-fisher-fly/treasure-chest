FROM registry.sensetime.com/beacon/ci/golang:1.18.3 AS builder

ARG GIT_BRANCH
ARG GIT_HASH
ARG BUILD_TS
ARG PROJ_NAME

RUN mkdir -p /root/${PROJ_NAME}
WORKDIR /root/${PROJ_NAME}
COPY . .
RUN CGO_ENABLED=0 go build -ldflags "-X \"main.GitBranch=${GIT_BRANCH}\" -X \"main.GitHash=${GIT_HASH}\" -X \"main.BuildTS=${BUILD_TS}\"" -o ./bin/ ./...

FROM registry.sensetime.com/beacon/ci/alpine:3.16-v2

ARG PROJ_NAME

WORKDIR /root/
RUN mkdir -p conf/

COPY --from=builder /root/${PROJ_NAME}/bin/ ./
COPY --from=builder /root/${PROJ_NAME}/conf/config.yaml conf/
