package Classic

func IsSymmetricTreeByDFS(root *TreeNode) bool {
	if root == nil {
		return true
	}

	curLeft, curRight := root.Left, root.Right
	stackLeft, stackRight := []*TreeNode{}, []*TreeNode{}

	for curLeft != nil || len(stackLeft) > 0 || curRight != nil || len(stackRight) > 0 {
		for curLeft != nil {
			stackLeft = append(stackLeft, curLeft)
			curLeft = curLeft.Left
		}

		for curRight != nil {
			stackRight = append(stackRight, curRight)
			curRight = curRight.Right
		}

		if len(stackLeft) != len(stackRight) {
			return false
		}

		curLeft = stackLeft[len(stackLeft)-1]
		curRight = stackRight[len(stackRight)-1]
		stackLeft, stackRight = stackLeft[:len(stackLeft)-1], stackRight[:len(stackRight)-1]
		if curLeft.Val != curRight.Val {
			return false
		}
		curLeft = curLeft.Right
		curRight = curRight.Left

	}
	return true
}

func CanVisitRoomsDFS(rooms [][]int) bool {
	visited := make([]bool, len(rooms))
	dfsKeyRooms(rooms, 0, visited)
	for _, v := range visited {
		if !v {
			return false
		}
	}
	return true
}

func dfsKeyRooms(rooms [][]int, key int, visited []bool) {
	if visited[key] {
		return
	}
	visited[key] = true
	for _, k := range rooms[key] {
		dfsKeyRooms(rooms, k, visited)
	}
}
