package BST

import (
	"reflect"
	"testing"
)

/*
    3
   / \
   0  4
   \
    2
	/
	1
*/

func InOrderTraverse(root *TreeNode) []int {
	res := []int{}
	InOrderTraverseHelper(root, &res)
	return res
}

func InOrderTraverseHelper(root *TreeNode, res *[]int) {
	if root != nil {
		InOrderTraverseHelper(root.Left, res)
		*res = append(*res, root.Val)
		InOrderTraverseHelper(root.Right, res)
	}
}

func TestTrimTree(t *testing.T) {
	testcases := []struct {
		arr      []int
		l, r     int
		expected []int
	}{
		{[]int{3, 0, 4, -1, 2, -1, -1, -1, -1, 1, -1, -1, -1, -1, -1}, 1, 3, []int{1, 2, 3}},
	}

	for _, tc := range testcases {
		tree := ConstructTreeFromArray(tc.arr)
		t.Logf("BST: %v", InOrderBST(tree))
		t.Logf("BST(InOrderTraverse): %v", InOrderTraverse(tree))
		res := InOrderBST(TrimBST(tree, tc.l, tc.r))
		if !reflect.DeepEqual(res, tc.expected) {
			t.Errorf("Failed to trim tree: %v, got %v, but want %v", tc.arr, res, tc.expected)
		}
	}
}
