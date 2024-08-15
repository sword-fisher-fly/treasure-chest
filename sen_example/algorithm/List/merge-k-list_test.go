package List

import (
	"reflect"
	"testing"
)

func TestMergeKLists(t *testing.T) {
	testcases := []struct {
		arr1     []int
		arr2     []int
		arr3     []int
		arr4     []int
		expected []int
	}{
		{[]int{1,2}, []int{3},[]int{}, []int{}, []int{1,2,3}},
		{[]int{1, 2, 3}, []int{4, 5, 5}, []int{6, 7}, []int{8, 9}, []int{1, 2, 3, 4, 5, 5, 6, 7, 8, 9}},
		{[]int{10, 11, 12}, []int{1, 2}, []int{3, 4}, []int{5, 6, 7}, []int{1, 2, 3, 4, 5, 6, 7, 10, 11, 12}},
	}

	for _, tc := range testcases {
		l1 := ConstructListFromArray(tc.arr1)
		l2 := ConstructListFromArray(tc.arr2)
		l3 := ConstructListFromArray(tc.arr3)
		l4 := ConstructListFromArray(tc.arr4)

		res1 := ListToArray(MergeKLists([]*ListNode{l1, l2, l3, l4}))
		if !reflect.DeepEqual(res1, tc.expected) {
			t.Fatalf("Failed to merge k list, got %v, but want %v", res1, tc.expected)
		}

		l1 = ConstructListFromArray(tc.arr1)
		l2 = ConstructListFromArray(tc.arr2)
		l3 = ConstructListFromArray(tc.arr3)
		l4 = ConstructListFromArray(tc.arr4)
		res2 := ListToArray(MergeKListsII([]*ListNode{l1,l2,l3,l4}))
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to merge k listII, got %v, but want %v", res2, tc.expected)
		}
	}
}
