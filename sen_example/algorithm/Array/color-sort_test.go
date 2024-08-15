package Array

import (
	"reflect"
	"testing"
)

func cloneNums(nums []int) []int {
	clone := make([]int, len(nums))
	copy(clone, nums)
	return clone
}
func TestSortColor(t *testing.T) {
	testcases := []struct {
		nums     []int
		expected []int
	}{
		{[]int{2, 1, 0, 2, 2, 1, 0, 1}, []int{0, 0, 1, 1, 1, 2, 2, 2}},
		{[]int{1, 2, 2, 1, 0, 1, 2, 0}, []int{0, 0, 1, 1, 1, 2, 2, 2}},
		{[]int{2, 2, 1, 0}, []int{0, 1, 2, 2}},
	}

	for _, tc := range testcases {
		res := SortColor(cloneNums(tc.nums))
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to sort color, got %v, but want %v", res, tc.expected)
		}

		res2 := SortColorII(cloneNums(tc.nums))
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to sort colorII, got %v, but want %v", res2, tc.expected)
		}

		res3 := SortColorIII(cloneNums(tc.nums))
		if !reflect.DeepEqual(res3, tc.expected) {
			t.Fatalf("Failed to sort colorIII, got %v, but want %v", res3, tc.expected)
		}

		res4 := SortColorIIII(cloneNums(tc.nums))
		if !reflect.DeepEqual(res4, tc.expected) {
			t.Fatalf("Failed to sort colorIIII, got %v, but want %v", res4, tc.expected)
		}
	}
}
