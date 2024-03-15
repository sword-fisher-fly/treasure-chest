package Array

import (
	"reflect"
	"testing"
)

func TestIntersectTwoArray(t *testing.T) {
	testcases := []struct{
		nums1 []int
		nums2 []int
		expected []int
	}{
		{
			nums1: []int{1,2,3,4},
			nums2: []int{2,3,5,6},
			expected: []int{2,3},
		},
		{
			nums1: []int{2,1,3,4},
			nums2: []int{2,3,5,6},
			expected: []int{2,3},
		},
		{
			nums1: []int{2,1,3,4},
			nums2: []int{5,6,9,8},
			expected: []int{},
		},
	}

	for _, tc := range testcases {
		res := IntersectTwoArray(tc.nums1, tc.nums2)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to calculate the intersection of the two array, nums1: %v, nums2: %v, got %v, but want %v", tc.nums1, tc.nums2, res, tc.expected)
		}
	}
}
