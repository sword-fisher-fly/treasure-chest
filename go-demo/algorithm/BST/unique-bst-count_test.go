package BST

import "testing"

func TestNumOfUniqueBST(t *testing.T) {
	testcases := []struct {
		n        int
		expected int
	}{
		{0, 1},
		{3, 5},
		{4, 14},
	}

	for _, tc := range testcases {
		res := NumOfUniqueBST(tc.n)
		if res != tc.expected {
			t.Fatalf("Failed to calculate num of BST, got %d, but want %d", res, tc.expected)
		}
	}
}
