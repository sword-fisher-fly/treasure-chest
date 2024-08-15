package Classic

type TrieNode struct {
	isWord   bool
	children map[rune]*TrieNode
}

type Trie struct {
	root *TrieNode
	size int
}

func InitTrie() *Trie {
	return &Trie{root: newTrieNode(), size: 0}
}

func newTrieNode() *TrieNode {
	return &TrieNode{
		children: make(map[rune]*TrieNode),
		isWord:   false,
	}
}

func (t *Trie) InsertWord(key string) {
	if t == nil {
		panic("Trie is nil")
	}
	curNode := t.root
	for _, v := range key {
		if curNode.children[v] == nil {
			curNode.children[v] = newTrieNode()
		}
		curNode = curNode.children[v]
	}
	if !curNode.isWord {
		curNode.isWord = true
		t.size++
	}
}

func (t *Trie) SearchWord(key string) bool {
	if t == nil {
		return false
	}

	curNode := t.root
	for _, v := range key {
		if _, ok := curNode.children[v]; !ok {
			break
		}
		curNode = curNode.children[v]
	}

	return curNode.isWord
}

func (t *Trie) Words() []string {
	if t == nil {
		return []string{}
	}
	curNode := t.root
	var res []string
	dfsTrieWords(curNode, "", &res)
	return res
}

func dfsTrieWords(node *TrieNode, temp string, res *[]string) {
	if node.isWord {
		*res = append(*res, temp)
		return
	}

	for child := range node.children {
		dfsTrieWords(node.children[child], temp+string(child), res)
	}
}
