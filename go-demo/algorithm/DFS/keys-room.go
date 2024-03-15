package DFS

//https://leetcode-cn.com/problems/keys-and-rooms/solution/yao-chi-he-fang-jian-by-leetcode-solution/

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