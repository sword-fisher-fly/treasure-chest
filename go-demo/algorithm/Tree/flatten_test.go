package Tree

import (
	"reflect"
	"testing"
)

/*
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

	 3
	/ \
    0  4
	 \
	 2
	 \
	  1
	{[]int{1, 2, -1, 3, 4, -1, -1}, []int{1, 2, 3, 4}, []int{3, 2, 4, 1}, []int{3, 4, 2, 1}, []int{1, 2, 3, 4}},
		{[]int{3, 9, 20, -1, -1, 15, 7}, []int{3, 9, 20, 15, 7}, []int{9, 3, 15, 20, 7}, []int{9, 15, 7, 20, 3}, []int{3, 9, 20, 15, 7}},
		{[]int{3, 0, 4, -1, 2, -1, -1, -1, -1, 1, -1, -1, -1, -1, -1}, []int{3, 0, 2, 1, 4}, []int{0, 1, 2, 3, 4}, []int{1, 2, 0, 4, 3}, []int{3, 0, 4, 2, 1}},
*/
func TestFlatten(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected []int
	}{
		{[]int{1, 2, -1, 3, 4, -1, -1}, []int{1, 2, 3, 4}},
		{[]int{3, 9, 20, -1, -1, 15, 7}, []int{3, 9, 20, 15, 7}},
		{[]int{3, 0, 4, -1, 2, -1, -1, -1, -1, 1, -1, -1, -1, -1, -1}, []int{3, 0, 2, 1, 4}},
	}

	for _, tc := range testcases {
		tree := ConstructTreeFromArray(tc.arr)
		Flatten(tree)
		res := traverseFlattenTree(tree)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to flatten tree, got %v, but want %v", res, tc.expected)
		}

		tree2 := ConstructTreeFromArray(tc.arr)
		FlattenII(tree2)
		res2 := traverseFlattenTree(tree2)
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to flatten treeII, got %v, but want %v", res2, tc.expected)
		}

		tree3 := ConstructTreeFromArray(tc.arr)
		FlattenIII(tree3)
		res3 := traverseFlattenTree(tree3)
		if !reflect.DeepEqual(res3, tc.expected) {
			t.Fatalf("Failed to flatten treeIII, got %v, but want %v", res3, tc.expected)
		}
	}
}

func traverseFlattenTree(root *TreeNode) []int {
	res := []int{}
	for root != nil {
		res = append(res, root.Val)
		root = root.Right
	}
	return res
}
