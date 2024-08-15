package Array

import "testing"

func exist(arr []int, target int) bool {
	for _, a := range arr {
		if a == target {
			return true
		}
	}
	return false
}

func TestSearchRotatedArrayWithDuplicate(t *testing.T) {
	testcases := []struct {
		nums     []int
		target   int
		expected []int
	}{
		{[]int{5, 6, 7, 1, 2, 3, 4}, 1, []int{3}},
		{[]int{3, 1}, 1, []int{1}},
		{[]int{7, 8, 9, 10, 11, 12, 1, 3, 5}, 9, []int{2}},
		{[]int{3, 3, 3, 4, 5, 6, 1, 2}, 5, []int{4}},
		{[]int{2, 2, 3, 3, 4, 5, 1, 2}, 4, []int{4}},
		{[]int{2, 2, 3, 3, 4, 5, 1, 2}, 2, []int{0, 1, 7}},
	}
	for _, tc := range testcases {
		res := SearchRotatedArrayWithDuplicate(tc.nums, tc.target)
		if !exist(tc.expected, res) {
			t.Fatalf("Failed to search rotated sorted array with duplicate: [target:%d]%v, got %d, but want %d", tc.target, tc.nums, res, tc.expected)
		}
	}
}
