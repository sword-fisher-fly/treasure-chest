package BST

/*
   1) Construct a BST tree from a sorted array
   2) Implement insert, delete, search method of the BST
*/

type TreeNode struct {
	Left, Right *TreeNode
	Val         int
}

type ListNode struct {
	Val  int
	Next *ListNode
}

func newTreeNode(val int) *TreeNode {
	if val == -1 {
		return nil
	}
	return &TreeNode{Val: val, Left: nil, Right: nil}
}

func NewBSTFromSortedArray(arr []int) *TreeNode {

	return sortedArrayToBST(arr, 0, len(arr)-1)
}

func sortedArrayToBST(arr []int, start, end int) *TreeNode {
	if start > end {
		return nil
	}
	mid := (start + end) / 2
	root := newTreeNode(arr[mid])
	root.Left = sortedArrayToBST(arr, start, mid-1)
	root.Right = sortedArrayToBST(arr, mid+1, end)
	return root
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

func ConstructListFromArray(arr []int) *ListNode {
	if len(arr) == 0 {
		return nil
	}
	dummyHead := &ListNode{-1, nil}
	dummyHead.Next = &ListNode{arr[0], nil}
	head := dummyHead.Next
	for i := 1; i < len(arr); i++ {
		head.Next = &ListNode{arr[i], nil}
		head = head.Next
	}
	head.Next = nil
	return dummyHead.Next
}

func sortedListToBST(head *ListNode) *TreeNode {
	return sortedListToBSTHelper(head, listLength(head))
}

func sortedListToBSTHelper(head *ListNode, l int) *TreeNode {
	if l == 0 {
		return nil
	}
	if l == 1 {
		return newTreeNode(head.Val)
	}
	root := newTreeNode(kthNode(head, l/2+1).Val)
	root.Left = sortedListToBSTHelper(head, l/2)
	root.Right = sortedListToBSTHelper(kthNode(head, l/2+2), (l-1)/2)
	return root
}

func kthNode(head *ListNode, k int) *ListNode {
	k--
	for k > 0 {
		head = head.Next
		k--
	}
	return head
}

func listLength(head *ListNode) int {
	var n int
	for head != nil {
		n++
		head = head.Next
	}
	return n
}

func InOrderBST(root *TreeNode) []int {
	stack := make([]*TreeNode, 0)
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

// BST: Insert， Delete，Find，FindMin, FindMax
func InsertBST(node *TreeNode, val int) *TreeNode {
	if node == nil {
		node = newTreeNode(val)
		node.Left, node.Right = nil, nil
	} else if val < node.Val {
		node.Left = InsertBST(node.Left, val)
	} else if val > node.Val {
		node.Right = InsertBST(node.Right, val)
	}
	return node
}

func Find(node *TreeNode, val int) *TreeNode {
	if node == nil {
		return nil
	}

	if val < node.Val {
		return Find(node.Left, val)
	}
	if val > node.Val {
		return Find(node.Right, val)
	}
	return node
}

func FindMin(node *TreeNode) *TreeNode {
	if node == nil || node.Left == nil {
		return node
	}
	return FindMin(node.Left)
}

func FindMax(node *TreeNode) *TreeNode {
	if node.Left == nil || node.Right == nil {
		return node
	}
	return FindMax(node.Right)
}

func RemoveBST(node *TreeNode, val int) *TreeNode {
	var temp *TreeNode
	if node == nil {
		return nil
	} else if val < node.Val {
		node.Left = RemoveBST(node.Left, val)
	} else if val > node.Val {
		node.Right = RemoveBST(node.Right, val)
	} else if node.Left != nil && node.Right != nil {
		temp = FindMin(node.Right)
		node.Val = temp.Val
		node.Right = RemoveBST(node.Right, node.Val)
	} else {
		temp = node
		if node.Left == nil {
			node = node.Right
		} else if node.Right == nil {
			node = node.Left
		}
		temp = nil
	}
	return node
}
