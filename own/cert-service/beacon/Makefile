CURRENT_DIR := $(shell dirname $(realpath $(firstword $(MAKEFILE_LIST))))

BRANCH := $(shell git rev-parse --abbrev-ref HEAD)

REGISTRY_ADDRESS ?= registry.sensetime.com
REGISTRY_GROUP ?= beacon
SHORT_HASH := $(shell git rev-parse --short=8 HEAD)
IMAGE_VERSION := $(BRANCH)-$(SHORT_HASH)
IMAGE_NAME := cert-service
IMAGE_FULLNAME := $(REGISTRY_ADDRESS)/$(REGISTRY_GROUP)/app/$(IMAGE_NAME):$(IMAGE_VERSION)

HELM_BUILD := $(shell date +'%Y%m%d%H%M%S')+$(BRANCH)
COMMON_CHART_DIR := $(CURRENT_DIR)/../../../infra/common-chart/deploy/helm/common
COMMON_CHART_REPO := file:///data/common

.PHONY: lint
lint:
	golangci-lint run --deadline=5m -c $(CURRENT_DIR)/.golangci.yml

.PHONY: image
image:
	docker build \
		--build-arg PROJ_NAME="$(IMAGE_NAME)" \
		--file $(CURRENT_DIR)/Dockerfile \
		-t $(IMAGE_FULLNAME) $(CURRENT_DIR)/..

.PHONY: helm-clean
helm-clean:
	rm -rf $(CURRENT_DIR)/test

.PHONY: helm-gen
helm-gen:
	rm -rf $(CURRENT_DIR)/deploy/helm_generated
	cp -r $(CURRENT_DIR)/deploy/helm $(CURRENT_DIR)/deploy/helm_generated
	sed -i.bak -e "s|{{APP_VERSION}}|$(IMAGE_VERSION)|g" $(CURRENT_DIR)/deploy/helm_generated/*/values.yaml
	sed -i.bak -e "s|{{REGISTRY_GROUP}}|$(REGISTRY_GROUP)|g" $(CURRENT_DIR)/deploy/helm_generated/*/values.yaml
	sed -i.bak -e "s|{{APP_VERSION}}|$(IMAGE_VERSION)|g" $(CURRENT_DIR)/deploy/helm_generated/*/Chart.yaml
	sed -i.bak -e "s|{{BUILD_VERSION}}|$(HELM_BUILD)|g" $(CURRENT_DIR)/deploy/helm_generated/*/Chart.yaml
	sed -i.bak -e "s|{{COMMON_CHART}}|$(COMMON_CHART_REPO)|g" $(CURRENT_DIR)/deploy/helm_generated/*/Chart.yaml

.PHONY: helm-dep-build
helm-dep-build: helm-gen
	docker run -it --rm \
		-v $(CURRENT_DIR)/deploy/helm_generated:/data/helm \
		-v $(COMMON_CHART_DIR):/data/common \
		registry.sensetime.com/beacon/ci/deploy:1.0.0 \
		bash -c 'cd /data/helm; for chart in ./*; do helm dependency build $$chart; done;'

.PHONY: helm-install
helm-install: helm-clean helm-dep-build
	mkdir -p $(CURRENT_DIR)/test
	docker run -it --rm --network host \
		-v $(CURRENT_DIR)/deploy:/data/deploy \
		-v $(CURRENT_DIR)/test:/data/test \
		-v $(HOME)/.kube:/root/.kube \
		registry.sensetime.com/beacon/ci/deploy:1.0.0 \
		bash -c "cd /data; DRY_RUN=1 FROM_LOCAL=1 ./deploy/scripts/deploy_helm.sh"