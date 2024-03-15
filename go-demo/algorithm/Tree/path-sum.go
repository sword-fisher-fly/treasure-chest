package Tree

// root --> leaf
func HasPathSum(root *TreeNode, sum int) bool {
	if root == nil {
		return false
	}
	if root.Left == nil && root.Right == nil {
		return root.Val == sum
	}
	return HasPathSum(root.Left, sum-root.Val) || HasPathSum(root.Right, sum-root.Val)
}

// return all path, from the root to leaf
func PathSum(root *TreeNode, sum int) [][]int {
	res := [][]int{}
	path := []int{}

	pathSum(root, sum, path, &res)
	return res
}

func pathSum(root *TreeNode, sum int, path []int, res *[][]int) {
	if root == nil {
		return
	}

	path = append(path, root.Val)
	if root.Left == nil && root.Right == nil {
		if sum == root.Val {
			tmp := make([]int, len(path))
			copy(tmp, path)
			*res = append(*res, tmp)
			return
		}
	}

	// left first, right follow immediately
	pathSum(root.Left, sum-root.Val, path, res)
	pathSum(root.Right, sum-root.Val, path, res)
}
