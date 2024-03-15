package List

import (
	"reflect"
	"testing"
)

func TestSerializedList(t *testing.T) {
	testcases := []struct {
		input    []int
		expected string
	}{
		{
			input:    []int{1, 2, 3},
			expected: "1->2->3",
		},
		{
			input:    []int{6, 4, 5, 3, 2, 9, 8},
			expected: "6->4->5->3->2->9->8",
		},
	}
	for _, tc := range testcases {
		l := ConstructListFromArray(tc.input)
		if tc.expected != SerializedList(l) {
			t.Fatalf("expected: %s, but got: %s", tc.expected, SerializedList(l))
		}
	}
}

func TestMergeTwoSortedList(t *testing.T) {
	testcases := []struct {
		arr1, arr2 []int
		expected   []int
	}{
		{
			arr1:     []int{1, 3, 4, 5},
			arr2:     []int{2, 6, 7, 8, 9},
			expected: []int{1, 2, 3, 4, 5, 6, 7, 8, 9},
		},
		{
			arr1:     []int{2, 3, 3, 4, 5},
			arr2:     []int{1, 2, 3, 5, 6},
			expected: []int{1, 2, 2, 3, 3, 3, 4, 5, 5, 6},
		},
		{
			arr1:     nil,
			arr2:     []int{1, 2, 3, 5, 6},
			expected: []int{1, 2, 3, 5, 6},
		},
		{
			arr1:     nil,
			arr2:     nil,
			expected: nil,
		},
	}
	for _, tc := range testcases {
		res := ListToArray(MergeTwoSortedList(ConstructListFromArray(tc.arr1), ConstructListFromArray(tc.arr2)))
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("merge %v and %v, got %v, but want %v", tc.arr1, tc.arr2, res, tc.expected)
		}
		res2 := ListToArray(MergeTwoSortedListII(ConstructListFromArray(tc.arr1), ConstructListFromArray(tc.arr2)))
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("II: failed to merge %v and %v, got %v, but want %v", tc.arr1, tc.arr2, res2, tc.expected)
		}
		if !reflect.DeepEqual(res, res2) {
			t.Fatalf("got %v <=> %v", res, res2)
		}


		res3 := ListToArray(MergeTwoListIII(ConstructListFromArray(tc.arr1), ConstructListFromArray(tc.arr2)))
		if !reflect.DeepEqual(res3, tc.expected) {
			t.Fatalf("III: failed to merge two list, got %v, but want %d", res3, tc.expected)
		}
	}
}

func TestReverseAndReverseII(t *testing.T) {
	testcases := []struct {
		input    []int
		expected []int
	}{
		{input: []int{1, 2, 3, 4, 5}, expected: []int{5, 4, 3, 2, 1}},
		{input: []int{1, 3, 5, 7}, expected: []int{7, 5, 3, 1}},
	}
	for _, tc := range testcases {
		res1 := ListToArray(Reverse(ConstructListFromArray(tc.input)))
		t.Logf("Reverse %v, result: %s", tc.input, SerializedList(Reverse(ConstructListFromArray(tc.input))))
		res2 := ListToArray(ReverseII(ConstructListFromArray(tc.input)))
		if !reflect.DeepEqual(res1, tc.expected) {
			t.Fatalf("Failed to reverse list, got %v, but want %v", res1, tc.expected)
		}
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to reverse list II, got %v, but want %v", res2, tc.expected)
		}
	}
}
