package Array

import "testing"

func TestSearchRotatedSortedArrayWithNoduplicate(t *testing.T) {
	testcases := []struct {
		nums     []int
		target   int
		expected int
	}{
		{[]int{5, 6, 7, 1, 2, 3, 4}, 1, 3},
		{[]int{3, 1}, 1, 1},
		{[]int{7, 8, 9, 10, 11, 12, 1, 3, 5}, 9, 2},
	}

	for _, tc := range testcases {
		res := SearchRotatedSortedArrayWithNoduplicate(tc.nums, tc.target)
		if res != tc.expected {
			t.Fatalf("Failed to search target %d int %v, got %d, but want %d", tc.target, tc.nums, res, tc.expected)
		}

		res2 := SearchRotatedSortedArrayWithNoduplicate(tc.nums, tc.target)
		if res2 != tc.expected {
			t.Fatalf("Failed to search targetII %d int %v, got %d, but want %d", tc.target, tc.nums, res2, tc.expected)
		}
	}
}
