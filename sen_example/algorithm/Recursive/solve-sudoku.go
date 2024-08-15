package Recursive

func SolveSudoku(board [][]byte) bool {
	for i := 0; i < 9; i++ {
		for j := 0; j < 9; j++ {
			if board[i][j] == '.' {
				for k := 0; k < 9; k++ {
					board[i][j] = '1' + byte(k)
					if isValidBoard(board, i, j) && SolveSudoku(board) {
						return true
					}
					board[i][j] = '.'
				}
				return false
			}
		}
	}
	return true
}

// 集合论思想（反证法）
func isValidBoard(board [][]byte, x, y int) bool {
	for i := 0; i < 9; i++ {
		if i != x && board[i][y] == board[x][y] {
			return false
		}
	}

	for i := 0; i < 9; i++ {
		if i != y && board[x][i] == board[x][y] {
			return false
		}
	}

	for i := 3 * (x / 3); i < 3*(x/3+1); i++ {
		for j := 3 * (y / 3); j < 3*(y/3+1); j++ {
			if (i != x || j != y) && board[i][j] == board[x][y] {
				return false
			}
		}
	}
	return true
}
