package BFS

import "fmt"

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


	fmt.Printf("visited: %v\n", visited)
	for _, v := range visited {
		if !v {
			return false
		}
	}
	return true
}

