package Array

import "testing"

func TestIsValidSudoku(t *testing.T) {
	sudoku1 := [][]byte{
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

	sudoku2 := [][]byte{
		{'8', '3', '.', '.', '7', '.', '.', '.', '.'},
		{'6', '.', '.', '1', '9', '5', '.', '.', '.'},
		{'.', '9', '8', '.', '.', '.', '.', '6', '.'},
		{'8', '.', '.', '.', '6', '.', '.', '.', '3'},
		{'4', '.', '.', '8', '.', '3', '.', '.', '1'},
		{'7', '.', '.', '.', '2', '.', '.', '.', '6'},
		{'.', '6', '.', '.', '.', '.', '2', '8', '.'},
		{'.', '.', '.', '4', '1', '9', '.', '.', '5'},
		{'.', '.', '.', '.', '8', '.', '.', '7', '9'},
	}

	for _, tc := range []struct {
		board    [][]byte
		expected bool
	}{
		{sudoku1, true},
		{sudoku2, false},
	} {
		res := IsValidSudoku(tc.board)
		if res != tc.expected {
			t.Fatalf("Failed to judge sudoku, got %t, but want %t", res, tc.expected)
		}

		res2 := IsValidSudokuII(tc.board)
		if res2 != tc.expected {
			t.Fatalf("Failed to judge sudokuII, got %t, but want %t", res2, tc.expected)
		}

		res3 := IsValidSudokuIII(tc.board)
		if res3 != tc.expected {
			t.Fatalf("Failed to judge sudokuIII, got %t, but want %t", res3, tc.expected)
		}

		res4 := IsValidSudokuIIII(tc.board)
		if res4 != tc.expected {
			t.Fatalf("Failed to judge sudokuIIII, got %t, but want %t", res4, tc.expected)
		}

		//Optimized:
		res5 := IsValidSudokuV(tc.board)
		if res5 != tc.expected {
			t.Fatalf("Failed to judge sudokuV, got %t, but want %t", res5, tc.expected)
		}
	}
}
