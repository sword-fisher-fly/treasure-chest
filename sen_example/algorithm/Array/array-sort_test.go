package Array

import (
	"reflect"
	"testing"
)

func TestSortArray(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected []int
	}{
		{[]int{8, 7, 6, 5, 4, 3, 2, 1}, []int{1, 2, 3, 4, 5, 6, 7, 8}},
		{[]int{3, 2, 5, 4, 9, 6, 8, 7, 1}, []int{1, 2, 3, 4, 5, 6, 7, 8, 9}},
	}

	for _, tc := range testcases {
		res := SortArray(tc.arr)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to sort array, got %v, but want %v", res, tc.expected)
		}
	}
}
