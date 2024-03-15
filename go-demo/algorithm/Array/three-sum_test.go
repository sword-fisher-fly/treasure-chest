package Array

import (
	"reflect"
	"testing"
)

func TestThreeSum(t *testing.T) {
	testcases := []struct {
		nums     []int
		expected [][]int
	}{
		{[]int{0, 0}, [][]int{}},
		{[]int{0, 0, 0}, [][]int{{0, 0, 0}}},
		{[]int{-1, 0, 1, 2, -1, -4}, [][]int{{-1, -1, 2}, {-1, 0, 1}}},
		{[]int{1, 2, 3, 4}, [][]int{}},
	}

	for _, tc := range testcases {
		res := ThreeSum(tc.nums)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to get three sum: %v, got %v, but want %v", tc.nums, res, tc.expected)
		}

		res2 := ThreeSumII(tc.nums)
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to get three sumII: %v, got %v, but want %v", tc.nums, res2, tc.expected)
		}

		res3 := ThreeSumIII(tc.nums)
		if !reflect.DeepEqual(res3, tc.expected) {
			t.Fatalf("Failed to get three sumIII: %v, got %v, but want %v", tc.nums, res3, tc.expected)
		}
	}

}
