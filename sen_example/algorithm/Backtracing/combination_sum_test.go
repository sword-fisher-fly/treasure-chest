package Backtracing

import "testing"

func TestCombinationSum(t *testing.T) {
	testcases := []struct{
		nums []int
		target int
	}{
		{
			nums: []int{2,3,5},
			target: 7,
		},
		{
			nums: []int{2,3,5},
			target: 8,
		},
		{
			nums: []int{1,2,3,4},
			target: 10,
		},
	}

	for _, tc := range testcases {
		res := CombinationSum(tc.nums, tc.target)

		t.Logf("nums: %v, target: %d, combination sums: %v", tc.nums, tc.target, res)
	}
}
