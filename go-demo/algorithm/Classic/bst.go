package Classic

import (
	"math"
)

//https://leetcode.wang/leetCode-98-Validate-Binary-Search-Tree.html
func IsValidBST(root *TreeNode) bool {
	stack := []*TreeNode{}
	inOrder := math.MinInt
	for len(stack) > 0 ||  root != nil {
		for root != nil {
			stack = append(stack, root)
			root = root.Left
		}
		root = stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		if root.Val <= inOrder {
			return false
		}
		inOrder = root.Val
		root = root.Right
	}
	return true
}

func IsValidBSTII(root *TreeNode) bool {
	stack := []*TreeNode{}
	preVal := math.MinInt
	curNode := root
	for len(stack) != 0 || curNode != nil {
		if curNode != nil {
			stack = append(stack, curNode)
			curNode = curNode.Left
		} else {
			curNode = stack[len(stack)-1]
			stack = stack[:len(stack)-1]
			if curNode.Val < preVal {
				return false
			}
			preVal = curNode.Val
			curNode = curNode.Right
		}
	}
	return true
}

func IsValidBSTIII(root *TreeNode) bool {
	preVal := math.MinInt
	return isValidBSTIIIHelper(root, &preVal)
}

func isValidBSTIIIHelper(root *TreeNode, preVal *int) bool {
	if root == nil {
		return true
	}
	left := isValidBSTIIIHelper(root.Left, preVal)
	if *preVal > root.Val {
		return false
	}
	*preVal = root.Val
	right := isValidBSTIIIHelper(root.Right, preVal)
	return left && right
}



// https://mp.weixin.qq.com/s?__biz=MzUxNjY5NTYxNA==&mid=2247485155&idx=1&sn=0ceeecc5ca1385049b39a81bedcaecfa&scene=21#wechat_redirect
// 裁剪二叉搜索树




func SortedArrayToBST(nums []int) *TreeNode {
	root := sortedArrayToBSTHelper(nums, 0, len(nums)-1)
	return root
}

func sortedArrayToBSTHelper(nums []int, left, right int) *TreeNode {
	if left > right {
		return nil
	}
	mid := left + (right-left)>>1
	root := newTreeNode(nums[mid])
	root.Left = sortedArrayToBSTHelper(nums, left, mid-1)
	root.Right = sortedArrayToBSTHelper(nums, mid+1, right)
	return root
}

// Iteratively
func SortedArrayToBSTII(nums []int) *TreeNode {
	if len(nums) == 0 {
		return nil
	}
	n := len(nums)
	root := newTreeNode(0)
	nodeQueue := make([]*TreeNode, 0, n)
	leftQueue := make([]int, 0, n)
	rightQueue := make([]int, 0, n)
	nodeQueue = append(nodeQueue, root)
	leftQueue = append(leftQueue, 0)
	rightQueue = append(rightQueue, n-1)

	for len(nodeQueue) > 0 {
		curNode := nodeQueue[0]
		nodeQueue = nodeQueue[1:]
		left, right := leftQueue[0], rightQueue[0]
		leftQueue, rightQueue = leftQueue[1:], rightQueue[1:]
		mid := left + (right-left)>>1
		curNode.Val = nums[mid]
		if left <= mid-1 {
			curNode.Left = newTreeNode(0)
			nodeQueue = append(nodeQueue, curNode.Left)
			leftQueue = append(leftQueue, left)
			rightQueue = append(rightQueue, mid-1)
		}

		if right >= mid+1 {
			curNode.Right = newTreeNode(0)
			nodeQueue = append(nodeQueue, curNode.Right)
			leftQueue = append(leftQueue, mid+1)
			rightQueue = append(rightQueue, right)
		}

	}
	return root
}
