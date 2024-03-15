package Array

import (
	"reflect"
	"testing"
)

func TestTwoSum(t *testing.T) {
	testcases := []struct {
		input    []int
		target   int
		expected []int
	}{
		{
			input:    []int{2, 2},
			target:   4,
			expected: []int{0, 1},
		},
		{
			input:    []int{2, 7, 5, 4, 3, 9},
			target:   9,
			expected: []int{0, 1},
		},
		{
			input: []int{2,3,3,5},
			target: 6,
			expected: []int{1,2},
		},
		{
			input: []int{2,1,4,5,4,9},
			target: 8,
			expected: []int{2,4},
		},
	}

	for _, tc := range testcases {
		res1 := TwoSum(tc.input, tc.target)
		res2 := TwoSumII(tc.input, tc.target)
		res3 := TwoSumIII(tc.input, tc.target)
		if !reflect.DeepEqual(res1, tc.expected) {
			t.Fatalf("got %v, but want %v", res1, tc.expected)
		}

		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("got %v, but want %v", res2, tc.expected)
		}

		if !reflect.DeepEqual(res3, tc.expected) {
			t.Fatalf("got %v, but want %v", res3, tc.expected)
		}
	}
}
