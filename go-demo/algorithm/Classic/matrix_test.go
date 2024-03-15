package Classic

import (
	"reflect"
	"testing"
)

func TestIsValidSudoku(t *testing.T) {
	testscases := []struct{
		board [][]byte
		expected bool
	}{
		{
			board: [][]byte{
				{'5','3','.','.','7','.','.','.','.'},
				{'6','.','.','1','9','5','.','.','.'},
				{'.','9','8','.','.','.','.','6','.'},
				{'8','.','.','.','6','.','.','.','3'},
				{'4','.','.','8','.','3','.','.','1'},
				{'7','.','.','.','2','.','.','.','6'},
				{'.','6','.','.','.','.','2','8','.'},
				{'.','.','.','4','1','9','.','.','5'},
				{'.','.','.','.','8','.','.','7','9'},
			},
			expected: true,
		},
		{
			board: [][]byte{
				{'5','8','.','.','7','.','.','.','.'},
				{'6','.','.','1','9','5','.','.','.'},
				{'.','9','8','.','.','.','.','6','.'},
				{'8','.','.','.','6','.','.','.','3'},
				{'4','.','.','8','.','3','.','.','1'},
				{'7','.','.','.','2','.','.','.','6'},
				{'.','6','.','.','.','.','2','8','.'},
				{'.','.','.','4','1','9','.','.','5'},
				{'.','.','.','.','8','.','.','7','9'},
			},
			expected: false,
		},
	}

	for _, tc := range testscases {
		res := IsValidSudoku(tc.board)
		if res != tc.expected {
			t.Fatalf("Failed to judge a board whether it is valid or not, got %t, but want %t", res, tc.expected)
		}
	}
}

func TestSpiralMatrix(t *testing.T) {
	testcases := []struct{
		n int
		expected [][]int
	}{
		{
			n: 1,
			expected: [][]int{{1}},
		},
		{
			n: 2,
			expected: [][]int{{1,2},{4,3}},
		},
		{
			n: 3,
			expected: [][]int{{1,2,3},{8,9,4},{7,6,5}},
		},
		{
			n: 4,
			/*
			   1, 2, 3,4
			  12 13 14 5
			  11 16	15	 6
			   10  9 8 7
			*/
			expected: [][]int{{1,2,3,4},{12,13,14,5},{11,16,15,6},{10,9,8,7}},
		},
		{
			n: 5,
			//[1 2 3 4 5] [16 17 18 19 6] [15 24 25 20 7] [14 23 22 21 8] [13 12 11 10 9]
			expected: [][]int{{1,2,3,4,5},{16,17,18,19,6},{15,24,25,20,7},{14,23,22,21,8},{13,12,11,10,9}},
		},
	}

	for _, tc := range testcases {
		res := GenerateMatrix(tc.n)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to generate matrix for `%d`, got %v, but want %v", tc.n, res, tc.expected)
		}
	}
}
