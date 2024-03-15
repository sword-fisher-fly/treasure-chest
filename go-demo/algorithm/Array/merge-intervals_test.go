package Array

import (
	"reflect"
	"testing"
)

func TestMergeIntervals(t *testing.T) {
	testcases := []struct {
		arr      [][]int
		expected [][]int
	}{
		// {[][]int{{1, 3}, {2, 6}, {8, 10}, {15, 18}}, [][]int{{1, 6}, {8, 10}, {15, 18}}},
		// {[][]int{{1, 100}, {2, 6}, {8, 10}, {15, 18}}, [][]int{{1, 100}}},
		// {[][]int{{1, 4}, {4, 5}}, [][]int{{1, 5}}},
		{[][]int{{3, 4}, {1, 2}}, [][]int{{1, 2}, {3, 4}}},
	}

	for _, tc := range testcases {
		res := MergeIntervals(tc.arr)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to merge intervals, got %v, but want %v", res, tc.expected)
		}
	}
}
