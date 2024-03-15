package Stack

import (
	"reflect"
	"testing"
)

/*
-1: represent the nil node

   [1,2,-1,3,4,-1,-1]
     1
    / \
    2
   / \
   3 4
    0 1 2   3  4 5  6
   [3,9,20,-1,-1,15,7]
     3
    / \
   9  20
      / \
     15  7
*/

func TestTreeTraverse(t *testing.T) {
	testcases := []struct {
		arr                          []int
		preOrder, inOrder, postOrder []int
	}{
		{[]int{1, 2, -1, 3, 4, -1, -1}, []int{1, 2, 3, 4}, []int{3, 2, 4, 1}, []int{3, 4, 2, 1}},
		{[]int{3, 9, 20, -1, -1, 15, 7}, []int{3, 9, 20, 15, 7}, []int{9, 3, 15, 20, 7}, []int{9, 15, 7, 20, 3}},
	}

	for _, tc := range testcases {
		root := ConstructTreeFromArray(tc.arr)
		preOrder := PreOrderTraverse(root)
		inOrder := InOrderTraverse(root)
		postOrder := PostOrderTraverse(root)
		if !reflect.DeepEqual(preOrder, tc.preOrder) {
			t.Fatalf("Failed to pre-order tree, got %v, but want %v", preOrder, tc.preOrder)
		}

		if !reflect.DeepEqual(inOrder, tc.inOrder) {
			t.Fatalf("Failed to in-order tree, got %v, but want %v", inOrder, tc.inOrder)
		}

		if !reflect.DeepEqual(postOrder, tc.postOrder) {
			t.Fatalf("Failed to post-order tree, got %v, but want %v", postOrder, tc.postOrder)
		}
	}
}
