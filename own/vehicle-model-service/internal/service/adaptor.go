package service

import (
	"context"

	"github.com/gogf/gf/v2/frame/g"
	"gitlab.senseauto.com/beacon/app/vehicle-model-service/internal/model/entity"
)

type IAdaptor interface {
	StartAdaptor(ctx context.Context, p *entity.AdaptorParam) error
	StopAdaptor(ctx context.Context, p *entity.AdaptorParam) error
}

var localAdaptor IAdaptor

func Adaptor() IAdaptor {
	if localAdaptor == nil {
		g.Log().Line().Panic(context.Background(), "implement not found for interface IAdaptor, forgot register?")
	}

	return localAdaptor
}

func RegisterAdaptor(a IAdaptor) {
	localAdaptor = a
}
