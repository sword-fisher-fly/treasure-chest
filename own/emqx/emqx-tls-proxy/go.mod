module gitlab.senseauto.com/beacon/app/emqx-tls-proxy

go 1.16

require (
	github.com/eclipse/paho.mqtt.golang v1.3.5
	github.com/spf13/cobra v1.2.1
	github.com/stretchr/testify v1.7.0
	gitlab.senseauto.com/beacon/app/common-go v0.0.0-20220615095436-445d713524ca
	golang.org/x/crypto v0.0.0-20220128200615-198e4374d7ed
)

replace (
	gitlab.senseauto.com/beacon/app/common-go => gitlab.senseauto.com/beacon/app/common-go.git v0.0.0-20220615095436-445d713524ca
	gitlab.senseauto.com/beacon/app/proto => gitlab.senseauto.com/beacon/app/proto.git v0.0.0-20220615095517-fbabd3fb31c9
)
