package List

import (
	"reflect"
	"testing"
)

func TestRemoveNthFromEnd(t *testing.T) {
	testcases := []struct {
		arr      []int
		n        int
		expected []int
	}{
		{[]int{1, 2, 3, 4, 5}, 2, []int{1, 2, 3, 5}},
		{[]int{1}, 1, nil},
		{[]int{1, 2}, 1, []int{1}},
	}

	for _, tc := range testcases {
		res := ListToArray(RemoveNthFromEnd(ConstructListFromArray(tc.arr), tc.n))
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to remove nth from end: %v:%d, want %v, but got %v", tc.arr, tc.n, tc.expected, res)
		}

		res2 := ListToArray(RemoveNthFromEndII(ConstructListFromArray(tc.arr), tc.n))
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to remove nth from end II: %v:%d, want %v, but got %v", tc.arr, tc.n, tc.expected, res2)
		}

		res3 := ListToArray(RemoveNthFromEndIII(ConstructListFromArray(tc.arr), tc.n))
		if !reflect.DeepEqual(res3, tc.expected) {
			t.Fatalf("Failed to remove nth from end III: %v:%d, want %v, but got %v", tc.arr, tc.n, tc.expected, res3)
		}
	}

}
