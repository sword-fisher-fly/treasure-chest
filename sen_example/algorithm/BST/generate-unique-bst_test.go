package BST

import "testing"

func TestGenerateAllUniqueBST(t *testing.T) {
	testcases := []struct {
		n        int
		expected int
	}{
		{0, 1},
		{1, 1},
		{2, 2},
		{3, 5},
		{4, 14},
	}

	for _, tc := range testcases {
		res := GenerateAllUniqueBST(tc.n)
		if len(res) != tc.expected {
			t.Fatalf("Failed to generate all unique BST, got num %d, but want num %d", len(res), tc.expected)
		}
	}
}
