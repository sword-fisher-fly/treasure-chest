package BST

import "testing"

func TestKthSmallestElementInBST(t *testing.T) {
	testcases := []struct {
		name     string
		arr      []int
		k        int
		expected int
	}{
		{"BST-1", []int{1, 2, 3, 4, 5, 6, 7, 8, 9}, 5, 5},
		{"BST-2", []int{2, 3, 4, 5, 6, 7, 8, 9, 10}, 5, 6},
	}

	for _, tc := range testcases {
		t.Run(tc.name, func(t *testing.T) {
			tree := NewBSTFromSortedArray(tc.arr)
			res := KthSmallest(tree, tc.k)
			if res != tc.expected {
				t.Errorf("Failed to find %d smallest in %v, got %v, but want %v", tc.k, tc.arr, res, tc.expected)
			}
		})
	}
}
