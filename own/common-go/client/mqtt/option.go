package mqtt

import mqtt "github.com/eclipse/paho.mqtt.golang"

type CustomOptions struct {
	EnvMapper               EnvMapper
	OnMessageHandler        mqtt.MessageHandler
	OnConnectHandler        mqtt.OnConnectHandler
	OnConnectionLostHandler mqtt.ConnectionLostHandler
	OnReconnectHandler      mqtt.ReconnectHandler
}

type EnvMapper struct {
	Broker   string
	Port     string
	Username string
	Password string
}

var DefaultEnvMapper = EnvMapper{
	Broker:   "MQTT_BROKER",
	Port:     "MQTT_PORT",
	Username: "MQTT_USERNAME",
	Password: "MQTT_PASSWORD",
}

func WithMqttEnvMapper(m EnvMapper) func(opts *CustomOptions) {
	return func(opts *CustomOptions) {
		opts.EnvMapper = m
	}
}

func WithMessageHandler(handler mqtt.MessageHandler) func(opts *CustomOptions) {
	return func(opts *CustomOptions) {
		opts.OnMessageHandler = handler
	}
}

func WithConnectHandler(handler mqtt.OnConnectHandler) func(opts *CustomOptions) {
	return func(opts *CustomOptions) {
		opts.OnConnectHandler = handler
	}
}

func WithReconnectHandler(handler mqtt.ReconnectHandler) func(opts *CustomOptions) {
	return func(opts *CustomOptions) {
		opts.OnReconnectHandler = handler
	}
}

func WithConnectionLostHandler(handler mqtt.ConnectionLostHandler) func(opts *CustomOptions) {
	return func(opts *CustomOptions) {
		opts.OnConnectionLostHandler = handler
	}
}
