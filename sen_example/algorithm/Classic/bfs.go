package Classic

func IsSymmetricTreeByBFS(root *TreeNode) bool {
	if root == nil {
		return true
	}
	leftTree := []*TreeNode{root.Left}
	rightTree := []*TreeNode{root.Right}
	for len(leftTree) != 0 && len(rightTree) != 0 {
		curLeft, curRight := leftTree[0], rightTree[0]
		leftTree, rightTree = leftTree[1:], rightTree[1:]
		if curLeft == nil && curRight != nil || curLeft != nil && curRight == nil {
			return false
		}
		if curLeft != nil && curRight != nil {
			if curLeft.Val != curRight.Val {
				return false
			}
			leftTree = append(leftTree, curLeft.Left, curLeft.Right)

			rightTree = append(rightTree, curRight.Right, curRight.Left)
		}
	}
	return true
}

func CanVisitKeysRoomBFS(rooms [][]int) bool {
	visited := make([]bool, len(rooms))
	visited[0] = true
	queue := []int{0}
	for len(queue) != 0 {
		key := queue[0]
		queue = queue[1:]
		for _, k := range rooms[key] {
			if !visited[k] {
				queue = append(queue, k)
				visited[k] = true
			}
		}
	}

	for _, v := range visited {
		if !v {
			return false
		}
	}
	return true
}
