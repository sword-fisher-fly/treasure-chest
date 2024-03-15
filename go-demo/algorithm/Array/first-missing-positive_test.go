package Array

import "testing"

func TestFirstMissingPositive(t *testing.T) {
	testcases := []struct {
		nums     []int
		expected int
	}{
		{[]int{3, 1, 4}, 2},
		{[]int{6, 3, 1, -1, 2}, 4},
		{[]int{7, 8, 9, 10}, 1},
		{[]int{1,1}, 2}, //important case
	}

	for _, tc := range testcases {
		res := FirstMissingPositive(tc.nums)
		if res != tc.expected {
			t.Fatalf("Failed to find first missing positive in %v, got %d, but want %d", tc.nums, res, tc.expected)
		}
	}
}

func TestFirstMissingPositiveII(t *testing.T) {
	testcases := []struct {
		nums     []int
		expected int
	}{
		{[]int{3, 1, 4}, 2},
		{[]int{6, 3, 1, -1, 2}, 4},
		{[]int{7, 8, 9, 10}, 1},
		{[]int{1,1}, 2},
	}
	for _, tc := range testcases {
		res2 := FirstMissingPositiveII(tc.nums)
		if res2 != tc.expected {
			t.Fatalf("Failed to find first missing positiveII in %v, got %d, but want %d", tc.nums, res2, tc.expected)
		}
	}
}
