package Classic

import (
	"math"
	"reflect"
	"testing"
)

func TestMaxValueInSlidingWindow(t *testing.T) {
	testcases := []struct{
		arr []int
		k   int
		expected []int
	}{
		{
			arr: []int{1,2,3,4,5,6},
			k: 3,
			expected: []int{3,4,5,6},
		},
		{
			arr: []int{6,5,4,3,2,1},
			k: 3,
			expected: []int{6,5,4,3},
		},
		{
			arr: []int{3,1,-1,-3,5,6,-2,4,7,8},
			k: 3,
			expected: []int{3,1,5,6,6,6,7,8},
		},
	}
	for _, tc := range testcases {
		res := MaxValueInSlidingWindow(tc.arr, tc.k)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to calculate max value in sliding window in the array: %v, got %v, but want %v", tc.arr, res, tc.expected)
		}
	}
}

func TestSearchRange(t *testing.T) {
	testcases := []struct{
		nums []int
		target int
		expected []int
	}{
		{
			nums: []int{1,2,3,4,5},
			target: 6, 
			expected: []int{-1,-1},
		},
		{
			nums: []int{1,2,3,3,4,5},
			target: 3,
			expected: []int{2,3},
		},
		{
			nums: []int{1,2,3,4,5},
			target: 3,
			expected: []int{2,2},
		},
	}

	for _, tc := range testcases {
		res := SearchRange(tc.nums, tc.target)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to search `%d` in the array: %v, got range %v, but want %v", tc.target, tc.nums, res, tc.expected)
		}
	}
}

func TestFindMedianInTwoSortedArray(t *testing.T) {
	testcases := []struct{
		nums1, nums2 []int

		expected float64
	}{
		{
			nums1: []int{1,2,3,4},
			nums2: []int{1,2,3,4,5},
			expected: 3.0,
		},
		{
			nums1: []int{1,2,3,4},
			nums2: []int{5,6,7,8},
			expected: 4.5,
		},
	}

	for _, tc := range testcases {
		res := FindMedianOfTwoSortedArray(tc.nums1, tc.nums2)

		if math.Abs(res - tc.expected) > 1e6 {
			t.Fatalf("Failed to find median in the two sorted array: %v and %v, got %.2f, but want %.2f", tc.nums1, tc.nums2, res, tc.expected)
		}
 	}
}
