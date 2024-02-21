#!/usr/bin/env bash
# kubectl create namespace argo
# kubectl create namespace argo-server
DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" >/dev/null 2>&1 && pwd )"
kubectl apply -f https://raw.githubusercontent.com/kubernetes/ingress-nginx/controller-v0.44.0/deploy/static/provider/kind/deploy.yaml
kubectl wait --namespace ingress-nginx \
  --for=condition=ready pod \
  --selector=app.kubernetes.io/component=controller \
  --timeout=90s

kubectl apply -n argo -f https://github.com/argoproj/argo-workflows/releases/download/v3.4.4/install.yaml
kubectl apply -f $DIR/argo/ingress.yaml
kubectl create rolebinding argo-server-admin \
  --clusterrole=cluster-admin \
  --serviceaccount=argo-server:default \
  --namespace=default
kubectl apply -f $DIR/argo/workflow-executor.yaml

# Makes live easy for workflows, no need to specify a seperate service account
kubectl create rolebinding default-admin \
  --clusterrole=cluster-admin \
  --serviceaccount=default:default \
  --namespace=default