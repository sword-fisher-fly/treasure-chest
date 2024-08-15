package LRU

import (
	"container/list"
	"sync"
)

type entry struct {
	key string
	val string
}

type LRUCache struct {
	mu       sync.RWMutex
	nodeList *list.List
	nodeMap  map[string]*list.Element
	size     int
}

func NewLRUCache(size int) *LRUCache {
	return &LRUCache{
		nodeList: list.New(),
		nodeMap:  make(map[string]*list.Element, size),
		size:     size,
	}
}

func (lc *LRUCache) Len() int {
	return lc.nodeList.Len()
}

func (lc *LRUCache) Get(key string) (string, bool) {
	lc.mu.RLock()
	defer lc.mu.RUnlock()
	if v, ok := lc.nodeMap[key]; ok {
		lc.nodeList.MoveToFront(v)
		if v.Value.(*entry) == nil {
			return "", false
		}
		return v.Value.(*entry).val, true
	}
	return "", false
}

func (lc *LRUCache) Set(key string, val string) {
	lc.mu.Lock()
	defer lc.mu.Unlock()
	if v, ok := lc.nodeMap[key]; ok {
		v.Value.(*entry).val = val
		lc.nodeList.MoveToFront(lc.nodeMap[key])
		lc.nodeMap[key] = lc.nodeList.Front()
		return

	}
	if lc.Len() == lc.size {
		tmp := lc.nodeList.Back().Value.(*entry)
		delete(lc.nodeMap, tmp.key)
		lc.nodeList.Remove(lc.nodeList.Back())
	}
	lc.nodeList.PushFront(&entry{key, val})
	lc.nodeMap[key] = lc.nodeList.Front()

}

func (lc *LRUCache) KeysFromNewest() []string {
	return lc.keys(false)
}

func (lc *LRUCache) KeysFromOldest() []string {
	return lc.keys(true)
}

// direction:
//     1: from oldest to newest
//     0: from newest to oldest
func (lc *LRUCache) keys(direction bool) []string {
	keys := make([]string, lc.nodeList.Len())
	i := 0
	if direction {
		for ele := lc.nodeList.Back(); ele != nil; ele = ele.Prev() {
			keys[i] = ele.Value.(*entry).key
			i++
		}
	} else {
		for ele := lc.nodeList.Front(); ele != nil; ele = ele.Next() {
			keys[i] = ele.Value.(*entry).key
			i++
		}
	}
	return keys
}

func (lc *LRUCache) Clean() {
	for k := range lc.nodeMap {
		delete(lc.nodeMap, k)
	}
	lc.nodeList.Init()
}