package List

import (
	"reflect"
	"testing"
)

func TestAddTwoSum(t *testing.T) {
	testcases := []struct {
		arr1     []int
		arr2     []int
		expected []int
	}{
		{
			arr1:     []int{2, 3, 5},
			arr2:     []int{4, 7, 3},
			expected: []int{6, 0, 9},
		},
		{
			arr1:     []int{9, 9, 9, 9},
			arr2:     []int{9, 9, 9, 9, 9, 9},
			expected: []int{8, 9, 9, 9, 0, 0, 1},
		},
		//{
		//	arr1:     []int{9, 9, 9, 9},
		//	arr2:     []int{9, 9, 9, 9, 9, 9},
		//	expected: []int{8, 9, 9, 9, 0, 1},
		//},
	}
	for _, tc := range testcases {
		res := AddTwoSum(ConstructListFromArray(tc.arr1), ConstructListFromArray(tc.arr2))
		if !reflect.DeepEqual(ListToArray(res), tc.expected) {
			t.Fatalf("arr1: %v, arr2: %v, res: %v, expected: %v", tc.arr1, tc.arr2, ListToArray(res), tc.expected)
		}
		res2 := AddTwoSumII(ConstructListFromArray(tc.arr1), ConstructListFromArray(tc.arr2))
		if !reflect.DeepEqual(ListToArray(res2), tc.expected) {
			t.Fatalf("arr1: %v, arr2: %v, res2: %v, expected: %v", tc.arr1, tc.arr2, ListToArray(res), tc.expected)
		}
	}
}
