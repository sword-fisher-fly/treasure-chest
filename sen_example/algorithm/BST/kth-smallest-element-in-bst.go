package BST

//https://leetcode-cn.com/problems/kth-smallest-element-in-a-bst/

func KthSmallest(root *TreeNode, k int) int {
	//Inorder
	var count, ret int
	inOrder(root, k, &count, &ret)
	return ret
}

func inOrder(root *TreeNode, k int, count, ret *int) {
	if root == nil {
		return
	}

	inOrder(root.Left, k, count, ret)
	*count = *count + 1
	if *count == k {
		*ret = root.Val
		return
	}
	inOrder(root.Right, k, count, ret)
}

func KthSmallestII(root *TreeNode, k int) int {
	stack := []*TreeNode{}
	for {
		for root != nil {
			stack = append(stack, root)
			root = root.Left
		}
		root = stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		k--
		if k == 0 {
			return root.Val
		}
		if k < 0 {
			break
		}
		root = root.Right
	}

	return -1
}
