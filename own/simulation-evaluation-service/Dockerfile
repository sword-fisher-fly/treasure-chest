ARG ARCHITECTURE

FROM registry.sensetime.com/beacon/ci/golang:1.21.3-alpine3.18-${ARCHITECTURE} AS builder

ARG GIT_BRANCH
ARG GIT_HASH
ARG BUILD_TS
ARG PROJ_NAME

RUN mkdir -p /root/${PROJ_NAME}
WORKDIR /root/${PROJ_NAME}
COPY . .
RUN CGO_ENABLED=0 GOOS=linux GOARCH=${ARCHITECTURE} go build -ldflags "-X \"main.GitBranch=${GIT_BRANCH}\" -X \"main.GitHash=${GIT_HASH}\" -X \"main.BuildTS=${BUILD_TS}\"" -o ./bin/ ./...

FROM registry.sensetime.com/beacon/ci/alpine:3.18-v1-${ARCHITECTURE}

ARG PROJ_NAME

WORKDIR /root/

COPY --from=builder /root/${PROJ_NAME}/bin/ ./
COPY --from=builder /root/${PROJ_NAME}/conf/config.yaml conf/
COPY --from=builder /root/${PROJ_NAME}/migrations/ migrations/
