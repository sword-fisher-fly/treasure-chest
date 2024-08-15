package BST

import "testing"

func TestIsValidBST(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected bool
	}{
		{[]int{1, 2, 3, 4, 5, 6, 7, 8, 9}, true},
		{[]int{1, 2, 3, 4, 5, 6, 7, 8, 10, 17}, true},
		{[]int{1, 2, 3, 4, 5, 6, 7, 8, 10, 9}, false},
		{[]int{1, 2, 3, 4, 5, 6, 7, 8, 10, 10}, false},
	}

	for _, tc := range testcases {
		tree := NewBSTFromSortedArray(tc.arr)
		res := IsValidBST(tree)
		if res != tc.expected {
			t.Fatalf("Failed to judge a tree %v is a BST or not, got %v, but want %v", tc.arr, res, tc.expected)
		}

		res2 := IsValidBSTII(tree)
		if res2 != tc.expected {
			t.Fatalf("Failed to judge a tree %v is a BST or not, got %v, but want %v", tc.arr, res, tc.expected)
		}
	}
}
