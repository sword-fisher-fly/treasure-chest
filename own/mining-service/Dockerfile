ARG ARCHITECTURE

FROM registry.sensetime.com/beacon/ci/golang:1.18.9-alpine3.16-${ARCHITECTURE} AS builder

ARG GIT_BRANCH
ARG GIT_HASH
ARG BUILD_TS
ARG PROJ_NAME

RUN mkdir -p /root/${PROJ_NAME}
WORKDIR /root/${PROJ_NAME}
COPY . .
RUN CGO_ENABLED=0 GOOS=linux GOARCH=${ARCHITECTURE} go build -ldflags "-X \"main.GitBranch=${GIT_BRANCH}\" -X \"main.GitHash=${GIT_HASH}\" -X \"main.BuildTS=${BUILD_TS}\"" -o ./bin/ ./...

FROM registry.sensetime.com/beacon/ci/debian:buster-slim

ARG PROJ_NAME

WORKDIR /root/

RUN mkdir -p /root/script

RUN apt update && apt install -y zip unzip && apt install -y wget

RUN wget -q -O xosctransfer.zip http://10.198.3.23:18080/files/v2x-c/xosctransfer/master_96242cde.zip  \
    && unzip xosctransfer.zip -d /root/script && rm -rf /root/xosctransfer.zip

RUN wget -q -O sceneming.zip http://10.198.3.23:18080/files/v2x-c/scenemining/master_1a59c81a.zip  \
    && unzip sceneming.zip -d /root/script && rm -rf /root/sceneming.zip

COPY --from=builder /root/${PROJ_NAME}/bin/ ./
COPY --from=builder /root/${PROJ_NAME}/conf/config.yaml conf/
COPY --from=builder /root/${PROJ_NAME}/migrations/ migrations/

CMD ["/root/bin/mining-service", "run", "-v"]