package Array

import (
	"reflect"
	"testing"
)

func TestLessNumber(t *testing.T) {
	testcases := []struct {
		input  []int
		output []int
	}{
		{
			input:  []int{30, 50, 100},
			output: []int{1, 2, 3},
		},
		{
			input:  []int{30, 50, 50, 100},
			output: []int{1, 3, 3, 4},
		},
		{
			input:  []int{50, 30, 70, 40, 50, 99},
			output: []int{4, 1, 5, 2, 4, 6},
		},
	}
	for _, tc := range testcases {
		if !reflect.DeepEqual(tc.output, LessNumber(tc.input)) {
			t.Fatalf("got %+v, but want %+v", LessNumber(tc.input), tc.output)
		}
	}
}
