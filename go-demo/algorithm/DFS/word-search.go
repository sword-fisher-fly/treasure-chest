package DFS

func ExistWord(board [][]rune, word string) bool {
	m, n := len(board), len(board[0])
	visted := make([][]bool, m)
	for i := range visted {
		visted[i] = make([]bool, n)
	}

	for i:=0; i < m; i++ {
		for j :=0; j < n; j++ {
			if dfsWordSearch(board, word, 0, i, j, visted) {
				return true
			}
		}
	}
	return false
}

func dfsWordSearch(board [][]rune, word string, index, x, y int, visited [][]bool) bool {
	if index == len(word){
		return true
	}

	if x < 0 || y < 0 || x >= len(board) || y >= len(board[0]) {
		return false
	}

	if visited[x][y] {
		return false
	}

	if board[x][y] != rune(word[index]) {
		return false
	}
	visited[x][y] = true
	ret := dfsWordSearch(board, word, index+1, x-1, y, visited) ||
		dfsWordSearch(board, word, index+1, x+1,y, visited) ||
		dfsWordSearch(board, word, index+1, x, y-1, visited) ||
		dfsWordSearch(board, word, index+1, x, y+1, visited)
	visited[x][y] = false
	return ret
}
