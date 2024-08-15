package Matrix

//https://leetcode-cn.com/problems/spiral-matrix/solution/luo-xuan-ju-zhen-by-leetcode-solution/
func SpiralOrder(matrix [][]int) []int {
	if len(matrix) == 0 || len(matrix[0]) == 0 {
		return []int{}
	}
	m, n := len(matrix), len(matrix[0])
	left, right := 0, n
	top, bottom := 0, m
	res := make([]int, m*n)
	index := 0
	for left < right && top < bottom {
		for col := left; col < right; col++ {
			res[index] = matrix[left][col]
			index++
		}
		for row := top + 1; row < bottom; row++ {
			res[index] = matrix[row][right-1]
			index++
		}
		if left < right-1 && top < bottom-1 {
			for col := right - 2; col > left; col-- {
				res[index] = matrix[bottom-1][col]
				index++
			}

			for row := bottom - 1; row > top; row-- {
				res[index] = matrix[row][left]
				index++
			}
		}
		left++
		right--
		top++
		bottom--
	}
	return res
}

func SpiralOrderII(matrix [][]int) []int {
	if len(matrix) == 0 || len(matrix[0]) == 0 {
		return []int{}
	}
	rows, cols := len(matrix), len(matrix[0])
	left, right, top, bottom := 0, cols-1, 0, rows-1
	res := make([]int, rows*cols)
	total := cols * rows
	index := 0
	for total > 0 {
		for col := left; col <= right && total > 0; col++ {
			res[index] = matrix[top][col]
			index++
			total--
		}

		for row := top + 1; row <= bottom && total > 0; row++ {
			res[index] = matrix[row][right]
			index++
			total--
		}

		for col := right - 1; col >= 0 && total > 0; col-- {
			res[index] = matrix[bottom][col]
			index++
			total--
		}

		for row := bottom - 1; row > top && total > 0; row-- {
			res[index] = matrix[row][left]
			index++
			total--
		}
		left++
		right--
		top++
		bottom--
	}
	return res
}

func SpiralOrderIII(matrix [][]int) []int {
	if len(matrix) == 0 || len(matrix[0]) == 0 {
		return []int{}
	}
	rows, columns := len(matrix), len(matrix[0])
	visited := make([][]bool, rows)
	for i := 0; i < rows; i++ {
		visited[i] = make([]bool, columns)
	}

	var (
		total = rows * columns
		order = make([]int, total)
		row, column = 0, 0
		directions = [][]int{{0, 1}, {1, 0}, {0, -1}, {-1, 0}}
		directionIndex = 0
	)

	for i := 0; i < total; i++ {
		order[i] = matrix[row][column]
		visited[row][column] = true
		nextRow, nextColumn := row + directions[directionIndex][0], column + directions[directionIndex][1]
		if nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns || visited[nextRow][nextColumn] {
			directionIndex = (directionIndex + 1) % 4
		}
		row += directions[directionIndex][0]
		column += directions[directionIndex][1]
	}
	return order
}
