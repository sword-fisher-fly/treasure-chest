package Tree

import "testing"

/*
         1
       /   \
      2     2
     / \   / \
    3  4   4  3
   / \ /\  /\ / \
   5 67 8 8 7 6  5
*/
func TestHasPathSum(t *testing.T) {
	testcases := []struct {
		arr      []int
		target   int
		expected bool
	}{
		{[]int{1, 2, -1, 3, 4, -1, -1}, 6, true},
		{[]int{1, 2, -1, 3, 4, -1, -1}, 7, true},
		{[]int{1, 2, -1, 3, 4, -1, -1}, 3, false},
		{[]int{1, 2, -1, 3, 4, -1, -1}, 8, false},
		{[]int{1, 2, -1, 3, 4, -1, -1}, 2, false},
	}
	for _, tc := range testcases {
		tree := ConstructTreeFromArray(tc.arr)
		res := HasPathSum(tree, tc.target)
		if res != tc.expected {
			t.Fatalf("Failed to get path sum, got %t, but want %t", res, tc.expected)
		}
	}
}

func TestPathSum(t *testing.T) {
	testcases := []struct {
		arr    []int
		target int
	}{
		{[]int{1, 2, -1, 3, 4, -1, -1}, 6},
		{[]int{1, 2, -1, 3, 4, -1, -1}, 7},
		{[]int{1, 2, -1, 3, 4, -1, -1}, 3},
		{[]int{5, 4, 8, 11, -1, 13, 4, 7, 2, -1, -1, -1, -1, 5, 1}, 22},
	}

	for _, tc := range testcases {
		tree := ConstructTreeFromArray(tc.arr)
		t.Logf("Paths: %v", PathSum(tree, tc.target))
		//t.Logf("Find path from %v, res is %v", tc.arr, PathSum(tree, tc.target))
	}
}

func TestPathSumII(t *testing.T) {
	testcases := []struct{
		data string
		sum int
		paths [][]int
	}{
		{
			//5 4 8 11 -1 13 4 7 2 -1 -1 -1 -1 5 1
			data: "5,4,8,11,null,13,4,7,2,null,null,null,null,5,1",
			sum: 22,
			paths: [][]int{{5,4,11,2},{5,8,4,5}},
		},
	}

	for _, tc := range testcases {
		root := Deserialize(tc.data)
		t.Logf("Paths: %v", PathSum(root, tc.sum))
	}
}
