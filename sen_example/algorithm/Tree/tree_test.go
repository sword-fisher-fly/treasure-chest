package Tree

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
		arr       []int
		preOrder  []int
		inOrder   []int
		postOrder []int
		level     []int
	}{
		{[]int{1, 2, -1, 3, 4, -1, -1}, []int{1, 2, 3, 4}, []int{3, 2, 4, 1}, []int{3, 4, 2, 1}, []int{1, 2, 3, 4}},
		{[]int{3, 9, 20, -1, -1, 15, 7}, []int{3, 9, 20, 15, 7}, []int{9, 3, 15, 20, 7}, []int{9, 15, 7, 20, 3}, []int{3, 9, 20, 15, 7}},
		{[]int{3, 0, 4, -1, 2, -1, -1, -1, -1, 1, -1, -1, -1, -1, -1}, []int{3, 0, 2, 1, 4}, []int{0, 1, 2, 3, 4}, []int{1, 2, 0, 4, 3}, []int{3, 0, 4, 2, 1}},
	}
	for _, tc := range testcases {
		tree := ConstructTreeFromArray(tc.arr)
		preOrder := PreOrderTraverse(tree)
		inOrder := InOrderTraverse(tree)
		postOrder := PostOrderTraverse(tree)
		if !reflect.DeepEqual(preOrder, tc.preOrder) {
			t.Fatalf("Failed to get preOrder tree, got %v, but want %v", preOrder, tc.preOrder)
		}

		if !reflect.DeepEqual(inOrder, tc.inOrder) {
			t.Fatalf("Failed to get inOrder tree, got %v, but want %v", inOrder, tc.inOrder)
		}

		if !reflect.DeepEqual(postOrder, tc.postOrder) {
			t.Fatalf("Failed to get postOrder tree, got %v, but want %v", postOrder, tc.postOrder)
		}

		leverOrder := LevelTraverse(tree)
		if !reflect.DeepEqual(leverOrder, tc.level) {
			t.Fatalf("Failed to get level order, got %v, but want %v", leverOrder, tc.level)
		}

		levelTraverseI := LevelTraverseI(tree)
		levelTraverseII := LevelTraverseII(tree)
		levelTraverseIII := LevelTraverseIII(tree)

		t.Logf("Level traverse I: %v", levelTraverseI)
		t.Logf("Level traverse II: %v", levelTraverseII)
		t.Logf("Level traverse III: %v", levelTraverseIII)
	}
}
