package Backtracing

import "testing"

func TestPermute(t *testing.T) {
	testcases := []struct {
		nums []int
	}{
		{[]int{1,2,3}},
	}
	for _, tc := range testcases {
		t.Logf("Permute of %v: %v", tc.nums, Permute(tc.nums))

		t.Logf("PermuteII of %v: %v", tc.nums, PermuteII(tc.nums))
	}
}
