package cache

import (
	"context"
	"sync"
)

type ctxMarker struct{}

var (
	ctxMarkerKey = &ctxMarker{}
)

type GroupEvent struct {
	Name string
	Arg  interface{}
	Arg2 interface{}
}

type GroupInfo struct {
	id        uint64
	symMu     sync.RWMutex
	objIDs    []interface{}
	evtMu     sync.Mutex
	evtClosed bool
	evt       chan<- GroupEvent
}

func NewGroupInfo(id uint64, objIDs []interface{}, evt chan<- GroupEvent) *GroupInfo {
	return &GroupInfo{
		id:        id,
		objIDs:    objIDs,
		evtClosed: false,
		evt:       evt,
	}
}

func (gi *GroupInfo) GetID() uint64 {
	return gi.id
}

func (gi *GroupInfo) GetObjIDs() []interface{} {
	gi.symMu.RLock()
	defer gi.symMu.RUnlock()

	targetIDs := make([]interface{}, len(gi.objIDs))
	copy(targetIDs, gi.objIDs)

	return targetIDs
}

func (gi *GroupInfo) GetObjCount() int {
	gi.symMu.RLock()
	defer gi.symMu.RUnlock()

	return len(gi.objIDs)
}

func (gi *GroupInfo) AppendObj(objID interface{}) int {
	gi.symMu.Lock()
	defer gi.symMu.Unlock()

	gi.objIDs = append(gi.objIDs, objID)

	return len(gi.objIDs)
}

func (gi *GroupInfo) RemoveObj(objID interface{}) int {
	gi.symMu.Lock()
	defer gi.symMu.Unlock()

	targetIDs := make([]interface{}, 0)

	for _, id := range gi.objIDs {
		if id != objID {
			targetIDs = append(targetIDs, id)
		}
	}

	gi.objIDs = targetIDs

	return len(gi.objIDs)
}

func (gi *GroupInfo) SendEvent(evt GroupEvent) {
	gi.evtMu.Lock()
	defer gi.evtMu.Unlock()

	if !gi.evtClosed {
		gi.evt <- evt
	}
}

func (gi *GroupInfo) CloseEvent() {
	gi.evtMu.Lock()
	defer gi.evtMu.Unlock()

	gi.evtClosed = true
	close(gi.evt)
}

func (gi *GroupInfo) extract(ctx context.Context) uint64 {
	i, ok := ctx.Value(ctxMarkerKey).(uint64)
	if !ok {
		return 0
	}

	return i
}

func (gi *GroupInfo) inject(ctx context.Context) context.Context {
	return context.WithValue(ctx, ctxMarkerKey, gi.id)
}
