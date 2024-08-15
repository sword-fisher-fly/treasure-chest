package Classic

import "testing"

func TestFindMin(t *testing.T) {
	testcases := []struct {
		nums     []int
		expected int
	}{
		{
			nums:     []int{3, 4, 5, 1, 2},
			expected: 1,
		},
		{
			nums:     []int{4, 5, 6, 7, 0, 1, 2},
			expected: 0,
		},
	}

	for _, tc := range testcases {
		res := FindMin(tc.nums)

		if res != tc.expected {
			t.Fatalf("Failed to find min value in %v, got %d, but want %d", tc.nums, res, tc.expected)
		}
	}
}

func TestSearchInRotatedArray(t *testing.T) {
	testcases := []struct{
		nums []int
		target int
		expected int
	}{
		{
			nums: []int{4,5,6,7,0,1,2},
			target: 0,
			expected: 4,
		},
		{
			nums: []int{4,5,6,7,0,1,2},
			target: 5,
			expected: 1,
		},
		{
			nums: []int{4,5,6,7,0,1,2},
			target: 3,
			expected: -1,
		},
	}

	for _, tc := range testcases {
		res := SearchInRotatedArray(tc.nums, tc.target)

		if res != tc.expected {
			t.Fatalf("Failed to find `%d` in rotated array `%v`, got index %d, but want index %d", tc.target, tc.nums, res, tc.expected)
		}
	}
}
