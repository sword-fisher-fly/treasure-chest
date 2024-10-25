REGISTRY_ADDRESS ?= registry.sensetime.com

HELM_VERSION := v3.10.1

BASE_PATH := _build-base-image
VALUES_PATH := _build-values-image

BASE_VERSION := 2.3.0-base
VALUES_VERSION := 2.3.0-values

IMAGE_NAME := deploy
BASE_IMAGE_FULLNAME := $(REGISTRY_ADDRESS)/beacon/ci/$(IMAGE_NAME):$(BASE_VERSION)
VALUES_IMAGE_FULLNAME := $(REGISTRY_ADDRESS)/beacon/ci/$(IMAGE_NAME):$(VALUES_VERSION)

.PHONY: base-image
base-image:
	docker build \
		--build-arg HELM_VERSION="$(HELM_VERSION)" \
		-f $(BASE_PATH)/Dockerfile \
		-t $(BASE_IMAGE_FULLNAME) .

.PHONY: values-image
values-image:
	docker build \
		--build-arg BASE_VERSION="$(BASE_VERSION)" \
		--build-arg VALUES_PATH="$(VALUES_PATH)" \
		-f $(VALUES_PATH)/Dockerfile \
		-t $(VALUES_IMAGE_FULLNAME) .