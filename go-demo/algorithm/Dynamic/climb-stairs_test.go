package Dynamic

import "testing"

func TestClimbStairs(t *testing.T) {
	testcases := []struct {
		n        int
		expected int
	}{
		{2, 2},
		{0, 0},
		{1, 1},
		{3, 3},
		{4, 5},
		{5, 8},
	}

	for _, tc := range testcases {
		res := ClimbStairs(tc.n)
		if res != tc.expected {
			t.Fatalf("Failed to climb stairs, got %v, but want %v", res, tc.expected)
		}
	}
}
