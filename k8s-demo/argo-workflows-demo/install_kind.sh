#! /bin/bash

## Download kind binary and install it
curl -Lo ./kind https://kind.sigs.k8s.io/dl/v0.17.0/kind-linux-amd64
chmod +x ./kind
sudo mv ./kind /usr/local/bin/kind

## Create cluster via kind

kind create cluster --image kindest/node:v1.25.3 --name ha --config kind-ha.yaml