package Tree

//Given a binary tree containing digits from 0-9 only, each root-to-leaf path coule represent a number
// An example is the root-to-leaf path 1->2->3 which represents the number 123.
// Find the total sum of all root-to-leaf numbers.
// For example,
//  1
// / \
// 2  3
//The root-to-leat path 1->2 represents the number 12. The root-to-leaf path 1->3 represents the number 13.
// Return the sum 12 + 13 = 25
func SumNum(root *TreeNode) int {
	return dfsSumNum(root, 0)
}

func dfsSumNum(root *TreeNode, sum int) int {
	if root == nil {
		return 0
	}
	if root.Left == nil && root.Right == nil {
		return sum*10 + root.Val
	}
	return dfsSumNum(root.Left, sum*10+root.Val) + dfsSumNum(root.Right, sum*10+root.Val)
}
