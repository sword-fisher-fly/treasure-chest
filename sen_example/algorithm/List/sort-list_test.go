package List

import (
	"reflect"
	"testing"
)

func TestSortList(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected []int
	}{
		{[]int{6, 4, 5, 3, 2, 9, 8}, []int{2, 3, 4, 5, 6, 8, 9}},
		{[]int{9, 8, 7, 6, 5, 4, 3, 2, 1, 0}, []int{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}},
		{[]int{1}, []int{1}},
	}

	for _, tc := range testcases {
		res := ListToArray(SortList(ConstructListFromArray(tc.arr)))
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to sort list: %v, got %v, but want %v", tc.arr, res, tc.expected)
		}

		res2 := ListToArray(SortListII(ConstructListFromArray(tc.arr)))
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to sort listII: %v, got %v, but want %v", tc.arr, res2, tc.expected)
		}
	}
}
