package Trie

import "testing"

func TestTrie(t *testing.T) {
	trie := NewTrie()
	trie.Insert("hello")
	trie.Insert("world")
	trie.Insert("中国")
	if trie.Size() != 3 {
		t.Fatalf("Failed to get trie size, got %d, but want %d", trie.Size(), 3)
	}
	if !trie.Exist("hello") {
		t.Fatalf("hello should exist in trie")
	}
	if trie.Exist("zhong") {
		t.Fatalf("zhong should not exist in trie")
	}
	trie.Insert("hello")
	if trie.Size() != 3 {
		t.Fatalf("trie size should stay unchanged")
	}
	t.Logf("all trie keys: %v", trie.Keys())
}
