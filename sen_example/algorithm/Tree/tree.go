package Tree

import (
	"container/list"
	"strconv"
)

type TreeNode struct {
	Left, Right *TreeNode
	Val         int
}

func newTreeNode(val int) *TreeNode {
	if val < 0 {
		return nil
	}
	return &TreeNode{nil, nil, val}
}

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

func (n *TreeNode) String() string {
	if n == nil {
		return "-1"
	}
	return strconv.Itoa(n.Val)
}

func ConstructTreeFromArray(arr []int) *TreeNode {
	//arr[i].Left = arr[2*i+1] arr[i].Right = arr[2*i+2]
	if len(arr) == 0 {
		return nil
	}
	root := newTreeNode(arr[0])
	var stack []*TreeNode
	stack = append(stack, root)
	for i := 0; i < len(arr)/2; i++ {
		if arr[i] >= 0 {
			// (1)
			//node := stack[i]
			//node.Left, node.Right = newTreeNode(arr[2*i+1]), newTreeNode(arr[2*i+2])
			//stack = append(stack, node.Left, node.Right)
			// (2) less space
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
	}
	return root
}

func PreOrderTraverse(root *TreeNode) []int {
	res := []int{}
	PreOrderTraverseHelper(root, &res)
	return res
}

func PreOrderTraverseHelper(root *TreeNode, res *[]int) {
	if root != nil {
		*res = append(*res, root.Val)
		PreOrderTraverseHelper(root.Left, res)
		PreOrderTraverseHelper(root.Right, res)
	}
}

func InOrderTraverse(root *TreeNode) []int {
	res := []int{}
	InOrderTraverseHelper(root, &res)
	return res
}

func InOrderTraverseHelper(root *TreeNode, res *[]int) {
	if root != nil {
		InOrderTraverseHelper(root.Left, res)
		*res = append(*res, root.Val)
		InOrderTraverseHelper(root.Right, res)
	}
}

func PostOrderTraverse(root *TreeNode) []int {
	res := []int{}
	PostOrderTraverseHelper(root, &res)
	return res
}

func PostOrderTraverseHelper(root *TreeNode, res *[]int) {
	if root != nil {
		PostOrderTraverseHelper(root.Left, res)
		PostOrderTraverseHelper(root.Right, res)
		*res = append(*res, root.Val)
	}
}

func LevelTraverse(root *TreeNode) []int {
	if root == nil {
		return []int{}
	}
	stack := []*TreeNode{root}
	var res []int
	for len(stack) > 0 {
		n := len(stack)
		for i := 0; i < n; i++ {
			cur := stack[0]
			res = append(res, cur.Val)
			stack = stack[1:]
			if cur.Left != nil {
				stack = append(stack, cur.Left)
			}
			if cur.Right != nil {
				stack = append(stack, cur.Right)
			}
		}
	}
	return res
}

func LevelTraverseI(root *TreeNode) [][]int {
	if root == nil {
		return [][]int{}
	}
	queue := []*TreeNode{root}
	var res [][]int
	for len(queue) > 0 {
		curLen := len(queue)
		curLevel := []int{}
		for i := 0; i < curLen; i++ {
			node := queue[0]
			queue = queue[1:]
			if node.Left != nil {
				queue = append(queue, node.Left)
			}
			if node.Right != nil {
				queue = append(queue, node.Right)
			}
			curLevel = append(curLevel, node.Val)
		}
		res = append(res, curLevel)
	}
	return res
}

func LevelTraverseII(root *TreeNode) [][]int {
	if root == nil {
		return [][]int{}
	}
	var res [][]int
	queue := list.New()
	queue.PushFront(root)
	for queue.Len() > 0 {
		curLevel := []int{}
		levelLen := queue.Len()
		for i := 0; i < levelLen; i++ {
			node := queue.Remove(queue.Back()).(*TreeNode)
			curLevel = append(curLevel, node.Val)
			if node.Left != nil {
				queue.PushFront(node.Left)
			}
			if node.Right != nil {
				queue.PushFront(node.Right)
			}
		}
		res = append(res, curLevel)
	}
	return res
}

func LevelTraverseIII(root *TreeNode) [][]int {
	return dfsLevelTraverseIII(root, 0, [][]int{})
}

func dfsLevelTraverseIII(root *TreeNode, level int, res [][]int) [][]int {
	if root == nil {
		return res
	}

	if level == len(res) {
		res = append(res, []int{root.Val})
	} else {
		res[level] = append(res[level], root.Val)
	}
	res = dfsLevelTraverseIII(root.Left, level+1, res)
	res = dfsLevelTraverseIII(root.Right, level+1, res)
	return res
}
