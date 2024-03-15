package Sort

import (
	"reflect"
	"testing"
)

func TestBubble(t *testing.T) {
	testcases := []struct {
		input  []int
		output []int
	}{
		{
			input:  []int{2, 1, 3, 8, 4, 5, 9, 6},
			output: []int{1, 2, 3, 4, 5, 6, 8, 9},
		},
		{
			input:  []int{9, 8, 7, 6, 5, 4, 3, 2, 1},
			output: []int{1, 2, 3, 4, 5, 6, 7, 8, 9},
		},
	}
	for _, tc := range testcases {
		res := Bubble(tc.input)
		t.Logf("res: %v", res)
		if !reflect.DeepEqual(tc.output, res) {
			t.Fatalf("got %+v, but want %+v", res, tc.output)
		}
	}
}
