package Tree

func MinDepth(root *TreeNode) int {
	if root == nil {
		return 0
	}
	if root.Left != nil && root.Right == nil {
		return 1 + MinDepth(root.Left)
	}
	if root.Left == nil && root.Right != nil {
		return 1 + MinDepth(root.Right)
	}
	return 1 + min(MinDepth(root.Left), MinDepth(root.Right))
}

func min(a, b int) int {
	if a < b {
		return a
	}
	return b
}

func MinDepthII(root *TreeNode) int {
	if root == nil {
		return 0
	}
	stack := []*TreeNode{root}
	depth := 0
	for len(stack) > 0 {
		n := len(stack)
		depth++
		for i := 0; i < n; i++ {
			cur := stack[0]
			stack = stack[1:]
			if cur.Left == nil && cur.Right == nil {
				return depth
			}
			if cur.Left != nil {
				stack = append(stack, cur.Left)
			}
			if cur.Right != nil {
				stack = append(stack, cur.Right)
			}
		}
	}
	return depth
}
