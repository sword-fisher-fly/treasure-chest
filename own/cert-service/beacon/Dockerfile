FROM registry.sensetime.com/beacon/ci/golang:1.18.3-alpine3.16 AS builder

ARG PROJ_NAME

WORKDIR /root/${PROJ_NAME}
COPY . .
RUN make

FROM registry.sensetime.com/beacon/ci/alpine:3.16-v2

ARG PROJ_NAME

WORKDIR /root/

COPY --from=builder /root/${PROJ_NAME}/bin/ ./
COPY --from=builder /root/${PROJ_NAME}/beacon/init.sh ./
COPY --from=builder /root/${PROJ_NAME}/beacon/migrations/ migrations/
