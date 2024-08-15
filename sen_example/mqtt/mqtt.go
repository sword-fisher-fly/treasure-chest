package main

import (
	"crypto/tls"
	"crypto/x509"
	"fmt"
	"io/ioutil"
	"log"
	"time"

	mqtt "github.com/eclipse/paho.mqtt.golang"
)

const (
	CLIENT_CERT = "cert/client.crt"
	CLIENT_KEY  = "cert/client.key"
	CA_CERT     = "cert/ca.crt"

	defaultBroker   = "10.198.65.93"
	defaultPort     = 32004
	defaultUserName = ""
	defaultPassword = ""
	defaultClientID = "MEC202206022000000701999_1658382610000"
)

type Config struct {
	Broker          string
	Port            uint64
	Insecure        bool
	Username        string
	Password        string
	ClientID        string `mapstructure:"client_id"`
	WriteTimeout    int64  `mapstructure:"write_timeout"`
	ReservedSession bool   `mapstructure:"reserved_session"`
}

type CustomOptions struct {
	EnvMapper               EnvMapper
	OnMessageHandler        mqtt.MessageHandler
	OnConnectHandler        mqtt.OnConnectHandler
	OnConnectionLostHandler mqtt.ConnectionLostHandler
	OnReconnectHandler      mqtt.ReconnectHandler
}

type EnvMapper struct {
	Username string
	Password string
}

func buildTLSConfig() *tls.Config {
	cert, err := tls.LoadX509KeyPair(CLIENT_CERT, CLIENT_KEY)
	if err != nil {
		panic(err)
	}

	clientCertPool := x509.NewCertPool()
	certBytes, err := ioutil.ReadFile(CA_CERT)
	if err != nil {
		panic("unable to read ca.crt")
	}

	ok := clientCertPool.AppendCertsFromPEM(certBytes)
	if !ok {
		panic("failed to parse root certificate")
	}

	conf := &tls.Config{
		RootCAs:      clientCertPool,
		Certificates: []tls.Certificate{cert},
	}

	return conf
}

var defaultConfig = &Config{
	Broker:       defaultBroker,
	Port:         defaultPort,
	Insecure:     false,
	Username:     defaultUserName,
	Password:     defaultPassword,
	ClientID:     defaultClientID,
	WriteTimeout: 2,
}

func NewMqttClient() mqtt.Client {
	cfg := defaultConfig
	customOpts := &CustomOptions{}
	if customOpts.OnMessageHandler == nil {
		customOpts.OnMessageHandler = func(client mqtt.Client, msg mqtt.Message) {
			log.Printf("Publish message %s on topic: %s\n", msg.Payload(), msg.Topic())
		}
	}

	if customOpts.OnConnectHandler == nil {
		customOpts.OnConnectHandler = func(client mqtt.Client) {
			log.Printf("Connected")
		}
	}

	if customOpts.OnReconnectHandler == nil {
		customOpts.OnReconnectHandler = func(client mqtt.Client, options *mqtt.ClientOptions) {
			log.Printf("Reconnecting")
		}
	}

	if customOpts.OnConnectionLostHandler == nil {
		customOpts.OnConnectionLostHandler = func(client mqtt.Client, err error) {
			log.Printf("Connect lost: %v", err)
		}
	}

	proto := "ssl"
	opts := mqtt.NewClientOptions()
	opts.AddBroker(fmt.Sprintf("%s://%s:%d", proto, cfg.Broker, cfg.Port))
	opts.SetClientID(cfg.ClientID)
	//opts.SetUsername(cfg.Username)
	//opts.SetPassword(cfg.Password)
	opts.SetCleanSession(!cfg.ReservedSession)
	opts.SetWriteTimeout(time.Second * time.Duration(cfg.WriteTimeout))

	opts.SetDefaultPublishHandler(customOpts.OnMessageHandler)
	opts.SetOnConnectHandler(customOpts.OnConnectHandler)
	opts.SetConnectionLostHandler(customOpts.OnConnectionLostHandler)
	opts.SetReconnectingHandler(customOpts.OnReconnectHandler)
	opts.SetTLSConfig(buildTLSConfig())

	mqttClient := mqtt.NewClient(opts)
	if token := mqttClient.Connect(); token.Wait() && token.Error() != nil {
		panic(token.Error())
	}
	return mqttClient

}

func main() {
	client := NewMqttClient()
	const (
		//TOPIC          = "sensetime/v1/mec/{}/traffic-data/up"
		//TOPIC          = "sensetime/v1/mec/{}/run-state/up"
		TOPIC          = "sensetime/v1/mec/MEC202206022000000701999/basic-info/up"
		QOS            = byte(1)
		RETAIN         = true
		PAYLOAD        = ``
		SLEEP_INTERVAL = 50 * time.Millisecond
	)

	var count int
	for {
		token := client.Publish(TOPIC, QOS, RETAIN, PAYLOAD)
		time.Sleep(SLEEP_INTERVAL)
		fmt.Printf("token: %v, count=%d\n", token.Error(), count)
		count++
	}
}
