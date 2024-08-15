package cache

import (
	"context"
	"runtime/debug"
	"sync"
	"time"

	"gitlab.senseauto.com/beacon/app/common-go/lib/genid"
	cmlog "gitlab.senseauto.com/beacon/app/common-go/log"
)

const (
	EvtReceiveData = "receive_data"
)

type RoutineFunc func(ctx context.Context, evt <-chan GroupEvent)

type BaseCacheConfig struct {
	MaxDevicePerGroup uint32 `mapstructure:"max_device_per_group"`
	NoGroup           bool   `mapstructure:"no_group"`
}

type BaseCache struct {
	logger      cmlog.Logger
	routineFunc RoutineFunc

	baseConfig BaseCacheConfig

	objGroups  sync.Map // map[<T>]uint64 设备和组的映射关系
	groupInfos sync.Map // map[uint64]*GroupInfo 组的信息
}

func NewBaseCache(ctx context.Context, routine RoutineFunc, config BaseCacheConfig) *BaseCache {
	return &BaseCache{
		logger:      cmlog.Extract(ctx),
		routineFunc: routine,
		baseConfig:  config,
	}
}

func (c *BaseCache) Receive(ctx context.Context, key interface{}, data interface{}) error {
	logger := cmlog.Extract(ctx)
	newGroup := false

	groupInfo, _ := c.getObjGroup(key)
	if groupInfo == nil {
		// 如果设备是第一次收到，就从当前组里查看是不是有空闲的组可用
		groupInfo = c.selectGroupInfo()
		if groupInfo == nil {
			// 如果找不到任何空闲的组，就新建一个组
			newGroup = true
		} else {
			logger.Debugf("obj [%v] join group [%v]", key, groupInfo.id)

			groupInfo.AppendObj(key)
			c.objGroups.Store(key, groupInfo.id)
		}
	}

	if newGroup {
		groupID, err := genid.NextID()
		if err != nil {
			return err
		}

		logger.Debugf("obj [%v] create a group [%v]", key, groupID)

		channel := make(chan GroupEvent, 1024)
		groupInfo = NewGroupInfo(groupID, []interface{}{key}, channel)
		c.groupInfos.Store(groupID, groupInfo)
		c.objGroups.Store(key, groupID)

		newCtx := groupInfo.inject(ctx)

		var cacheRoutine func(ctx context.Context, evt <-chan GroupEvent)

		cacheRoutine = func(ctx context.Context, evt <-chan GroupEvent) {
			logger := cmlog.Extract(ctx)
			groupID := (&GroupInfo{}).extract(ctx)
			logger.Infof("cache routine for group [%v] is opened", groupID)

			defer func() {
				logger.Infof("cache routine for group [%v] is closed", groupID)

				if err := recover(); err != nil {
					logger.Errorf("%v\nstacktrace from panic: %v\n", err, string(debug.Stack()))

					// 重新启动一个协程
					go cacheRoutine(ctx, channel)
				}
			}()

			c.routineFunc(ctx, evt)
		}

		go cacheRoutine(newCtx, channel)
	}

	groupInfo.SendEvent(GroupEvent{Name: EvtReceiveData, Arg: data})

	return nil
}

func (c *BaseCache) AddGroupCron(cronKey string, interval time.Duration, doneFunc func(group *sync.WaitGroup)) {
	c.AddCron(cronKey, interval, func() {
		var wg sync.WaitGroup

		c.groupInfos.Range(func(key, value interface{}) bool {
			wg.Add(1)

			groupInfo := value.(*GroupInfo)
			groupInfo.SendEvent(GroupEvent{Name: cronKey, Arg: groupInfo, Arg2: &wg})

			return true
		})

		if doneFunc != nil {
			doneFunc(&wg)
		}
	})
}

func (c *BaseCache) AddCron(cronKey string, interval time.Duration, f func()) {
	go func() {
		c.logger.Infof("crone %s routine is opened", cronKey)

		defer func() {
			c.logger.Infof("crone %s routine is closed", cronKey)
		}()

		t := time.NewTicker(interval)
		for range t.C {
			f()
		}
	}()
}

func (c *BaseCache) getObjGroup(key interface{}) (*GroupInfo, bool) {
	cacheID, ok := c.objGroups.Load(key)
	if !ok {
		return nil, false
	}

	groupID := cacheID.(uint64)
	if groupID == 0 {
		return nil, false
	}

	cacheInfo, ok := c.groupInfos.Load(groupID)
	if !ok {
		return nil, false
	}

	return cacheInfo.(*GroupInfo), true
}

func (c *BaseCache) selectGroupInfo() *GroupInfo {
	var selectedGroupInfo *GroupInfo

	c.groupInfos.Range(func(key, value interface{}) bool {
		groupInfo := value.(*GroupInfo)
		objCnt := groupInfo.GetObjCount()

		if c.baseConfig.NoGroup {
			selectedGroupInfo = groupInfo
			return false
		}

		if uint32(objCnt) < c.baseConfig.MaxDevicePerGroup {
			selectedGroupInfo = groupInfo
			return false
		}

		return true
	})

	return selectedGroupInfo
}

func (c *BaseCache) DeleteObjFromGroup(key interface{}) {
	groupInfo, _ := c.getObjGroup(key)
	if groupInfo != nil {
		objCnt := groupInfo.RemoveObj(key)
		if objCnt == 0 {
			c.groupInfos.Delete(groupInfo.id)
			groupInfo.CloseEvent()
		}
	}

	c.objGroups.Delete(key)
}

func (c *BaseCache) DebugGroupInfos() {
	totalCnt := 0

	c.groupInfos.Range(func(key, value interface{}) bool {
		groupInfo := value.(*GroupInfo)
		objCount := groupInfo.GetObjCount()
		totalCnt += objCount
		c.logger.Debugf("group id: %d, member count: %d", groupInfo.id, objCount)

		return true
	})

	c.logger.Debugf("total member count: %d", totalCnt)
}
