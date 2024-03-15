package Array

import "testing"

func TestMaxProfit(t *testing.T) {
	testcases := []struct {
		prices   []int
		expected int
	}{
		{[]int{8, 7, 6, 5, 4, 3}, 0},
		{[]int{3, 4, 5, 7, 1, 5}, 4},
		{[]int{3, 4, 5, 7, 1, 3}, 4},
	}
	for _, tc := range testcases {
		res := MaxProfit(tc.prices)
		if res != tc.expected {
			t.Fatalf("Failed to get max profix for %v, got %d, but want %d", tc.prices, res, tc.expected)
		}
	}
}
