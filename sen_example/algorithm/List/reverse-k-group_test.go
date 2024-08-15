package List

import (
	"reflect"
	"testing"
)

func TestReverseKGroup(t *testing.T) {
	testscase := []struct {
		arr      []int
		k        int
		expected []int
	}{
		{[]int{1, 2, 3, 4, 5, 6, 7, 8}, 3, []int{3, 2, 1, 6, 5, 4, 7, 8}},
		{[]int{1, 2, 3}, 4, []int{1, 2, 3}},
		{[]int{1, 2, 3, 4}, 2, []int{2, 1, 4, 3}},
	}
	for _, tc := range testscase {
		res := ListToArray(ReverseKGroup(ConstructListFromArray(tc.arr), tc.k))
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to reverse k group of %v, got %v, but want %v", tc.arr, res, tc.expected)
		}
	}
}
