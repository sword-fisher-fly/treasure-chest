package Array

import (
	"reflect"
	"testing"
)

func TestSearchRange(t *testing.T) {
	testcases := []struct {
		nums     []int
		target   int
		expected []int
	}{
		{[]int{5, 7, 7, 8, 8, 10}, 8, []int{3, 4}},
		{[]int{5, 7, 7, 8, 8, 10}, 6, []int{-1, -1}},
		{[]int{}, 1, []int{-1, -1}},
	}

	for _, tc := range testcases {
		res := SearchRange(tc.nums, tc.target)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to search range for %d in %v, got %v, but want %v", tc.target, tc.nums, res, tc.expected)
		}

		res2 := SearchRangeII(tc.nums, tc.target)
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to search rangeII for %d in %v, got %v, but want %v", tc.target, tc.nums, res2, tc.expected)
		}
	}
}
