package Tree

import "fmt"

func BuildTreeFromPreOrderAndInOrder(preOrder, inOrder []int) *TreeNode {
	return buildTreeFromPreOrderAndInOrder(preOrder, 0, len(preOrder), inOrder, 0, len(inOrder))
}

func buildTreeFromPreOrderAndInOrder(preOrder []int, startPre, endPre int, inOrder []int, startIn, endIn int) *TreeNode {
	if startPre == endPre {
		return nil
	}
	if startIn == endIn {
		return nil
	}
	root := newTreeNode(preOrder[startPre])
	/*
	   	 1
	    / \
	    2
	   / \
	   3 4
	*/
	//[]int{1, 2, 3, 4}, []int{3, 2, 4, 1}
	// pos: 3 leftSize: 3
	// root.Left = build...(pre,1,4,in,0,3)
	// root.Right= build...(pre,4,4,in,4,4)
	/*
			   3
		      / \
		     9  20
		       / \
		      15  7
			preOrder: 3,9,20,15,7 inOrder: 9,3,15,20,7
			pos: 1, leftSize: 1
	*/
	pos := find(inOrder, startIn, endIn, preOrder[startPre])
	leftSize := distance(inOrder, startIn, preOrder[startPre])
	fmt.Printf("pos=%d, leftSize=%d\n", pos, leftSize)
	root.Left = buildTreeFromPreOrderAndInOrder(preOrder, startPre+1, startPre+1+leftSize, inOrder, startIn, startIn+leftSize)
	root.Right = buildTreeFromPreOrderAndInOrder(preOrder, startPre+1+leftSize, endPre, inOrder, pos+1, endIn)
	return root
}

func find(inOrder []int, startIn, endIn int, preFirst int) int {
	for i := startIn; i < endIn; i++ {
		if preFirst == inOrder[i] {
			return i
		}
	}
	return -1
}

func distance(inOrder []int, startIn int, rootVal int) int {
	var ans int
	for i := startIn; ; i++ {
		if inOrder[i] == rootVal {
			break
		}
		ans++
	}
	return ans
}
