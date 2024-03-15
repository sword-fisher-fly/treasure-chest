package Classic

import (
	"reflect"
	"testing"
)

func TestSerializeAndDeserializeTree(t *testing.T) {
	for _, tc := range []struct {
		data     string
		expected string
	}{
		{
			data:     "1,2,3,4,null",
			expected: "1,2,3,4",
		},
		{
			data:     "1,2,null,3,4",
			expected: "1,2,null,3,4",
		},
		{
			data:     "1,2,3,null,null,4,5",
			expected: "1,2,3,null,null,4,5",
		},
		{
			data:     "1,null,2,null,null,3,4",
			expected: "1,null,2,null,null,3,4",
		},
	} {
		root := Deserialize(tc.data)

		ret := Serialize(root)

		if !reflect.DeepEqual(ret, tc.expected) {
			t.Fatalf("Failed to deserialize and serialize tree data, got %s, but want %s", ret, tc.expected)
		}
		//t.Logf("Raw string: %s, after deserialize and serialize is %s", tc.data, ret)
	}
}

func TestPreOrderTreeTraverse(t *testing.T) {
	for _, tc := range []struct {
		data string
		expected []int
	}{
		{
			data: "1,2,3",
			expected: []int{1,2,3},
		},
		{
			data: "1,null,3",
			expected: []int{1,3},
		},
		{
			/*
			     1
				/ \
			   2  3
			  / \ /\
			 4  5 6 7
			*/
			data: "1,2,3,4,5,6,7",
			expected: []int{1,2,4,5,3,6,7},
		},
		{
			data: "1,2,3,null,5,6",
			expected: []int{1,2,5,3,6},
		},
	}{
		root := Deserialize(tc.data)
		res := PreOrderTraverse(root)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to pre-order traverse the tree: %s, got %v, but want %v", tc.data, res, tc.expected)
		}

		res2 := PreOrderTreeTraverseUnifiedCodeFormat(root)
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to pre-order traverse the tree: %s, got %v, but want %v", tc.data, res2, tc.expected)
		}
	}
}

func TestInOrderTraverseTree(t *testing.T) {
	for _, tc := range []struct {
		data string
		expected []int
	}{
		{
			data: "1,2,3",
			expected: []int{2,1,3},
		},
		{
			data: "1,null,3",
			expected: []int{1,3},
		},
		{
			/*
			     1
				/ \
			   2  3
			  / \ /\
			 4  5 6 7
			*/
			data: "1,2,3,4,5,6,7",
			expected: []int{4,2,5,1,6,3,7},
		},
		{
			data: "1,2,3,null,5,6",
			expected: []int{2,5,1,6,3},
		},
	}{
		root := Deserialize(tc.data) 
		res := InOrderTraverseTree(root)
		t.Logf("inorder: %v", res) 
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to in-order traverse the tree: %s, got %v, but want %v", tc.data, res, tc.expected)
		}

		res2 := InOrderTreeTraverseUnifiedCodeFormat(root)
		t.Logf("in-order(union): %v", res2)
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to in-order traverse the tree: %s, got %v, but want %v", tc.data, res2, tc.expected)
		}
	}
}

// left->right->root
func TestPostOrderTreeTraverse(t *testing.T) {
	for _, tc := range []struct {
		data string
		expected []int
	}{
		{
			data: "1,2,3",
			expected: []int{2,3,1},
		},
		{
			data: "1,null,3",
			expected: []int{3,1},
		},
		{
			/*
			     1
				/ \
			   2  3
			  / \ /\
			 4  5 6 7
			*/
			data: "1,2,3,4,5,6,7",
			expected: []int{4,5,2,6,7,3,1},
		},
		{
			data: "1,2,3,null,5,6",
			expected: []int{5,2,6,3,1},
		},
	}{
		root := Deserialize(tc.data)
		res := PostOrderTraverse(root)
		t.Logf("post-order: %v", res)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to post-order traverse the root: %s, got %v, but want %v", tc.data, res, tc.expected)
		}

		res2 := PostOrderTreeTraverseUnifiedCodeFormat(root)
		t.Logf("post-order(union): %v", res2)
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to post-order traverse the root: %s, got %v, but want %v", tc.data, res2, tc.expected)
		}
	}
}

func TestIsSymmetricTree(t *testing.T) {
	for _, tc := range []struct {
		data     string
		expected bool
	}{
		{
			data:     "1,2,3,4,null",
			expected: false,
		},
		{
			data:     "1,2,null,3,4",
			expected: false,
		},
		{
			data:     "1,2,3,null,null,4,5",
			expected: false,
		},
		{
			data:     "1,null,2,null,null,3,4",
			expected: false,
		},
		{
			data: "",
			expected: true,
		},
		{
			data: "1",
			expected: true,
		},
		{
			data: "1,2,2,3,4,4,3",
			expected: true,
		},
		{
			data: "1,2,2,3,4,4,3,5,6,7,8,8,7,6,5",
			expected: true,
		},
	}{
		tree := Deserialize(tc.data)

		res := IsSymmetricTree(tree)
		if res != tc.expected {
			t.Fatalf("Failed to judge whether a tree(%s) is symmetric or not, got %t, but want %t", Serialize(tree), res, tc.expected)
		}
	}
}

func TestRevertTree(t *testing.T) {
	testcases := []struct{
		data string
		expected string
	}{
		{
			data: "1,2,3",
			expected: "1,3,2",
		},
		{
			data: "1,2,3,4,5,6,7",
			expected: "1,3,2,7,6,5,4",
		},
	}

	for _, tc := range testcases {
		root := Deserialize(tc.data)

		res := Serialize(RevertTree(root))

		if res != tc.expected {
			t.Fatalf("Failed to revert tree `%s`, got %s, but want %s", tc.data, res, tc.expected)
		}

		root2 := Deserialize(tc.data)
		res2 := Serialize(RevertTreePreOrder(root2))
		if res2 != tc.expected {
			t.Fatalf("Failed to revert tree(PreOrder) `%s`, got %s, but want %s", tc.data, res2, tc.expected)
		}

		root3 := Deserialize(tc.data)
		res3 := Serialize(RevertTreePreOrder(root3))
		if res3 != tc.expected {
			t.Fatalf("Failed to revert tree(PreOrderII) `%s`, got %s, but want %s", tc.data, res3, tc.expected)
		}

		root4 := Deserialize(tc.data)
		res4 := Serialize(RevertTreeBFS(root4))
		if res4 != tc.expected {
			t.Fatalf("Failed to revert tree(BFS) `%s`, got %s, but want %s", tc.data, res4, tc.expected)
		}
	}
}

func TestLevelTraverse(t *testing.T) {
	testcases := []struct{
		data string
		expected [][]int
	}{
		{
			data: "1,2,3",
			expected: [][]int{{1},{2,3}},
		},
		{
			data: "1,null,3",
			expected: [][]int{{1},{3}},
		},
		{
			/*
			     1
				/ \
			   2  3
			  / \ /\
			 4  5 6 7
			*/
			data: "1,2,3,4,5,6,7",
			expected: [][]int{{1},{2,3},{4,5,6,7}},
		},
		{
			data: "1,2,3,null,5,6",
			expected: [][]int{{1},{2,3}, {5,6}},
		},
	}
	for _, tc := range testcases {
		tree := Deserialize(tc.data)

		res := LevelTraverseBFS(tree)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to level traverse tree(BFS) `%s`, got %v, but want %v", tc.data, res, tc.expected)
		}
		res2 := LevelTraverseDFS(tree)
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to level traverse tree(DFS) `%s`, got %v, but want %v", tc.data, res2, tc.expected)
		}
	}
}
func TestGetMinDepth(t *testing.T) {
	testcases := []struct{
		data string
		expected int
	}{
		{data: "1,2", expected: 2},
		{data:"3,9,20,null,null,15,7",expected: 2},
		{data:"3,9,20,15,7,null,null",expected: 2},
	}

	for _, tc := range testcases {
		tree := Deserialize(tc.data)

		res1 := GetMinDepth(tree)
		if res1 != tc.expected {
			t.Fatalf("Failed to get min depth of the tree %s, got %d, but want %d", tc.data, res1, tc.expected)
		}

		res2 := GetMinDepthII(tree)
		if res2 != tc.expected {
			t.Fatalf("Failed to get min depth of the treeII %s, got %d, but want %d", tc.data, res2, tc.expected)
		}
	}
}

func TestGetMaxDepth(t *testing.T) {
	testcases := []struct{
		data string
		expected int
	}{
		{data: "1,2", expected: 2},
		{data:"3,9,20,null,null,15,7",expected: 3},
		{data:"3,9,20,15,7,null,null",expected: 3},
	}

	for _, tc := range testcases {
		tree := Deserialize(tc.data)
		res1 := GetMaxDepth(tree)
		if res1 != tc.expected {
			t.Fatalf("Failed to get max depth of the tree %s, got %d, but want %d", tc.data, res1, tc.expected)
		}
		res2 := GetMaxDepth(tree)
		if res2 != tc.expected {
			t.Fatalf("Failed to get max depthII of the tree %s, got %d, but want %d", tc.data, res2, tc.expected)
		}
	}

}

func TestSumOfLeftLeaves(t *testing.T) {
	testcases := []struct{
		data string
		expected int
	}{
		/*
		     3
			/ \
		   9  20
		  /   / \
		 11	 15  7 	 
		*/
		{data: "3,9,20,null,null,15,7", expected: 24},
		{data: "3,9,20,11,null,15,7", expected: 26},
		{data:"1,2,3", expected: 2},
	}

	for _, tc := range testcases {
		tree := Deserialize(tc.data)
		sum1 := SumOfLeftLeaves(tree)
		if sum1 != tc.expected {
			t.Fatalf("Failed to get the sum of all the left leaves(%s), got %d, but want %d", tc.data, sum1, tc.expected)
		}

		tree2 := Deserialize(tc.data)
		sum2 := SumOfLeftLeavesII(tree2)
		if sum2 != tc.expected {
			t.Fatalf("Failed to get the sum of all the left leavesII(%s), got %d, but want %d", tc.data, sum2, tc.expected)
		}

		tree3 := Deserialize(tc.data)
		ret := SumOfLeftLeavesIII(tree3)
		if ret != tc.expected {
			t.Fatalf("Failed to calculate the sum of left node for the tree `%s`, got %d, but want %d", tc.data, ret, tc.expected)
		}
	}
}

/*
// PreOrder: [3,9,20,15,7]
// InOrder:  [9,3,15,20,7]
// Output: [3,9,20,null,null,15,7]
*/
func TestBuildTreeFromPreOrderAndInOrder(t *testing.T) {
	testcases := []struct{
		preOrder, inOrder []int 
		expected string
	}{
		{preOrder: []int{3,9,20,15,7}, inOrder: []int{9,3,15,20,7}, expected: "3,9,20,null,null,15,7"},
		{preOrder: []int{1,2,3}, inOrder: []int{2,1,3}, expected: "1,2,3"},
	}

	for _, tc := range testcases {
		root := BuildTreeFromPreOrderAndInOrder(tc.preOrder, tc.inOrder)

		res := Serialize(root)
		if res != tc.expected {
			t.Fatalf("Failed to build tree from preOrder: %v and inOrder: %v, got %s, but want %s", tc.preOrder, tc.inOrder, res, tc.expected)
		}
	}
}

func TestBuildTreeFromInOrderAndPostOrder(t *testing.T) {
	testcases := []struct{
		inOrder, postOrder []int
		expected string
	}{
		{inOrder: []int{2,1,3}, postOrder: []int{2,3,1}, expected: "1,2,3"},
		{inOrder: []int{1,2}, postOrder: []int{2,1}, expected: "1,null,2"},
		{inOrder: []int{9,3,15,20,7}, postOrder: []int{9,15,7,20,3}, expected: "3,9,20,null,null,15,7"},
	}

	for _, tc := range testcases {
		tree := BuildTreeFromInOrderAndPostOrder(tc.inOrder, tc.postOrder)
		res := Serialize(tree)
		if res != tc.expected {
			t.Fatalf("Failed to build a tree from inOrder:%v and postOrder:%v, got %s, but want %s", tc.inOrder, tc.postOrder, res, tc.expected)
		}
	}
}
