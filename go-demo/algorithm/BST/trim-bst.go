package BST

// 二叉树剪枝成二叉搜索树
func TrimBST(root *TreeNode, l, r int) *TreeNode {
	if root == nil {
		return root
	}

	if root.Val > r {
		return TrimBST(root.Left, l, r)
	}
	if root.Val < l {
		return TrimBST(root.Right, l, r)
	}

	root.Left = TrimBST(root.Left, l, r)
	root.Right = TrimBST(root.Right, l, r)
	return root
}
