package Classic

import (
	"reflect"
	"testing"
)

func TestRemoveTarget(t *testing.T) {
	testcases := []struct{
		nums []int
		target int
		expected []int
	}{
		{
			nums: []int{3,2,4,5,0,1,2,3,7,8},
			target: 2,
			expected: []int{3,4,5,0,1,3,7,8},
		},
		{
			nums: []int{3,2,3,0,0,1,2,3,1},
			target: 0,
			expected: []int{3,2,3,1,2,3,1},
		},
		{
			nums: []int{0,0,0,0,0},
			target: 0,
			expected: []int{},
		},
	}

	for _, tc := range testcases {
		res := RemoveTarget(tc.nums, tc.target)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to remove `%d` in the array %v, got %v, but want %v", tc.target, tc.nums, res, tc.expected)
		}
	}
}

func TestMinSumLen(t *testing.T) {
	testcases := []struct{
		nums []int
		target int
		expected int
	}{
		{
			nums: []int{2,1,2,3,2,3,4},
			target: 7,
			expected: 2,
		},
		{
			nums: []int{1,2,3,5},
			target: 18,
			expected: 0,
		},
		{
			nums: []int{1,2,3,4},
			target: 10,
			expected: 4,
		},
	}

	for _, tc := range testcases {
		res := MinSubArrayLen(tc.nums, tc.target)

		if res != tc.expected {
			t.Fatalf("Failed to find target `%d` in `%v`, got length %d, but want length %d", tc.target, tc.nums, res, tc.expected)
		}
	}
}
