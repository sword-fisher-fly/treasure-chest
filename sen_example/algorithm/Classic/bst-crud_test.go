package Classic

import (
	"reflect"
	"testing"
)

func TestNewBSTFromSortedArray(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected []int
	}{
		{
			arr: []int{1},
			expected: []int{1},
		},
		{
			arr: []int{1,2,3},
			expected: []int{1,2,3},
		},
		{
			arr: []int{1,2,3,4,5,6,7,8,9},
			expected: []int{1,2,3,4,5,6,7,8,9},
		},
		{
			arr: []int{1,3,5,7,9,11,13,15,17},
			expected: []int{1,3,5,7,9,11,13,15,17},
		},
	}

	for _, tc := range testcases {
		res1 := SerializeBSTToSortedArray(NewBSTFromSortedArrayByIterator(tc.arr))

		if !reflect.DeepEqual(res1, tc.expected) {
			t.Fatalf("Failed to construct bst from sorted array(iterator): %v, got %v, but want %v", tc.arr, res1, tc.expected)
		}

		res2 := SerializeBSTToSortedArray(NewBSTFromSortedArray(tc.arr))

		t.Logf("Recursive serialize: %s", SerializeBSTToString(NewBSTFromSortedArray(tc.arr)))
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to construct bst from sorted array: %v, got %v, but want %v", tc.arr, res2, tc.expected)
		}
	}
}

func TestBSTIterator(t *testing.T) {
	type Item struct {
		val int
		flag bool
	}
    testcases := []struct{
		arr []int
		inorder []int
		expected []Item 
	}{
		{
			arr: []int{1},
			inorder: []int{1},
			expected: []Item{{1, true},{-1, false}},
		},
		{
			arr: []int{1,2,3},
			inorder: []int{1,2,3},
			expected: []Item{{1,true},{2,true},{3, true},{-1, false}},
		},
		{
			arr: []int{1,2,3,4,5,6,7,8,9},
			inorder: []int{1,2,3,4,5,6,7,8,9},
			expected: []Item{{1,true},{2,true},{3,true},{4,true},{5,true},{6,true},{7,true},{8,true},{9,true},{-1,false}},
		},
		{
			arr: []int{1,3,5,7,9,11,13,15,17},
			inorder: []int{1,3,5,7,9,11,13,15,17},
			expected: []Item{{1,true},{3, true},{5,true},{7,true},{9,true},{11,true},{13,true},{15,true},{17,true},{-1, false}},
		},
	}
	
	for _, tc := range testcases {
		bst := NewBSTFromSortedArray(tc.arr)

		bstIterator := NewBSTIterator(bst)

		if !reflect.DeepEqual(bstIterator.InOrderTraversal(), tc.inorder) {
			t.Fatalf("Failed to traverse bst tree %v in-order sequence, got %v, but want %v", tc.arr,bstIterator.InOrderTraversal(), tc.inorder)
		}

		bstIterator.ResetCurrentNodeToRoot()

		for _, item := range tc.expected {
			hasNext := bstIterator.HasNext()
			next := bstIterator.Next()
			if item.val != next || item.flag != hasNext {
				t.Fatalf("Failed to iterator bst: %v, got next:%v hasNext: %t, but want next:%v hasNext: %t", tc.arr, next, hasNext, item.val, item.flag)
			}
		}
	}
}


//BST: create, delete, search

func TestBSTCURDOperation(t *testing.T) {
	testcases := []struct{
		arr []int
		insertVal int
		deleteVal int
		searchVal int
		expected []int
		got      bool
	}{
		{
			arr: []int{1},
			insertVal: 2,
			deleteVal: 1,
			searchVal: 2,
			expected: []int{2},
			got: true,
		},
		{
			arr: []int{1,2,3},
			insertVal: 4,
			deleteVal: 2,
			searchVal: 2,
			expected: []int{1,3,4},
			got: false,
		},
		// {
		// 	arr: []int{1,2,3,4,5,6,7,8,9},
		// 	insertVal: 5,
		// 	expected: []int{1,2,3,4,5,5,6,7,8,9},
		// },
		{
			arr: []int{1,3,5,7,9,11,13,15,17},
			insertVal: 6,
			deleteVal: 5,
			searchVal: 11,
			expected: []int{1,3,6,7,9,11,13,15,17},
			got: true,
		},
	}

	for _, tc := range testcases {
		bst1 := NewBSTFromSortedArray(tc.arr)
		bst1 = InsertBST(bst1, tc.insertVal)
		bst1 = DeleteBST(bst1, tc.deleteVal)
		got1 := SearchBST(bst1, tc.searchVal)
		inOrder1 := SerializeBSTToSortedArray(bst1)
		if !reflect.DeepEqual(inOrder1, tc.expected) {
			t.Fatalf("Failed to insert `%d` and delete `%d` in bst %v, got %v, but want %v", tc.insertVal, tc.deleteVal, tc.arr, inOrder1, tc.expected)
		}

		if got1 != tc.got {
			t.Fatalf("Failed to search `%d` in bst %v, got %t, but want %t", tc.searchVal, SerializeBSTToSortedArray(bst1), got1, tc.got)
		}

		bst2 := NewBSTFromSortedArray(tc.arr)
		bst2 = InsertBSTByRecursive(bst2, tc.insertVal)
		bst2 = DeleteBSTByRecursive(bst2, tc.deleteVal)
		got2 := SearchBSTByRecursive(bst2, tc.searchVal)
		inOrder2 := SerializeBSTToSortedArray(bst2)
		if !reflect.DeepEqual(inOrder2, tc.expected) {
			t.Fatalf("Failed to insert `%d` and delete `%d` in bst %v(Recursive), got %v, but want %v", tc.insertVal, tc.deleteVal, tc.arr, inOrder2, tc.expected)
		}

		if got2 != tc.got {
			t.Fatalf("Failed to search `%d` in bst %v(Recursive), got %t, but want %t", tc.searchVal, SerializeBSTToSortedArray(bst2), got2, tc.got)
		}
	}
}
