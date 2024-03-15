package Array

//https://leetcode.wang/leetcode-289-Game-of-Life.html
/*
  1: 活细泡 0: 死细泡
  1) 活细泡周围8个位置活细泡数少于两个，则该位置活细泡死亡
  2) 活细泡周围8个位置有两个或三个活细泡，则该位置活细泡仍然存活
  3) 活细泡周围8个位置有超过三个活细泡，则该位置活细泡死亡
  4) 死细泡周围正好有三个活细泡，则该位置死细泡复活
*/
func GameOfLife(boards [][]int) [][]int {
	if len(boards) == 0 {
		return boards
	}
	rows, cols := len(boards), len(boards[0])
	for r := 0; r < rows; r++ {
		for c := 0; c < cols; c++ {
			/*
			       cur 右
			 左下  下  右下
			*/
			checkHelper(r, c, r, c+1, rows, cols, boards)   //右
			checkHelper(r, c, r+1, c+1, rows, cols, boards) //右下
			checkHelper(r, c, r+1, c, rows, cols, boards)   //下
			checkHelper(r, c, r+1, c-1, rows, cols, boards) //左下
			// 5,6,7 代表board[r][c]=1
			if boards[r][c] >=5 && boards[r][c] <=7 {
				boards[r][c] = 1
			} else {
				boards[r][c] = 0
			}			
		}
	}
	return boards
}

func checkHelper(rCur, cCur, rNext, cNext int, row, col int, board [][]int) {
	if rNext < 0 || cNext < 0 || rNext >= row || cNext >= col {
		return
	}

	if board[rCur][cCur] %2 == 1 {
		board[rNext][cNext] +=2
	}

	if board[rNext][cNext] %2 == 1 {
		board[rCur][cCur] +=2
	}
}
