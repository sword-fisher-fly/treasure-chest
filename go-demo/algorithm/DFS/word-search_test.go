package DFS

import "testing"

func TestExistWord(t *testing.T) {
	board := [][]rune{
		{'A', 'B', 'C', 'E'},
		{'S', 'F', 'C', 'S'},
		{'A', 'D', 'E', 'E'},
	}

	testcases := []struct {
		board    [][]rune
		word     string
		expected bool
	}{
		{board, "ABCCED", true},
		{board, "SEE", true},
		{board, "ABCB", false},
	}

	for _, tc := range testcases {
		res := ExistWord(tc.board, tc.word)
		if res != tc.expected {
			t.Fatalf("Failed to judge if exist word or not, got %t, but want %t", res, tc.expected)
		}
	}
}
