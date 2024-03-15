package Tree

import "testing"

/*
-1: represent the nil node

   [1,2,-1,3,4,-1,-1]
     1
    / \
    2
   / \
   3 4
    0 1 2   3  4 5  6
   [3,9,20,-1,-1,15,7]
     3
    / \
   9  20
      / \
     15  7
   [1,2,6,3,-1,-1,-1,4,-1,-1,-1,-1,-1,-1,-1,5]
         1
        / \
       2  6
      /
      3
     /
     4
    /
   5
*/
func TestMinDepth(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected int
	}{
		{[]int{1, 2, -1, 3, 4, -1, -1}, 3},
		{[]int{3, 9, 20, -1, -1, 15, 7}, 2},
		{[]int{}, 0},
		{[]int{2}, 1},
		{[]int{1, 2, 6, 3, -1, -1, -1, 4, -1, -1, -1, -1, -1, -1, -1, 5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1}, 2},
	}

	for _, tc := range testcases {
		tree := ConstructTreeFromArray(tc.arr)
		height := MinDepth(tree)
		if height != tc.expected {
			t.Fatalf("Failed to get min depth of %v tree, got %d, but want %d", tc.arr, height, tc.expected)
		}

		heightII := MinDepthII(tree)
		if heightII != tc.expected {
			t.Fatalf("Failed to get minII depth of %v tree, got %d, but want %d", tc.arr, heightII, tc.expected)
		}
	}
}
