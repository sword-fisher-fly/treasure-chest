
## Cert-Service

```
# build image
go mod vendor
make -f beacon/Makefile image

# build helm-install to generate deploy yaml in the directory test
mkdir -p ../../infra
pushd ../../infra
git clone https://gitlab.senseauto.com/beacon/infra/common-chart.git
popd
make -f beacon/Makefile helm-install
make 
```
