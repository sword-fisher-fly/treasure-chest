package Array

import "testing"

func TestCanJump(t *testing.T) {
	testcases := []struct {
		nums     []int
		expected bool
	}{
		{[]int{1, 3, 2, 3}, true},
		{[]int{0}, true},
		{[]int{2, 1, 1, 0, 3}, false},
	}

	for _, tc := range testcases {
		res := CanJump(tc.nums)
		if res != tc.expected {
			t.Fatalf("Failed to jump, got %v, but want %v", res, tc.expected)
		}
	}
}
