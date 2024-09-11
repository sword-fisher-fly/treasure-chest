package sms

import (
	"context"
	"encoding/json"
	"fmt"

	"github.com/aliyun/alibaba-cloud-sdk-go/services/dysmsapi"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

type MessageInfo struct {
	ContentID    string `mapstructure:"content_id"`
	ContentParam string `mapstructure:"content_param"`
	SignName     string `mapstructure:"sign_name"`
}

type Client interface {
	SendMessage(mobile string, message MessageInfo) (interface{}, error)
}

func NewClient(ctx context.Context, cfg Config) Client {
	logger := cmlog.Extract(ctx)

	if cfg.Mock {
		return &mockClient{}
	}

	mergedCfg, err := cfg.MergeEnvs()
	if err != nil {
		logger.Panic(err)
	}

	client, err := dysmsapi.NewClientWithAccessKey(
		mergedCfg.RegionID,
		mergedCfg.AccessKey,
		mergedCfg.AccessSecret,
	)
	if err != nil {
		logger.Panic(err)
	}

	return &aliClient{
		client: client,
	}
}

type mockClient struct{}

func (c *mockClient) SendMessage(_ string, _ MessageInfo) (interface{}, error) {
	return "mock send sms", nil
}

type aliClient struct {
	client *dysmsapi.Client
}

func (c *aliClient) SendMessage(mobile string, message MessageInfo) (interface{}, error) {
	request := dysmsapi.CreateSendSmsRequest()
	request.Scheme = "https"
	request.PhoneNumbers = mobile
	request.SignName = message.SignName
	request.TemplateCode = message.ContentID
	request.TemplateParam = message.ContentParam

	response, err := c.client.SendSms(request)
	if err != nil {
		return nil, err
	}

	var respBody = struct {
		Message   string `json:"Message"`
		RequestID string `json:"RequestId"`
		BizID     string `json:"BizId"`
		Code      string `json:"Code"`
	}{}

	if err := json.Unmarshal([]byte(response.GetHttpContentString()), &respBody); err != nil {
		return nil, err
	}

	if respBody.Code != "OK" {
		return nil, fmt.Errorf("request id:[%v], fail to send sms to [%v], due to [%v], code: [%v]",
			respBody.RequestID,
			mobile,
			respBody.Message,
			respBody.Code,
		)
	}

	return respBody.RequestID, nil
}
