package Classic

import (
	"reflect"
	"testing"
)

func TestTwoSumTarget(t *testing.T) {
	testcases := []struct {
		nums     []int
		target   int
		expected [][]int
	}{
		{
			nums:     []int{-2, 1, 2, 0, -1},
			target:   0,
			expected: [][]int{{-2, 2}, {-1, 1}},
		},
		{
			nums:     []int{-2, 1, 1, 2, 0, -1},
			target:   0,
			expected: [][]int{{-2, 2}, {-1, 1}},
		},
	}

	for _, tc := range testcases {
		res := TwoSum(tc.nums, tc.target)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("failed to find the sum of the two element in the array %v is equal to %d, got %v, but want %v", tc.nums, tc.target, res, tc.expected)
		}

	}
}

func TestThreeSumTarget(t *testing.T) {
	testcases := []struct {
		nums     []int
		target   int
		expected [][]int
	}{
		{
			nums:     []int{-2, 1, 2, 0, -1},
			target:   0,
			expected: [][]int{{-2, 0, 2}, {-1, 0, 1}},
		},
		{
			nums:     []int{-2, 1, 1, 2, 0, -3, 3, -1},
			target:   0,
			//[-3 0 3] [-3 1 2] [-2 -1 3] [-2 0 2] [-2 1 1] [-1 0 1]
			expected: [][]int{{-3,0,3},{-3,1,2},{-2,-1,3},{-2,0,2}, {-2,1,1}, {-1,0,1}},
		},
	}

	for _, tc := range testcases {
		res := ThreeSum(tc.nums, tc.target)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to find the sum of three elements in the array %v is equal to `%d`, got %v, but want %v", tc.nums, tc.target, res, tc.expected)
		}
	}
}

func TestThreeSumClosestTarget(t *testing.T) {
	testcases := []struct {
		nums     []int
		target   int
		expected int
	}{
		{
			nums: []int{-1,2,1,4},
			target: 1,
			expected: 2,
		},
		{
			nums:     []int{-2, 1, 2, 0, -1},
			target:   1,
			expected: 1,
		},
		{
			nums:     []int{-2, 1, 1, 2, 0, -3, 3, -1},
			target:   2,
			expected: 2,
		},
		{
			nums:     []int{-2, 1, 1, 2, 0, -3, 3, -1},
			target:   7,
			expected: 6,
		},
	}

	for _, tc := range testcases {
		res := ThreeSumClosest(tc.nums, tc.target)

		if res != tc.expected {
			t.Fatalf("Failed to find the sum of the three element in the array %v is closest to the target %d, got %d, but want %d", tc.nums, tc.target, res, tc.expected)
		}
	}
}

func TestFourSumTarget(t *testing.T) {
	testcases := []struct {
		nums     []int
		target   int
		expected [][]int
	}{
		{
			nums:     []int{-2, 1, 2, 0, -1,0},
			target:   0,
			//[-2 1 2 -1] [-2 2 0 0] [1 0 -1 0]
			expected: [][]int{{-2,-1,1,2},{-2, 0, 0, 2}, {-1,0, 0, 1}},
		},
		{
			nums:     []int{-2, 1, 1, 2, 0, -3, 3, -1},
			target:   0,
			//[-3 -2 2 3] [-3 -1 1 3] [-3 0 1 2] [-2 -1 0 3] [-2 -1 1 2] [-2 0 1 1]
			expected: [][]int{{-3,-2,2,3},{-3,-1,1,3}, {-3,0,1,2},{-2,-1,0,3},{-2,-1,1,2}, {-2,0,1,1}},
		},
	}

	for _, tc := range testcases {
		res := FourSum(tc.nums, tc.target)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to find the four elements in the array %v is equal to the target %d, got %v, but want %v", tc.nums, tc.target, res, tc.expected)
		}
	}
}
