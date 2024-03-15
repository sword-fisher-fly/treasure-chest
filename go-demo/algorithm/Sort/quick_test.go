package Sort

import (
	"reflect"
	"testing"
)

func TestQuickSort(t *testing.T) {
	testcases := []struct {
		input    []int
		expected []int
	}{
		{
			input:    []int{7, 8, 5, 4, 9, 2, 1},
			expected: []int{1, 2, 4, 5, 7, 8, 9},
		},
		{
			input:    []int{1, 2, 3, 4, 5},
			expected: []int{1, 2, 3, 4, 5},
		},
		{
			input:    []int{9, 8, 7, 6, 5, 4, 3, 2, 1},
			expected: []int{1, 2, 3, 4, 5, 6, 7, 8, 9},
		},
	}

	for _, tc := range testcases {
		res := QuickSort(tc.input)
		if !reflect.DeepEqual(tc.expected, res) {
			t.Fatalf("arr: %v, got %v, but want %v", tc.input, res, tc.expected)
		}
	}
}
