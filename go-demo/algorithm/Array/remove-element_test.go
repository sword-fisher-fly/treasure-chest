package Array

import "testing"

func TestRemoveElement(t *testing.T) {
	testcases := []struct {
		input    []int
		target   int
		expected int
	}{
		{[]int{2, 3, 3, 4, 5, 6}, 3, 4},
		{[]int{0}, 2, 1},
		{[]int{2, 3, 3, 4, 5, 6}, 5, 5},
	}

	for _, tc := range testcases {
		count := RemoveElement(tc.input, tc.target)
		if count != tc.expected {
			t.Fatalf("Failed to get size after remove element: arr=>%v, target->%d, got %d, but want %d", tc.input, tc.target, count, tc.expected)
		}
	}
}
