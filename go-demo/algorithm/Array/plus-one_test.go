package Array

import (
	"reflect"
	"testing"
)

func TestPlusOne(t *testing.T) {
	testcases := []struct {
		digits    []int
		expeceted []int
	}{
		{[]int{1, 2, 3, 3}, []int{1, 2, 3, 4}},
		{[]int{9, 9, 9}, []int{1, 0, 0, 0}},
		{[]int{1, 0, 9, 9, 9}, []int{1, 1, 0, 0, 0}},
	}

	for _, tc := range testcases {
		res := PlusOne(tc.digits)
		if !reflect.DeepEqual(res, tc.expeceted) {
			t.Fatalf("Failed to plus one, got %v, but want %v", res, tc.expeceted)
		}
	}
}
