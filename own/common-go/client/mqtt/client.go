package mqtt

import (
	"context"
	"fmt"
	"time"

	mqtt "github.com/eclipse/paho.mqtt.golang"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

func NewClient(ctx context.Context, cfg Config, customOpts *CustomOptions) mqtt.Client {
	logger := cmlog.Extract(ctx)

	cfg = cfg.MergeEnvs(customOpts.EnvMapper)

	if customOpts.OnMessageHandler == nil {
		customOpts.OnMessageHandler = func(client mqtt.Client, msg mqtt.Message) {
			logger.Infof("Publish message %s on topic: %s\n", msg.Payload(), msg.Topic())
		}
	}

	if customOpts.OnConnectHandler == nil {
		customOpts.OnConnectHandler = func(client mqtt.Client) {
			logger.Info("Connected")
		}
	}

	if customOpts.OnReconnectHandler == nil {
		customOpts.OnReconnectHandler = func(client mqtt.Client, options *mqtt.ClientOptions) {
			logger.Info("Reconnecting")
		}
	}

	if customOpts.OnConnectionLostHandler == nil {
		customOpts.OnConnectionLostHandler = func(client mqtt.Client, err error) {
			logger.Infof("Connect lost: %v", err)
		}
	}

	proto := "ssl"
	if cfg.Insecure {
		proto = "tcp"
	}

	opts := mqtt.NewClientOptions()
	opts.AddBroker(fmt.Sprintf("%s://%s:%d", proto, cfg.Broker, cfg.Port))
	opts.SetClientID(cfg.ClientID)
	opts.SetUsername(cfg.Username)
	opts.SetPassword(cfg.Password)
	opts.SetCleanSession(!cfg.ReservedSession)
	opts.SetWriteTimeout(time.Second * time.Duration(cfg.WriteTimeout))

	opts.SetDefaultPublishHandler(customOpts.OnMessageHandler)
	opts.SetOnConnectHandler(customOpts.OnConnectHandler)
	opts.SetConnectionLostHandler(customOpts.OnConnectionLostHandler)
	opts.SetReconnectingHandler(customOpts.OnReconnectHandler)

	mqttClient := mqtt.NewClient(opts)
	if token := mqttClient.Connect(); token.Wait() && token.Error() != nil {
		logger.Panicf("fail to connect emqx: %v", token.Error())
	}

	return mqttClient
}
