package LRU

import (
	"fmt"
	"testing"
)

func initLRUCache() *LRUCache {
	lc := NewLRUCache(10)
	for i := 1; i <= 10; i++ {
		lc.Set(fmt.Sprintf("key_%d", i), fmt.Sprintf("val_%d", i))
	}
	return lc
}

func TestLRUCache_Get(t *testing.T) {
	lc := initLRUCache()
	defer lc.Clean()
	for i := 1; i <= 10; i++ {
		v, ok := lc.Get(fmt.Sprintf("key_%d", i))
		if !ok || v != fmt.Sprintf("val_%d", i) {
			t.Fatalf("got value of %s is %s, but want %s", fmt.Sprintf("key_%d", i), v, fmt.Sprintf("val_%d", i))
		}
	}
}

func TestLRUCache_Len(t *testing.T) {
	lc := NewLRUCache(10)
	for i := 1; i <= 10; i++ {
		lc.Set(fmt.Sprintf("key_%d", i), fmt.Sprintf("val_%d", i))
		if lc.Len() != i {
			t.Fatalf("LRU cache len got %d, but want %d", lc.Len(), i)
		}
	}
}

func TestLRUCache_Set(t *testing.T) {
	lc := initLRUCache()
	defer lc.Clean()
	lc.Set("key_1", "val_1_1")
	v, ok := lc.Get("key_1")
	if !ok || v != "val_1_1" {
		t.Fatalf("update %s's value to %s, but got %s", "key_1", "val_1_1", v)
	}
	lc.Set("key_11", "val_11")
	v, ok = lc.Get("key_11")
	if !ok || v != "val_11" {
		t.Fatalf("update %s's value to %s, but got %s", "key_1", "val_11", v)
	}

	keys1 := lc.KeysFromNewest()
	t.Logf("keys from newest to oldest is %v", keys1)

	keys2 := lc.KeysFromOldest()
	for i := 0; i < lc.Len(); i++ {
		if keys1[i] != keys2[lc.Len()-1-i] {
			t.Fatalf("key1: %s, key2: %s, both of them should be equal", keys1[i], keys2[lc.Len()-1])
		}
	}
	t.Logf("keys from oldest to newest is %v", keys2)

}
