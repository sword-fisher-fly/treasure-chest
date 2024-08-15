package Array

import "testing"

func TestFindKthLargest(t *testing.T) {
	testcases := []struct {
		input    []int
		kth      int
		expected int
	}{
		{[]int{3, 2, 1, 5, 6, 4}, 2, 5},
		{[]int{3,2,3,1,2,4,5,5,6}, 4, 4},
	}

	for _, tc := range testcases {
		res := FindKthLargest(tc.input, tc.kth)
		if tc.expected != res {
			t.Fatalf("Failed to find kth largest of %v, got %d, but want %d", tc.input, res, tc.input)
		}
	}
}
