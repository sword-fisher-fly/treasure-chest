package Stack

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

func PreOrderTraverse(root *TreeNode) []int {
	if root == nil {
		return []int{}
	}
	stack := []*TreeNode{root}
	//res := []int{root.Val}
	var res []int
	for len(stack) != 0 {
		node := stack[0]
		stack = stack[1:]
		res = append(res, node.Val)
		if node.Left != nil {
			stack = append(stack, node.Left)
		}
		if node.Right != nil {
			stack = append(stack, node.Right)
		}
	}
	return res
}

func InOrderTraverse(root *TreeNode) []int {
	if root == nil {
		return []int{}
	}
	stack := []*TreeNode{}
	res := []int{}
	for {
		for root != nil {
			stack = append(stack, root)
			root = root.Left
		}
		if len(stack) == 0 {
			break
		}
		root = stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		res = append(res, root.Val)
		root = root.Right
	}
	return res
}

func PostOrderTraverse(root *TreeNode) []int {
	res := []int{}
	var p, q *TreeNode
	p = root
	stack := make([]*TreeNode, 0)
	flag := true
	for len(stack) > 0 || flag {
		flag = false
		for p != nil {
			stack = append(stack, p)
			p = p.Left
		}
		q = nil
		for len(stack) > 0 {
			p = stack[len(stack)-1]
			stack = stack[:len(stack)-1]
			if p.Right == q {
				res = append(res, p.Val)
				q = p
			} else {
				stack = append(stack, p)
				p = p.Right
				break
			}
		}
	}
	return res
}
