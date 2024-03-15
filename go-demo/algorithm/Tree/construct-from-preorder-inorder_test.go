package Tree

import (
	"reflect"
	"testing"
)

/*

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

func TestConstructFromPreOrderAndInOrder(t *testing.T) {
	testcases := []struct {
		preOrder  []int
		inOrder   []int
		postOrder []int
	}{
		{[]int{1, 2, 3, 4}, []int{3, 2, 4, 1}, []int{3, 4, 2, 1}},
		{[]int{3, 9, 20, 15, 7}, []int{9, 3, 15, 20, 7}, []int{9, 15, 7, 20, 3}},
	}

	for _, tc := range testcases {
		res := PostOrderTraverse(BuildTreeFromPreOrderAndInOrder(tc.preOrder, tc.inOrder))
		if !reflect.DeepEqual(res, tc.postOrder) {
			t.Fatalf("Failed to build tree form preOrder[%v] and inOrder[%v], postOrder got %v,  but want %v", tc.preOrder, tc.inOrder, res, tc.postOrder)
		}
	}
}
