package TwoPointer

import "testing"

func TestMaxArea(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected int
	}{
		{[]int{1, 1}, 1},
		{[]int{4, 3, 2, 1, 4}, 16},
		{[]int{1, 2, 1}, 2},
	}

	for _, tc := range testcases {
		res := MaxArea(tc.arr)
		if res != tc.expected {
			t.Fatalf("Failed to calculate max area: %v, got %d, but want %d", tc.arr, res, tc.expected)
		}
	}
}
