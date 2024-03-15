package BST

import (
	"reflect"
	"testing"
)

func TestBSTConstructorFromArray(t *testing.T) {
	testscases := []struct {
		arr      []int
		expected []int
	}{
		{[]int{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, []int{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}},
		{[]int{1, 2, 3, 4, 5}, []int{1, 2, 3, 4, 5}},
	}

	for _, tc := range testscases {
		res := InOrderBST(NewBSTFromSortedArray(tc.arr))
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to construct BST, got %v, but want %v", res, tc.expected)
		}
	}
}

func TestBSTOperation(t *testing.T) {
	testcases := []struct {
		name     string
		arr      []int
		remove   []int
		insert   []int
		expected []int
	}{
		{"array1", []int{1, 2, 3, 4, 5, 6, 7, 8, 9}, []int{5}, []int{10}, []int{1, 2, 3, 4, 6, 7, 8, 9, 10}},
		{"array2", []int{1, 2, 3, 4, 5, 6, 7, 8, 9}, []int{2, 3}, []int{10, 11}, []int{1, 4, 5, 6, 7, 8, 9, 10, 11}},
	}

	for _, tc := range testcases {
		t.Run(tc.name, func(t *testing.T) {
			tree := NewBSTFromSortedArray(tc.arr)
			for _, v := range tc.insert {
				InsertBST(tree, v)
			}
			for _, v := range tc.remove {
				RemoveBST(tree, v)
			}

			res := InOrderBST(tree)
			if !reflect.DeepEqual(res, tc.expected) {
				t.Errorf("Failed to test insert/delete operation on %s, got %v, but want %v", tc.name, res, tc.expected)
			}
		})
	}
}

func TestBSTConstructorFromList(t *testing.T) {
	testscases := []struct {
		arr      []int
		expected []int
	}{
		{[]int{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, []int{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}},
		{[]int{1, 2, 3, 4, 5}, []int{1, 2, 3, 4, 5}},
	}

	for _, tc := range testscases {
		list := ConstructListFromArray(tc.arr)
		tree := sortedListToBST(list)
		res := InOrderBST(tree)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to construct BST, got %v, but want %v", res, tc.expected)
		}
	}
}
