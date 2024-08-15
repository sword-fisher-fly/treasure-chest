package List

import (
	"reflect"
	"testing"
)

func TestSwapPairs(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected []int
	}{
		{[]int{1, 2, 3, 4, 5}, []int{2, 1, 4, 3, 5}},
		{[]int{1, 2, 3, 4, 5, 6, 7, 8}, []int{2, 1, 4, 3, 6, 5, 8, 7}},
	}

	for _, tc := range testcases {
		res := ListToArray(SwapPairs(ConstructListFromArray(tc.arr)))
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to swap pairs for %v, got %v, but want %v", tc.arr, res, tc.expected)
		}
	}
}
