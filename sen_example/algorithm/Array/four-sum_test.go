package Array

import (
	"reflect"
	"testing"
)

func TestFourSum(t *testing.T) {
	testcases := []struct{
		nums []int
		expected [][]int
	}{
		{
			nums: []int{0,0,0,0},
			expected: [][]int{{0,0,0,0}},
		},
		{
			nums: []int{1,0,-1,0,-2,2},
			expected: [][]int{{-2,-1,1,2},{-2,0,0,2},{-1,0,0,1}},
		},
	}

	for _, tc := range testcases {
		res := FourSum(tc.nums)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to get four sum, nums: %v, got %v, but want %v", tc.nums, res, tc.expected)
		}
	}
}
