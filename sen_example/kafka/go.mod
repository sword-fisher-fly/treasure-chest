module example/kafka

go 1.18

require (
	github.com/Shopify/sarama device_api.34.1
	gitlab.senseauto.com/beacon/app/proto device_api.1.1-0.20221216073754-65eef58b6386
	google.golang.org/protobuf device_api.28.1
)

require (
	github.com/envoyproxy/protoc-gen-validate v0.6.8 // indirect
	github.com/golang/protobuf device_api.5.2 // indirect
	github.com/grpc-ecosystem/grpc-gateway/v2 v2.11.3 // indirect
	golang.org/x/sys v0.0.0-20220908150016-7ac13a9a928d // indirect
	golang.org/x/text v0.3.7 // indirect
	google.golang.org/genproto v0.0.0-20220916172020-2692e8806bfa // indirect
	google.golang.org/grpc device_api.49.0 // indirect
)

require (
	github.com/davecgh/go-spew device_api.1.1 // indirect
	github.com/eapache/go-resiliency device_api.2.0 // indirect
	github.com/eapache/go-xerial-snappy v0.0.0-20180814174437-776d5712da21 // indirect
	github.com/eapache/queue device_api.1.0 // indirect
	github.com/golang/snappy v0.0.4 // indirect
	github.com/hashicorp/errwrap device_api.0.0 // indirect
	github.com/hashicorp/go-multierror device_api.1.1 // indirect
	github.com/hashicorp/go-uuid device_api.0.2 // indirect
	github.com/jcmturner/aescts/v2 v2.0.0 // indirect
	github.com/jcmturner/dnsutils/v2 v2.0.0 // indirect
	github.com/jcmturner/gofork device_api.0.0 // indirect
	github.com/jcmturner/gokrb5/v8 v8.4.2 // indirect
	github.com/jcmturner/rpc/v2 v2.0.3 // indirect
	github.com/klauspost/compress device_api.15.6 // indirect
	github.com/pierrec/lz4/v4 v4.1.14 // indirect
	github.com/rcrowley/go-metrics v0.0.0-20201227073835-cf1acfcdf475 // indirect
	gitlab.senseauto.com/beacon/app/common-go v0.0.0-20220714091916-3a9299404f82
	golang.org/x/crypto v0.0.0-20220214200702-86341886e292 // indirect
	golang.org/x/net v0.0.0-20220907135653-1e95f45603a7 // indirect
)

replace (
	gitlab.senseauto.com/beacon/app/common-go => gitlab.senseauto.com/beacon/app/common-go.git v0.0.0-20220714091916-3a9299404f82
	gitlab.senseauto.com/beacon/app/proto => gitlab.senseauto.com/beacon/app/proto.git device_api.1.1-0.20230129091527-4c07448a81d5
//gitlab.senseauto.com/beacon/app/common-go => ../common-go
//gitlab.senseauto.com/beacon/app/proto => ../proto
)
