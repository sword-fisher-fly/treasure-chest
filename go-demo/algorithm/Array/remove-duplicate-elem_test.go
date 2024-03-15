package Array

import (
	"reflect"
	"testing"
)

func TestRemoveDuplicatesFromSortedArray(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected []int
	}{
		{[]int{1, 2, 3, 3, 4, 5, 5, 6}, []int{1, 2, 3, 4, 5, 6}},
		{[]int{1, 1}, []int{1}},
		{[]int{}, []int{}},
		{[]int{1, 1, 2, 2}, []int{1, 2}},
	}

	for _, tc := range testcases {
		res := RemoveDuplicatesFromSortedArray(tc.arr)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to remove duplicate: %v, got %v, but want %v", tc.arr, res, tc.expected)
		}

		res2 := RemoveDuplicatesFromSortedArrayII(tc.arr)
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to remove duplicateII: %v, got %v, but want %v", tc.arr, res2, tc.expected)
		}
	}

}
