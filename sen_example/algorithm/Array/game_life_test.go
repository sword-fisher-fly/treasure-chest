package Array

import (
	"reflect"
	"testing"
)

/*
Input:
[
  [0,1,0],
  [0,0,1],
  [1,1,1],
  [0,0,0]
]
Output:
[
  [0,0,0],
  [1,0,1],
  [0,1,1],
  [0,1,0]
]

*/
func TestGameOfLine(t *testing.T) {
	testcases := []struct{
		board    [][]int
		expected [][]int
	}{
		{
				[][]int{
				  {0,1,0},
				  {0,0,1},
				  {1,1,1},
				  {0,0,0},
			    },
			    [][]int{
				  {0,0,0},
				  {1,0,1},
				  {0,1,1},
				  {0,1,0},
			    },
		},
	}

	for _, tc := range testcases {
		GameOfLife(tc.board)
		if !reflect.DeepEqual(tc.board, tc.expected) {
			t.Fatalf("Game of life, got board: %v, expected board: %v", tc.board, tc.expected)
		}
	}
}
