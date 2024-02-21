## Reference https://www.cnblogs.com/l-hh/p/15876996.html

## Install argo resource
kubectl create ns argo
kubectl apply -n argo -f https://raw.githubusercontent.com/argoproj/argo-workflows/master/manifests/quick-start-postgres.yaml
kubectl get all -n argo

kubectl edit svc argo-server -n argo


## Install argo binary command
curl -sLO https://github.com/argoproj/argo/releases/download/v3.0.2/argo-linux-amd64.gz
gunzip argo-linux-amd64.gz
chmod +x argo-linux-amd64
mv ./argo-linux-amd64 /usr/local/bin/argo
argo version


## Port-forward, nodeport service does not work
kubectl -n argo port-forward deployment/argo-server 2746:2746

argo submit -n argo --watch https://raw.githubusercontent.com/argoproj/argo-workflows/master/examples/hello-world.yaml
# -n argo 指定命名空间
