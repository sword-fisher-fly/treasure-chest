package Recursive

import "testing"

func TestSolveSudoku(t *testing.T) {
	board1 := [][]byte{
		{'5', '3', '.', '.', '7', '.', '.', '.', '.'},
		{'6', '.', '.', '1', '9', '5', '.', '.', '.'},
		{'.', '9', '8', '.', '.', '.', '.', '6', '.'},
		{'8', '.', '.', '.', '6', '.', '.', '.', '3'},
		{'4', '.', '.', '8', '.', '3', '.', '.', '1'},
		{'7', '.', '.', '.', '2', '.', '.', '.', '6'},
		{'.', '6', '.', '.', '.', '.', '2', '8', '.'},
		{'.', '.', '.', '4', '1', '9', '.', '.', '5'},
		{'.', '.', '.', '.', '8', '.', '.', '7', '9'},
	}

	board2 := [][]byte{
		{'5', '3', '.', '.', '7', '.', '.', '.', '.'},
		{'6', '.', '.', '1', '9', '5', '.', '.', '.'},
		{'.', '3', '8', '.', '.', '.', '.', '6', '.'},
		{'8', '.', '.', '.', '6', '.', '.', '.', '3'},
		{'4', '.', '.', '8', '.', '3', '.', '.', '1'},
		{'7', '.', '.', '.', '2', '.', '.', '.', '6'},
		{'.', '6', '.', '.', '.', '.', '2', '8', '.'},
		{'.', '.', '.', '4', '1', '9', '.', '.', '5'},
		{'.', '.', '.', '.', '8', '.', '.', '7', '9'},
	}

	testcases := []struct {
		board    [][]byte
		expected bool
	}{
		{board1, true},
		{board2, false},
	}

	for _, tc := range testcases {
		res := SolveSudoku(tc.board)
		if res != tc.expected {
			t.Fatalf("Failed to judge board %v, got %t, but want %t", tc.board, res, tc.expected)
		}
		t.Logf("Dump board: \n%s", dumpBoard(tc.board))
	}
}

func dumpBoard(board [][]byte) string {
	var res string
	for i := range board {
		for j := range board[i] {
			res = res + string(board[i][j])
		}
		res += "\n"
	}
	return res
}
