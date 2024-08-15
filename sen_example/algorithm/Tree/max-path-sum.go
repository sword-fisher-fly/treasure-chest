package Tree

import "math"

// Given a binary tree, find the maximun path sum.
// The path may start and end at any node in the tree. For example: given the below binary tree.

/*
    1
   / \
   2  3
   Output: 6
*/
func MaxPathSum(root *TreeNode) int {
	maxSum := math.MinInt32
	dfsMaxPathSum(root, &maxSum)
	return maxSum
}

// dfsMaxPathSum 返回值定义为包含参数root节点或到左右叶子节点和，三者中最大值
func dfsMaxPathSum(root *TreeNode, res *int) int {
	if root == nil {
		return 0
	}

	left := dfsMaxPathSum(root.Left, res)
	right := dfsMaxPathSum(root.Right, res)
	sum := root.Val
	if left > 0 {
		sum += left
	}
	if right > 0 {
		sum += right
	}
	*res = max(*res, sum)
	if right <= 0 && left <= 0 {
		return root.Val
	}

	if right > left {
		return root.Val + right
	}
	return root.Val + left
}
