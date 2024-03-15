package Classic

import (
	"strconv"
)

/*
Determine if 9*9 sudoku board is valid. Only the filled cells need to be validated according to the following rules:
1. Each row must contain the digits 1-9 without repetition.
2. Each column must contain the digits 1-9 without repetition.
3. Each of the 9 3*3 sub-boxes of the grid must contain the digits 1-9 without repetition.
   5 3 * * 7 * * * *
   6 * * 1 9 5 * * *
   * 9 8 * * * * 6 *
   8 * * * 6 * * * 3
   4 * * 8 * 3 * * 1
   7 * * * 2 * * * 6
   * 6 * * * * 2 8 *
   * * * 4 1 9 * * 5
   * * * * 8 * * 7 9

*/
// assume that the board is always 9*9 size.
func IsValidSudoku(board [][]byte) bool {
	seen := map[string]struct{}{}

	rows, cols := len(board), len(board[0])
	for row := 0; row < rows; row++ {
		for col := 0; col < cols; col++ {
			if board[row][col] != '.' {
				// row
				r := "row:" + strconv.Itoa(row) + "," + strconv.Itoa(int(board[row][col]-'0'))
				if _, ok := seen[r]; ok {
					return false
				} else {
					seen[r] = struct{}{}
				}
				// col
				c := "col:" + strconv.Itoa(col) + "," + strconv.Itoa(int(board[row][col]-'0')) 
				if _, ok := seen[c]; ok {
					return false
				} else {
					seen[c] = struct{}{}
				}

				//box
				b := "box:"+ strconv.Itoa(row/3*3+col/3) + "," + strconv.Itoa(int(board[row][col]-'0'))
				if _, ok := seen[b]; ok {
					return false
				} else {
					seen[b] = struct{}{}
				}
			}
		}
	}
	return true
}

/*
  给定一个正整数n，生成一个包含1到n1的所有元素，且元素按照顺时针顺序螺旋排列的正方形矩阵。

  输入：3
  输出: 
    [
		[1,2,3]
		[8,9,4]
		[7,6,5]
	]
*/
func GenerateMatrix(n int) [][]int {
	res := make([][]int, n)
	for i := range res {
		res[i] = make([]int, n)
	}
	startX, startY := 0, 0
	loop, mid := n/2, n/2
	count, offset := 1, 1
	var i, j int
	for loop > 0 {
		i, j = startX, startY
		for j = startY; j < startY+n-offset; j++ {
			res[startX][j] = count
			count++
		}
		for i = startX; i < startX + n -offset; i++ {
			res[i][j] = count
			count++
		}
		for ; j > startY; j-- {
			res[i][j] = count
			count++
		}

		for ; i > startX; i-- {
			res[i][j] = count
			count++
		}
		startX++
		startY++
		offset +=2
		loop--
	}
	if n & 1 == 1 {
		res[mid][mid] = count
	}
	return res
}
