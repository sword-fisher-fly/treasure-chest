package Tree

import "testing"

/*
          1
       /    \
      2      2
     / \    / \
    3  4    4  3
   / \ /\  /\ / \
   5 67 8 8 7 6  5
*/
func TestIsSymmetric(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected bool
	}{
		{[]int{1, 2, 2, 3, 4, 4, 3, 5, 6, 7, 8, 8, 7, 6, 5}, true},
		{nil, true},
		{[]int{1}, true},
		{[]int{1,2,-1}, false},
		{[]int{1,2,2,3,-1,-1,3}, true},
		{[]int{1,2,2,-1,3,-1,3}, false},
	}
	for _, tc := range testcases {
		tree := ConstructTreeFromArray(tc.arr)
		res1 := IsSymmetric(tree)
		res2 := IsSymmetricII(tree)
		if res1 != tc.expected || res2 != tc.expected {
			t.Fatalf("Failed to judge symmetric tree %v, got %t, but want %t", tc.arr, res1, tc.expected)
		}

	}
}
