package Array

//https://leetcode-cn.com/problems/valid-sudoku/submissions/
func IsValidSudoku(board [][]byte) bool {
	row := make([]byte, 9)
	col := make([]byte, 9)
	square := make([]byte,9)
	for i := 0; i < 9; i++ {
		row[i] = 0xFF
		col[i] = 0xFF
		square[i] = 0xFF
	}
	for i := range board {
		for j := range board[i] {
			if board[i][j] != '.' {
				if row[board[i][j]-'1'] != 0xFF {
					return false
				}
				row[board[i][j]-'1'] = board[i][j]
			}
		}
		for k := range row {
			row[k]=0xFF
		}
	}

	for i := 0; i < 9; i++ {
		for j := 0; j < 9; j++ {
			if board[j][i] != '.' {
				if col[board[j][i]-'1'] != 0xFF {
					return false
				}
				col[board[j][i]-'1'] = board[j][i]
			}
		}
		for k := range col {
			col[k] = 0xFF
		}
	}

	for i := 0; i < 9; i++ {
		for j := 0; j < 3; j++ {
			for k := 0; k < 3; k++ {
				if board[i/3*3+j][i%3*3+k] != '.' {
					if square[board[i/3*3+j][i%3*3+k]-'1'] != 0xFF {
						return false
					}
					square[board[i/3*3+j][i%3*3+k]-'1'] = board[i/3*3+j][i%3*3+k]
				}
			}
		}
		for m := range square {
			square[m] = 0xFF
		}
	}

	return true
}

func IsValidSudokuII(board [][]byte) bool {
	visited := make([]byte, 9)
	for i := 0; i < 9; i++ {
		visited[i] = 0xFF
	}
	for i := range board {
		for j := range board[i] {
			if board[i][j] != '.' {
				if visited[board[i][j]-'1'] != 0xFF {
					return false
				}
				visited[board[i][j]-'1'] = board[i][j]
			}
		}
		for k := range visited {
			visited[k]=0xFF
		}
	}

	for i := 0; i < 9; i++ {
		for j := 0; j < 9; j++ {
			if board[j][i] != '.' {
				if visited[board[j][i]-'1'] != 0xFF {
					return false
				}
				visited[board[j][i]-'1'] = board[j][i]
			}
		}
		for k := range visited {
			visited[k] = 0xFF
		}
	}

	for i := 0; i < 9; i++ {
		for j := 0; j < 3; j++ {
			for k := 0; k < 3; k++ {
				if board[i/3*3+j][i%3*3+k] != '.' {
					if visited[board[i/3*3+j][i%3*3+k]-'1'] != 0xFF {
						return false
					}
					visited[board[i/3*3+j][i%3*3+k]-'1'] = board[i/3*3+j][i%3*3+k]
				}
			}
		}
		for m := range visited {
			visited[m] = 0xFF
		}
	}

	return true
}

func IsValidSudokuIII(board [][]byte) bool {
	row := [9][9]bool{}
	col := [9][9]bool{}
	box := [9][9]bool{}

	for i := 0; i < 9; i++ {
		for j :=0; j < 9;j++ {
			if board[i][j] != '.' {
				curNum := board[i][j]-'1'
				if row[i][curNum] || col[j][curNum] || box[j/3+i/3*3][curNum] {
					return false
				}
				row[i][curNum] = true
				col[j][curNum] = true
				box[j/3+i/3*3][curNum] = true
			}
		}
	}

	return true
}

func IsValidSudokuIIII(board [][]byte) bool {
	row := [9]map[byte]struct{}{}
	col := [9]map[byte]struct{}{}
	box := [9]map[byte]struct{}{}
	for i := 0; i < 9; i++ {
		row[i] = make(map[byte]struct{})
		col[i] = make(map[byte]struct{})
		box[i] = make(map[byte]struct{})
	}

	for i := 0; i < 9; i++ {
		for j :=0; j < 9;j++ {
			if board[i][j] != '.' {
				curNum := board[i][j]
				if _, ok := row[i][curNum]; ok {
					return false
				} else {
					row[i][curNum] = struct{}{}
				}
				if _, ok := col[j][curNum]; ok {
					return false
				} else {
					col[j][curNum] = struct{}{}
				}

				if _, ok := box[j/3+i/3*3][curNum]; ok {
					return false
				} else {
					box[j/3+i/3*3][curNum] = struct{}{}
				}
			}
		}
	}

	return true
}

func IsValidSudokuV(board [][]byte) bool {
	used := make([]bool,9)
	for i :=0; i < 9; i++ {
		for j :=0; j < 9; j++ {
			if !check(board[i][j], used) {
				return false
			}
		}
		for k := range used {
			used[k] = false
		}
		for j :=0; j < 9; j++ {
			if !check(board[j][i], used) {
				return false
			}
		}
		for k := range used {
			used[k] = false
		}
	}

	for r := 0; r < 3; r++ {
		for c :=0; c < 3; c++ {
			for i := r*3; i < r*3+3; i++ {
				for j := c*3; j < c*3+3; j++ {
					if !check(board[i][j], used) {
						return false
					}
				}
			}
			for k := range used {
				used[k] = false
			}
		}
	}
	return true
}

func check(ch byte, used []bool) bool {
	if ch == '.' {
		return true
	}
	if used[ch-'1'] {
		return false
	}

	used[ch-'1'] = true
	return true
}