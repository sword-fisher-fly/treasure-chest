package Array

import (
	"reflect"
	"testing"
)

func TestFindElemsAppearTwice(t *testing.T) {

	testcases := []struct {
		input  []int
		output []int
	}{
		{
			[]int{2, 3, 4, 5, 2, 3, 7, 8},
			[]int{2, 3},
		},
		{
			[]int{3, 4, 5, 4, 1},
			[]int{4},
		},
		{
			[]int{1, 1, 2, 2,3},
			[]int{1,2},
		},
	}
	for _, c := range testcases {
		res := FindElemsAppearTwice(c.input)
		if !reflect.DeepEqual(c.output, res) {
			t.Fatalf("got %+v, but want %+v", res, c.output)
		}
	}
}
