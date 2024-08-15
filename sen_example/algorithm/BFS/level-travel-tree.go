package BFS

type TreeNode struct {
	Val         int
	Left, Right *TreeNode
}

func newTreeNode(val int) *TreeNode {
	if val < 0 {
		return nil
	}
	return &TreeNode{val, nil, nil}
}

func ConstructTreeFromArray(arr []int) *TreeNode {
	if len(arr) == 0 {
		return nil
	}
	if !validTreeArrayLength(len(arr)) {
		//panic("Tree Array Length should be 2^n-1")
		return nil
	}

	tree := newTreeNode(arr[0])
	stack := []*TreeNode{tree}
	for i := 0; i < len(arr)/2; i++ {
		node := stack[0]
		stack = stack[1:]
		node.Left, node.Right = newTreeNode(arr[2*i+1]), newTreeNode(arr[2*i+2])
		if node.Left != nil {
			stack = append(stack, node.Left)
		}
		if node.Right != nil {
			stack = append(stack, node.Right)
		}
	}
	return tree
}

func LevelTraverseTree(tree *TreeNode) []int {
	if tree == nil {
		return []int{}
	}
	stack := []*TreeNode{tree}
	var res []int
	for len(stack) != 0 {
		count := len(stack)
		for i := 0; i < count; i++ {
			node := stack[0]
			res = append(res, node.Val)
			stack = stack[1:]
			if node.Left != nil {
				stack = append(stack, node.Left)
			}
			if node.Right != nil {
				stack = append(stack, node.Right)
			}
		}
	}
	return res
}

func validTreeArrayLength(l int) bool {
	for l&0x1 == 1 {
		l >>= 1
	}
	return l == 0
}
