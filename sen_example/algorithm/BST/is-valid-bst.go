package BST

import "math"

func IsValidBST(root *TreeNode) bool {
	return IsValidBSTHelper(root, math.MinInt32, math.MaxInt32)
}

func IsValidBSTHelper(root *TreeNode, left, right int) bool {
	if root == nil {
		return true
	}
	if left >= root.Val || root.Val >= right {
		return false
	}

	return IsValidBSTHelper(root.Left, left, root.Val) && IsValidBSTHelper(root.Right, root.Val, right)
}

//left->root->right
func IsValidBSTII(root *TreeNode) bool {
	stack := []*TreeNode{}
	inorder := math.MinInt64
	for len(stack) > 0 || root != nil {
		for root != nil {
			stack = append(stack, root)
			root = root.Left
		}
		root = stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		if root.Val <= inorder {
			return false
		}
		inorder = root.Val
		root = root.Right
	}
	return true
}
