package Tree

func MaxDepth(root *TreeNode) int {
	if root == nil {
		return 0
	}
	leftMax := MaxDepth(root.Left)
	rightMax := MaxDepth(root.Right)
	return 1 + max(leftMax, rightMax)
}

func max(a, b int) int {
	if a > b {
		return a
	}
	return b
}

func MaxDepthII(root *TreeNode) int {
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

func MaxDepthIII(root *TreeNode) int {
	result := 0
	if root == nil {
		return result
	}
	getDepth(root, 1, &result)
	return result
}

func getDepth(root *TreeNode, depth int, res *int) {
	if depth > *res {
		*res = depth
	}
	if root.Left == nil && root.Right == nil {
		return
	}
	if root.Left != nil {
		//depth++
		//getDepth(root.Left, depth, res)
		//depth--
		//fmt.Printf("root.Left: %d, depth: %d\n", root.Left.Val, depth)
		getDepth(root.Left, depth+1, res)

	}
	if root.Right != nil {
		//depth++
		//getDepth(root.Right, depth, res)
		//depth--
		//fmt.Printf("root.Right: %d, depth: %d\n", root.Right.Val, depth)

		getDepth(root.Right, depth+1, res)

	}
}
