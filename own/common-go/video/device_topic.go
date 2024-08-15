package video

import (
	"fmt"
	"net/url"
	"strings"
)

const (
	CfgDeviceRoot = "/device"
	CfgTopic      = "topic"
	CfgSubscriber = "subscriber"
	CfgPublisher  = "publisher"
)

type DeviceTopicPath struct {
	DeviceID uint64
	DeviceSN string
	Topic    string
}

func NewDeviceTopicPath(path string) *DeviceTopicPath {
	splits := strings.SplitN(strings.TrimPrefix(path, "/"), "/", 2)

	deviceTopicPath := &DeviceTopicPath{}

	if len(splits) != 2 {
		return deviceTopicPath
	}

	deviceTopicPath.DeviceSN = splits[0]
	deviceTopicPath.Topic = strings.Join([]string{"/", splits[1]}, "")

	return deviceTopicPath
}

func CreateTopicPath(deviceSN string, topic string) (string, error) {
	topic, err := url.QueryUnescape(topic)
	if err != nil {
		return "", err
	}

	return strings.Join([]string{
		"",
		deviceSN,
		strings.TrimPrefix(topic, "/"),
	}, "/"), err
}

// GetTopicPath 生成以下格式的字符串 device/[device-sn]/topic/[topic]
func (p *DeviceTopicPath) GetTopicPath() string {
	return strings.Join([]string{
		CfgDeviceRoot,
		p.DeviceSN,
		CfgTopic,
		url.QueryEscape(p.Topic),
	}, "/")
}

// GetTopicSubscriber 生成以下格式的字符串 /device/[device-sn]/topic/[topic]/subscriber
func (p *DeviceTopicPath) GetTopicSubscriber() string {
	return strings.Join([]string{p.GetTopicPath(), CfgSubscriber}, "/")
}

// GetTopicPublisher 生成以下格式的字符串 /device/[device-sn]/topic/[topic]/publisher
func (p *DeviceTopicPath) GetTopicPublisher() string {
	return strings.Join([]string{p.GetTopicPath(), CfgPublisher}, "/")
}

// GetDeviceSNPath 生成以下格式的字符串 /[device-sn]/[topic]
func (p *DeviceTopicPath) GetDeviceSNPath() string {
	return fmt.Sprintf("/%s", strings.Join([]string{p.DeviceSN, strings.TrimPrefix(p.Topic, "/")}, "/"))
}
