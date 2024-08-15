package Classic

// Given a non-empty binary tree, find the maximum path sum.
// For this problem, a path is defined as any sequence of nodes from some
// starting node to any node in the tree along the parent-child connections.
// The path must contain at least one node and does not need to go through the root.

func MaxPathSum(root *TreeNode) int {
	var maxPath int
	maxPathSumHelper(root, &maxPath)
	return maxPath
}

func maxPathSumHelper(root *TreeNode, maxPath *int) int {
	if root == nil {
		return 0
	}

	left := maxPathSumHelper(root.Left, maxPath)
	right := maxPathSumHelper(root.Right, maxPath)
	sum := root.Val
	if left > 0 {
		sum += left
	}
	if right > 0 {
		sum += right
	}
	*maxPath = max(*maxPath,sum)
	return root.Val + max(max(left, right),0)
}

/*
   (1) has path sum return true or not
   (2) exist path sum return all paths
   Given a binary tree and a sum, find all root-to-leaf paths where each path's sum equals the 
given sum.
   A left is node with no children.
*/

func HasPathSum(root *TreeNode, sum int) bool {
	if root == nil {
		return false
	}
	return hasPathSumHelper(root, sum)
}

func hasPathSumHelper(root *TreeNode, sum int) bool {
	if root.Left == nil && root.Right == nil {
		return sum == root.Val
	}
	return hasPathSumHelper(root.Left, sum-root.Val) || hasPathSumHelper(root.Right, sum-root.Val)
}

func HasPathSumII(root *TreeNode, sum int) bool {
	if root == nil {
		return false
	}
	if root.Left == nil && root.Right == nil && root.Val == sum {
		return true
	}
	return HasPathSumII(root.Left, sum - root.Val) || HasPathSumII(root.Right, sum - root.Val)
}

func HasPathSumIII(root *TreeNode, sum int) bool {
	if root == nil {
		return false
	}
	return hasPathSumIIIHelper(root, sum)
}

func hasPathSumIIIHelper(root *TreeNode, count int) bool {
	if root.Left == nil && root.Right == nil && count == 0 {
		return true
	}
	if root.Left == nil && root.Right == nil {
		return false
	}

	if root.Left != nil {
		count -= root.Left.Val
		if hasPathSumIIIHelper(root.Left, count) {
			return true
		}
		count += root.Left.Val
	}
	if root.Right != nil {
		count -= root.Right.Val
		if hasPathSumIIIHelper(root.Right, count) {
			return true
		}
		count += root.Right.Val
	}
	return false
} 

func HasPathSumIV(root *TreeNode,  sum int) bool {
	if root == nil {
		return false
	}
	type NodeSum struct {
		node *TreeNode
		sum int
	}
	stack := []NodeSum{{root, root.Val}}
	for len(stack) != 0 {
		curNodeSum := stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		if curNodeSum.node.Left == nil && curNodeSum.node.Right == nil && sum == curNodeSum.sum {
			return true
		}

		if curNodeSum.node.Right != nil {
			stack = append(stack, NodeSum{curNodeSum.node.Right, curNodeSum.sum+curNodeSum.node.Right.Val})
		}
		if curNodeSum.node.Left != nil {
			stack = append(stack, NodeSum{curNodeSum.node.Left, curNodeSum.sum + curNodeSum.node.Left.Val})
		}
	}
	return false
}

//https://leetcode.wang/leetcode-113-Path-SumII.html
//https://mp.weixin.qq.com/s?__biz=MzUxNjY5NTYxNA==&mid=2247484854&idx=1&sn=bbe5222821da342cae923b1e36bb160c&scene=21#wechat_redirect

func PathSum(root *TreeNode, sum int) [][]int {
	res := [][]int{}
	path := []int{}

	pathSum(root, sum, path, &res)
	return res
}

func pathSum(root *TreeNode, sum int, path []int, res *[][]int) {
	if root == nil {
		return
	}

	path = append(path, root.Val)
	if root.Left == nil && root.Right == nil {
		if sum == root.Val {
			tmp := make([]int, len(path))
			copy(tmp, path)
			*res = append(*res, tmp)
			return
		}
	}

	// left first, right follow immediately
	pathSum(root.Left, sum-root.Val, path, res)
	pathSum(root.Right, sum-root.Val, path, res)
}

func PathSumII(root *TreeNode, sum int) [][]int {
	var res [][]int
	if root == nil {
		return res
	}

	pathSumIIHelper(root, sum-root.Val, []int{root.Val}, &res)
	return res
}

func pathSumIIHelper(cur *TreeNode, count int, path []int, res *[][]int) {
	if cur.Left == nil && cur.Right == nil && count == 0 {
		tmp := make([]int, len(path))
		copy(tmp, path)
		*res = append(*res, tmp)
		return
	}
	if cur.Left == nil && cur.Right == nil {
		return 
	}

	if cur.Left != nil {
		path = append(path, cur.Left.Val)
		count -= cur.Left.Val
		pathSumIIHelper(cur.Left, count, path, res)
		count += cur.Left.Val
		path = path[:len(path)-1]
	}

	if cur.Right != nil {
		path = append(path, cur.Right.Val)
		count -= cur.Right.Val
		pathSumIIHelper(cur.Right, count, path, res)
		count += cur.Right.Val
		path = path[:len(path)-1]
	}
	//return
}

func PathTraverse(root *TreeNode) []string {
	if root == nil {
		return []string{}
	}
	res := []string{}
	pathTraverseHelper(root, "", &res)
	return res
}

func pathTraverseHelper(root *TreeNode, path string, res *[]string) {
	path += itoa(root.Val)
	if root.Left == nil && root.Right == nil {
		*res = append(*res, path)
		return
	}
	if root.Left != nil {
		pathTraverseHelper(root.Left, path+"->", res)
	}

	if root.Right != nil {
		pathTraverseHelper(root.Right, path+"->", res)
	}
}

/*
	Given a binary tree containing digits from 0-9 only, each root-to-leaf path could represent a number.
An example is the root-to-leaf path 1->2->3 which represents the number 123.
Find the total sum of all root-to-leaf numbers.
Note: a leaf is a node with no children.
*/
func PathSumFromRootToLeaf(root *TreeNode) int {
	if root == nil {
		return 0
	}
	var sum int
	pathSumFromRootToLeaf(root, root.Val,&sum)
	return sum
}

func pathSumFromRootToLeaf(root *TreeNode, curSum int, sum *int) {
	if root.Left == nil && root.Right == nil {
		*sum += curSum
		return
	}
	if root.Left != nil {
		pathSumFromRootToLeaf(root.Left, root.Left.Val+curSum*10, sum)
	}

	if root.Right != nil {
		pathSumFromRootToLeaf(root.Right, root.Right.Val + curSum*10, sum)
	}
}
// 递归函数有返回值
func PathSumFromRootToLeafII(root *TreeNode) int {
	if root == nil {
		return 0
	}

	return pathSumFromRootToLeafII(root, 0)
}

func pathSumFromRootToLeafII(root *TreeNode, curSum int) int {
	curSum = curSum*10+root.Val
	if root.Left == nil && root.Right == nil {
		return curSum
	}
	var res int
	if root.Left != nil {
		res += pathSumFromRootToLeafII(root.Left, curSum)
	}
	if root.Right != nil {
		res += pathSumFromRootToLeafII(root.Right, curSum)
	}

	return res
}
