package Trie

type TrieNode struct {
	isWord bool
	child  map[rune]*TrieNode
}

type Trie struct {
	root *TrieNode
	size int
}

func newTrieNode() *TrieNode {
	return &TrieNode{
		isWord: false,
		child:  make(map[rune]*TrieNode),
	}
}

func NewTrie() *Trie {
	return &Trie{
		root: newTrieNode(),
		size: 0,
	}
}

func (t *Trie) Size() int {
	return t.size
}

func (t *Trie) Insert(key string) {
	curNode := t.root
	for _, k := range key {
		if curNode.child[k] == nil {
			curNode.child[k] = newTrieNode()
		}
		curNode = curNode.child[k]
	}
	if !curNode.isWord {
		curNode.isWord = true
		t.size++
	}
}

func (t *Trie) Exist(key string) bool {
	curNode := t.root
	for _, k := range key {
		if _, ok := curNode.child[k]; !ok {
			return false
		}
		curNode = curNode.child[k]
	}
	if !curNode.isWord {
		return false
	}
	return true
}

func (t *Trie) Keys() []string {
	if t.Size() == 0 {
		return nil
	}
	curNode := t.root
	res := make([]string, 0, t.Size())
	dfs(curNode, "", &res)
	return res
}

func dfs(node *TrieNode, path string, res *[]string) {
	if node.isWord {
		*res = append(*res, path)
		return
	}
	for k, v := range node.child {
		dfs(v, path+string(k), res)
	}
}
