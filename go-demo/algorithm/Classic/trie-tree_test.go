package Classic

import "testing"

func TestTrie(t *testing.T) {
	type searchItem struct {
		word string
		expected bool
	}
	testcases := []struct{
		words []string
		search []searchItem
		expected []string
	}{
		{
			words: []string{"I", "fuck", "the", "word"},
			search: []searchItem{
				{"I", true},
				{"you", false},
				{"the", true},
			},

			expected: []string{"I", "fuck", "the", "word"},
		},
		{
			words: []string{"我爱中国", "我爱小宝"},
			search: []searchItem{
				{"我爱", false},
				{"我爱中国", true},
			},
			expected: []string{"我爱中国", "我爱小宝"},
		},
	}

	for _, tc := range testcases {
		trie := InitTrie()
		for _, word := range tc.words {
			trie.InsertWord(word)
		}
		for _, c := range tc.search {
			res := trie.SearchWord(c.word)
			if res != c.expected {
				t.Fatalf("Failed to search word `%s` in the trie %v, got %t, but want %t", c.word, tc.words, res, c.expected)
			}
		}

		t.Logf("Trie all words: %v", trie.Words())
	}
}
