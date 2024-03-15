package BFS

import (
	"reflect"
	"testing"
)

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
*/

func TestLevelTraverseTree(t *testing.T) {

	testcases := []struct {
		arr        []int
		levelOrder []int
	}{
		{[]int{1, 2, -1, 3, 4, -1, -1}, []int{1, 2, 3, 4}},
		{[]int{}, []int{}},
		{[]int{3, 9, 20, -1, -1, 15, 7}, []int{3, 9, 20, 15, 7}},
		{[]int{1, 2}, nil},
	}

	for _, tc := range testcases {
		res := LevelTraverseTree(ConstructTreeFromArray(tc.arr))
		if !reflect.DeepEqual(res, tc.levelOrder) {
			t.Fatalf("Failed to level traverse tree: %v, got %v, but want %v", tc.arr, res, tc.levelOrder)
		}
	}
}
