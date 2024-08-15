package Array

import (
	"math"
	"testing"
)

const float64EqualityThreshold = 1e-9

func almostEqual(a, b float64) bool {
	return math.Abs(a - b) <= float64EqualityThreshold
}

func TestMedianTwoSortedArray(t *testing.T) {

	testcases := []struct {
		nums1, nums2 []int
		expected     float64
	}{
		{
			nums1:    []int{1, 2, 3, 4},
			nums2:    []int{5, 6, 7, 8, 9},
			expected: 5.00,
		},
		{
			nums1:    []int{1, 2, 3, 4},
			nums2:    []int{5, 6, 7, 8},
			expected: 4.50,
		},
		{
			nums1:    []int{1, 2, 3, 4},
			nums2:    []int{1, 2, 3, 4, 5},
			expected: 3.00,
		},
		{
			nums1:    []int{1, 2, 3, 4},
			nums2:    []int{1, 2, 3, 4},
			expected: 2.50,
		},
		{
			nums1:    []int{5, 6, 7, 8, 9},
			nums2:    []int{1, 2, 3, 4},
			expected: 5.00,
		},
	}

	for _, tc := range testcases {
		res := MedianTwoSortedArray(tc.nums1, tc.nums2)
		if !almostEqual(res, tc.expected) {
			t.Fatalf("Failed to get the median, got %f, but want %f", res, tc.expected)
		}

		res2 := MedianTwoSortedArrayII(tc.nums1, tc.nums2) 
		if !almostEqual(res2, tc.expected) {
			t.Fatalf("Failed to get the medianII, num1: %v, nums2: %v, got %f, but want %f", tc.nums1, tc.nums2, res2, tc.expected)
		}

		res3 := MedianTwoSortedArrayII(tc.nums1, tc.nums2) 
		if !almostEqual(res3, tc.expected) {
			t.Fatalf("Failed to get the medianII, num1: %v, nums2: %v, got %f, but want %f", tc.nums1, tc.nums2, res3, tc.expected)
		}
	}
}

