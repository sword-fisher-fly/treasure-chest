package Classic

import (
	"math"
	"strconv"
	"strings"
)

//http://leetcode.wang/leetcode-173-Binary-Search-Tree-Iterator.html

type BSTTreeNode struct {
	Left, Right *BSTTreeNode
	Val int
}

type BSTTree struct {
	*BSTTreeNode
}

func NewBSTFromSortedArray(nums []int) *BSTTreeNode {
	return convertedSortedArrayToBST(nums, 0, len(nums)-1)
}

func convertedSortedArrayToBST(nums []int, left, right int) *BSTTreeNode {
	if left > right {
		return nil
	}
	mid := left + (right-left)>>1
	root := &BSTTreeNode{nil, nil, nums[mid]}
	//fmt.Printf("nums[mid]=%d, left")
	root.Left = convertedSortedArrayToBST(nums, left, mid-1)
	root.Right = convertedSortedArrayToBST(nums, mid+1, right)
	return root
}

func NewBSTFromSortedArrayByIterator(nums []int) *BSTTreeNode {
	if len(nums) == 0 {
		return nil
	}
	root := &BSTTreeNode{nil, nil, -1}
	nodeQueue := []*BSTTreeNode{root}
	leftQueue, rightQueue := []int{0}, []int{len(nums)-1}
	for len(nodeQueue) > 0 {
		curNode := nodeQueue[0]
		nodeQueue = nodeQueue[1:]
		left, right := leftQueue[0], rightQueue[0]
		leftQueue, rightQueue =leftQueue[1:], rightQueue[1:]
		mid := (left+right)/2
		curNode.Val = nums[mid]
		if left <= mid -1 {
			curNode.Left = &BSTTreeNode{nil,nil,-1}
			nodeQueue = append(nodeQueue, curNode.Left)
			leftQueue = append(leftQueue, left)
			rightQueue = append(rightQueue, mid-1)
		}

		if right >= mid + 1 {
			curNode.Right = &BSTTreeNode{nil, nil, -1}
			nodeQueue = append(nodeQueue, curNode.Right)
			leftQueue = append(leftQueue, mid+1)
			rightQueue = append(rightQueue, right)
		}
	}
	return root
}

func NewBSTTree(nums []int) *BSTTree {
	root := NewBSTFromSortedArray(nums)
	return &BSTTree{root}
}

// Insert
func InsertBST(root *BSTTreeNode, val int) *BSTTreeNode {
	if root == nil {
		return &BSTTreeNode{Val:val}
	}
	cur := root
	pre := root
	for cur != nil {
		pre = cur
		if cur.Val > val {
			cur = cur.Left
		} else {
			cur = cur.Right
		}
	}
	node := &BSTTreeNode{Val:val}
	if val < pre.Val {
		pre.Left = node
	} else {
		pre.Right = node
	}
	return root
}

func InsertBSTByRecursive(root *BSTTreeNode, val int) *BSTTreeNode {
	if root == nil {
		return &BSTTreeNode{Val: val}
	}
	var pre *BSTTreeNode
	insertBSTByRecursiveHelper(root, &pre, val)
	return root
}

func insertBSTByRecursiveHelper(cur *BSTTreeNode, pre **BSTTreeNode, val int) {
	if cur == nil {
		node := &BSTTreeNode{Val:val}
		if val > (*pre).Val {
			(*pre).Right = node
		} else {
			(*pre).Left = node
		}
		return
	}

	*pre = cur
	if cur.Val > val {
		insertBSTByRecursiveHelper(cur.Left, pre, val)
	}

	if cur.Val < val {
		insertBSTByRecursiveHelper(cur.Right, pre, val)
	}
}

func (b *BSTTree) Insert(val int) {

}

// Delete
func deleteBSTNode(target *BSTTreeNode) *BSTTreeNode {
	if target == nil {
		return nil
	}
	if target.Right == nil {
		return target.Left
	}

	cur := target.Right
	for cur.Left != nil {
		cur = cur.Left
	}
	cur.Left = target.Left
	return target.Right
}

func DeleteBST(root *BSTTreeNode, val int) *BSTTreeNode {
	if root  == nil {
		return nil
	}
	cur := root
	var pre *BSTTreeNode
	for cur != nil {
		if cur.Val == val {
			break
		}
		pre = cur
		if cur.Val > val {
			cur = cur.Left
		} else {
			cur = cur.Right
		}
	}

	if pre == nil {
		// why not return nil directly
		return deleteBSTNode(cur)
	}
	if pre.Left != nil && pre.Left.Val == val {
		pre.Left =deleteBSTNode(cur)
	}

	if pre.Right != nil  && pre.Right.Val == val {
		pre.Right = deleteBSTNode(cur)
	}

	return root
}

// 1) 每一颗子树都是BST
// 2) 右子树的最左节点是右子树的最小值，且左子树的所有节点值均小于右子树的值
func DeleteBSTByRecursive(root *BSTTreeNode, val int) *BSTTreeNode {
	if root == nil {
		return nil
	}
	if root.Val == val {
		if root.Left == nil {
			return root.Right
		} else if root.Right == nil {
			return root.Left
		} else {
			cur := root.Right
			for cur.Left != nil {
				cur = cur.Left
			}
			cur.Left = root.Left

			// Delete root
			root = root.Right
			return root
		}
	}

	if root.Val > val {
		root.Left = DeleteBSTByRecursive(root.Left, val)
	}

	if root.Val < val {
		root.Right = DeleteBSTByRecursive(root.Right, val)
	}	

	return root
}

func (b *BSTTree) Delete(val int) {

}

// Search

func SearchBST(root *BSTTreeNode, val int) bool {
	// if root == nil {
	// 	return false
	// }
	stack := []*BSTTreeNode{}
	cur := root
	for cur != nil || len(stack) > 0 {
		if cur != nil {
			stack = append(stack, cur)
			cur = cur.Left
		} else {
			cur = stack[len(stack)-1]
			stack = stack[:len(stack)-1]
			if cur.Val == val {
				return true
			}
			cur = cur.Right
		}
	}
	return false
}

func SearchBSTByRecursive(root *BSTTreeNode, val int) bool {
	if root == nil {
		return false
	}
	if val == root.Val {
		return true
	} else if val < root.Val {
		return 	SearchBSTByRecursive(root.Left, val)

	}
	return SearchBSTByRecursive(root.Right, val)
}
func (b *BSTTree) Search(val int) bool {

	return false
}

// Iterator
/*
	Implement an iterator over a binary search tree(BST). Your iterator will be initialized
with the root node of the BST.
    It will provide two methods, Next() and HasNext(). Calling Next() will return the smallest number in the BST.
	Call HasNext() will return whether it reach the end of BST.

Note: 
   * Next() and HasNext() should run in average O(1) time and uses O(h) memory, where h is the height of the tree.
   * You may assume that Next() call will always be valid, that it, there will be at least a next smallest number in the BST when Next() is called.
*/

type BSTIterator struct {
	root *BSTTreeNode
	cur  *BSTTreeNode
	stack []*BSTTreeNode
}

func NewBSTIterator(root *BSTTreeNode) *BSTIterator {
	return &BSTIterator{root, root, make([]*BSTTreeNode, 0)}
}

func (b *BSTIterator) ResetCurrentNodeToRoot() {
	b.cur = b.root
}

func (b *BSTIterator) InOrderTraversal() []int {
	if b.root == nil {
		return []int{}
	}
	res := []int{}
	for b.cur != nil || len(b.stack) > 0 {
		if b.cur != nil {
			b.stack = append(b.stack, b.cur)
			b.cur = b.cur.Left
		} else {
			b.cur = b.stack[len(b.stack)-1]
			b.stack = b.stack[:len(b.stack)-1]
			res = append(res, b.cur.Val)
			b.cur = b.cur.Right
		}
	}

	return res 
}

func (b *BSTIterator) Next() int {
	res := -1
	for b.cur != nil || len(b.stack) != 0 {
		if b.cur != nil {
			b.stack = append(b.stack, b.cur)
			b.cur = b.cur.Left
		} else {
			b.cur = b.stack[len(b.stack)-1]
			b.stack = b.stack[:len(b.stack)-1]
			res = b.cur.Val
			b.cur = b.cur.Right
			break
		}
	}
	return res
}

func (b *BSTIterator) HasNext() bool {
	return b.cur != nil || len(b.stack) > 0
}

func SerializeBSTToSortedArray(root *BSTTreeNode) []int {
	res := []int{}
	stack := []*BSTTreeNode{}

	for root != nil || len(stack) != 0 {
		if root != nil {
			stack = append(stack, root)
			root = root.Left
		} else {
			root = stack[len(stack)-1]
			stack = stack[:len(stack)-1]
			res = append(res, root.Val)
			root = root.Right
		}
	}
	return res
}

func SerializeBSTToString(root *BSTTreeNode) string {
	if root == nil {
		return ""
	}

	stack := make([]*BSTTreeNode, 0)
	res := make([]int, 0)
	stack = append(stack, root)
	for len(stack) != 0 {
		n := len(stack)
		flag := false
		for i := 0; i < n; i++ {
			if stack[i] != nil {
				flag = true
			}
		}
		if !flag {
			break
		}
		for i := 0; i < n; i++ {
			cur := stack[0]
			stack = stack[1:]
			if cur != nil {
				res = append(res, cur.Val)
				stack = append(stack, cur.Left, cur.Right)
			} else {
				/*
						1
						\
						2
					   / \
					  3  4
				*/
				res = append(res, math.MinInt32)
				stack = append(stack, nil, nil)
			}
		}
	}
	for len(res) > 0 && res[len(res)-1] == math.MinInt32 {
		res = res[:len(res)-1]
	}
	ret := make([]string, len(res))
	for i := range res {
		if res[i] != math.MinInt32 {
			ret[i] = strconv.Itoa(res[i])
		} else {
			ret[i] = "null"
		}
	}
	return strings.Join(ret, ",")
}

