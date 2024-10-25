FROM registry.sensetime.com/beacon/ci/alpine:3.16-v3-amd64

ARG HELM_VERSION

LABEL helm.version "${HELM_VERSION}"

RUN sed -i 's/dl-cdn.alpinelinux.org/mirrors.aliyun.com/g' /etc/apk/repositories \
    && set -eux \
    && apk add --no-cache \
        curl \
        make \
        openssh \
        git \
        openssl

RUN set -eux \
    && curl -sS -L -O https://get.helm.sh/helm-${HELM_VERSION}-linux-amd64.tar.gz \
    && tar xvfz helm-${HELM_VERSION}-linux-amd64.tar.gz \
    && rm helm-${HELM_VERSION}-linux-amd64.tar.gz \
    && mv linux-amd64/helm /usr/bin/helm \
    && chmod +x /usr/bin/helm

RUN wget http://10.198.3.27:8080/files/v2x-c/helm-plugin/helm-push_0.10.3_linux_amd64.tar.gz \
    && mkdir helm-push_0.10.3_linux_amd64 \
    && tar zxvf helm-push_0.10.3_linux_amd64.tar.gz -C helm-push_0.10.3_linux_amd64 \
    && helm plugin install helm-push_0.10.3_linux_amd64 || true

RUN set -eux \
    && curl -LO https://dl.k8s.io/release/v1.21.14/bin/linux/amd64/kubectl \
    && mv ./kubectl /usr/bin/kubectl \
    && chmod +x /usr/bin/kubectl