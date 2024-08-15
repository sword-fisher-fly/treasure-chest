package cache

import (
	"context"
	"math"
	"testing"

	"github.com/stretchr/testify/require"
	"gitlab.senseauto.com/beacon/app/common-go/lib/genid"
)

func TestBaseCache_Receive(t *testing.T) {
	ctx := context.Background()
	genid.Setup(ctx, "127.0.0.1")

	baseCfg := BaseCacheConfig{
		MaxDevicePerGroup: 2,
	}
	cache1 := createCache(ctx, baseCfg)

	otherCfg := BaseCacheConfig{
		MaxDevicePerGroup: 2,
		NoGroup:           true,
	}
	cache2 := createCache(ctx, otherCfg)

	allKeys := []int{1, 2, 3}
	expectedGroupNum := int(math.Ceil(float64(len(allKeys)) / float64(baseCfg.MaxDevicePerGroup)))

	for _, key := range allKeys {
		_ = cache1.Receive(ctx, key, struct{}{})
		_ = cache2.Receive(ctx, key, struct{}{})
	}

	realGroupNum1 := 0
	realGroupNum2 := 0

	cache1.groupInfos.Range(func(key, value interface{}) bool {
		realGroupNum1++
		return true
	})

	cache2.groupInfos.Range(func(key, value interface{}) bool {
		realGroupNum2++
		return true
	})

	require.Equal(t, expectedGroupNum, realGroupNum1)
	require.Equal(t, 1, realGroupNum2)
}

func createCache(ctx context.Context, cfg BaseCacheConfig) *BaseCache {
	return NewBaseCache(ctx,
		func(ctx context.Context, evt <-chan GroupEvent) {
			for {
				evtData, ok := <-evt
				if !ok {
					return
				}

				switch evtData.Name {
				case EvtReceiveData:
					// TODO
				default:
					// TODO
				}
			}
		},
		cfg,
	)
}
