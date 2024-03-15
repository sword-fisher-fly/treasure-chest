package Classic

import (
	"math"
	"strconv"
	"strings"
)

type TreeNode struct {
	Left, Right *TreeNode
	Val int
}

func newTreeNode(val int) *TreeNode {
	return &TreeNode{nil,nil, val}
}

func Serialize(root *TreeNode) string {
	if root == nil {
		return ""
	}

	stack := make([]*TreeNode, 0)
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

//
func Deserialize(data string) *TreeNode {
	if len(data) == 0 {
		return nil
	}
	preStr := strings.Split(data, ",")
	bfsOrder := make([]int, len(preStr))
	for i := range preStr {
		if strings.TrimSpace(preStr[i]) == "null" {
			bfsOrder[i] = math.MinInt32
		} else {
			bfsOrder[i], _ = strconv.Atoi(strings.TrimSpace(preStr[i]))
		}
	}
	queue := make([]*TreeNode, 0)
	root := newTreeNode(bfsOrder[0])
	cur := 1
	queue = append(queue, root)
	for len(queue) != 0 {
		if cur == len(bfsOrder) {
			break
		}
		curNode := queue[0]
		queue = queue[1:]

		if bfsOrder[cur] == math.MinInt32 && (cur+1 < len(bfsOrder) && bfsOrder[cur+1] == math.MinInt32) {
			cur = cur + 2
			queue = append(queue, curNode)
			continue
		}
		if bfsOrder[cur] != math.MinInt32 {
			curNode.Left = newTreeNode(bfsOrder[cur])
			queue = append(queue, curNode.Left)
		}
		cur++
		if cur == len(bfsOrder) {
			break
		}
		if bfsOrder[cur] != math.MinInt32 {
			curNode.Right = newTreeNode(bfsOrder[cur])
			queue = append(queue, curNode.Right)
		}
		cur++
	}
	return root
}

// root->left->right
func PreOrderTraverse(root *TreeNode) []int {
	if root == nil {
		return []int{}
	}

	var res []int
	stack := []*TreeNode{root}

	for len(stack) > 0 {
		curNode := stack[len(stack)-1]
		stack = stack[:len(stack)-1]

		res = append(res, curNode.Val)

		if curNode.Right != nil {
			stack = append(stack, curNode.Right)
		} 
		if curNode.Left != nil {
			stack = append(stack, curNode.Left)
		}
	}
	return res
}

// left->root->right
func InOrderTraverseTree(root *TreeNode) []int {
	if root == nil {
		return []int{}
	}
	stack := []*TreeNode{}
	var res []int
	/*
		 1
	    / \
		2 3	
	*/
	for root != nil || len(stack) > 0 {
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

func PostOrderTraverse(root *TreeNode) []int {
	if root == nil {
		return []int{}
	}
	var res []int
	stack := []*TreeNode{root}
	for len(stack) > 0 {
		curNode := stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		res = append(res, curNode.Val)
		if curNode.Left != nil {
			stack = append(stack, curNode.Left)
		} 
		if curNode.Right != nil {
			stack = append(stack, curNode.Right)
		}
	}
	
	for i, j := 0, len(res)-1; i<j; {
		res[i], res[j] = res[j], res[i]
		i++
		j--
	}
	return res
}

// union tree traversing code format

func PreOrderTreeTraverseUnifiedCodeFormat(root *TreeNode) []int {
	res := []int{}
	stack := []*TreeNode{}
	if root != nil {
		stack = append(stack, root)
	}
	
	for len(stack) > 0 {
		curNode := stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		if curNode != nil {
			if curNode.Right != nil {
				stack = append(stack, curNode.Right)
			}
			if curNode.Left != nil {
				stack = append(stack, curNode.Left)
			}
			stack = append(stack, curNode, nil)
		} else {
			curNode := stack[len(stack)-1]
			stack = stack[:len(stack)-1]
			res = append(res, curNode.Val)
		}
	}
	return res
}

func InOrderTreeTraverseUnifiedCodeFormat(root *TreeNode) []int {
	res := []int{}
	stack := []*TreeNode{}
	if root != nil {
		stack = append(stack, root)
	}
	
	for len(stack) > 0 {
		curNode := stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		if curNode != nil {
			if curNode.Right != nil {
				stack = append(stack, curNode.Right)
			}
			stack = append(stack, curNode, nil)
			if curNode.Left != nil {
				stack = append(stack, curNode.Left)
			}
		
		} else {
			curNode := stack[len(stack)-1]
			stack = stack[:len(stack)-1]
			res = append(res, curNode.Val)
		}
	}
	return res
}

func PostOrderTreeTraverseUnifiedCodeFormat(root *TreeNode) []int {
	res := []int{}
	stack := []*TreeNode{}
	if root != nil {
		stack = append(stack, root)
	}
	
	for len(stack) > 0 {
		curNode := stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		if curNode != nil {
			stack = append(stack, curNode, nil)
			if curNode.Right != nil {
				stack = append(stack, curNode.Right)
			}
			if curNode.Left != nil {
				stack = append(stack, curNode.Left)
			}
		
		} else {
			curNode := stack[len(stack)-1]
			stack = stack[:len(stack)-1]
			res = append(res, curNode.Val)
		}
	}
	return res
}

func LevelTraverseBFS(root *TreeNode) [][]int {
	if root == nil {
		return [][]int{}
	}
	queue := []*TreeNode{root}
	var res [][]int
	for len(queue) > 0 {
		curLen := len(queue)
		curLevel := []int{}
		for i := 0; i < curLen; i++ {
			// node := queue[0]
			// queue = queue[1:]
			node := queue[i]
			if node.Left != nil {
				queue = append(queue, node.Left)
			}
			if node.Right != nil {
				queue = append(queue, node.Right)
			}
			curLevel = append(curLevel, node.Val)
		}
		queue = queue[curLen:]
		res = append(res, curLevel)
	}
	return res
}

func LevelTraverseDFS(root *TreeNode) [][]int {
	return levelTraverseDFS(root, 0, [][]int{})
	
}

func levelTraverseDFS(root *TreeNode, level int, res [][]int) [][]int {
	if root == nil {
		return res
	}
	if len(res) == level {
		res = append(res, []int{root.Val})
	} else {
		res[level] = append(res[level], root.Val)
	}
	res = levelTraverseDFS(root.Left, level+1, res)
	res = levelTraverseDFS(root.Right, level+1, res)
	return res
}

func IsSymmetricTree(root *TreeNode) bool {
	if root == nil {
		return true
	}
	return isSymmetricTree(root.Left, root.Right)
}

func isSymmetricTree(left *TreeNode, right *TreeNode) bool {
	if left == nil && right != nil || left !=nil && right == nil {
		return false
	}

	if left == nil && right == nil {
		return true
	}

	if left.Val != right.Val {
		return false
	}

	return isSymmetricTree(left.Left, right.Right) && isSymmetricTree(left.Right, right.Left)
}

func RevertTree(root *TreeNode) *TreeNode {
	if root == nil {
		return nil
	}
	swapTreeNode(&root.Left, &root.Right)
	RevertTree(root.Left)
	RevertTree(root.Right)
	return root
}

func swapTreeNode(left, right **TreeNode) {
	if left != nil && right != nil {
		*left, *right = *right, *left
	}
}

func RevertTreePreOrder(root *TreeNode) *TreeNode {
	if root == nil {
		return root
	}
	stack := []*TreeNode{root}

	for len(stack) > 0 {
		curNode := stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		swapTreeNode(&curNode.Left, &curNode.Right)
		if curNode.Right != nil {
			stack = append(stack, curNode.Right)
		}
		if curNode.Left != nil {
			stack = append(stack, curNode.Left)
		}
	}
	return root
}

func RevertTreePreOrderII(root *TreeNode) *TreeNode {
	stack := []*TreeNode{}
	if root != nil {
		stack = append(stack, root)
	}

	for len(stack) > 0 {
		curNode := stack[len(stack)-1]
		if curNode != nil {
			stack = stack[:len(stack)-1]
			if curNode.Right != nil {
				stack = append(stack, curNode.Right)
			}
			if curNode.Left != nil {
				stack = append(stack, curNode.Left)
			}
		} else {
			curNode = stack[len(stack)-2]
			stack = stack[:len(stack)-2]
			swapTreeNode(&curNode.Left, &curNode.Right)
		}
	}
	return root
}

func RevertTreeBFS(root *TreeNode) *TreeNode {
	queue := []*TreeNode{}
	if root != nil {
		queue = append(queue, root)
	}

	for len(queue) != 0 {
		size := len(queue)
		for i := 0; i < size; i++ {
			frontNode := queue[0]
			queue = queue[1:]
		
			swapTreeNode(&frontNode.Left, &frontNode.Right)
			if frontNode.Left != nil {
				queue = append(queue, frontNode.Left)
			}
			if frontNode.Right != nil {
				queue = append(queue, frontNode.Right)
			}
		}
	}
	return root
}

func GetMinDepth(root *TreeNode) int {
	if root == nil {
		return 0
	}
	if root.Left == nil && root.Right != nil {
		return 1+GetMinDepth(root.Right)
	}

	if root.Left != nil && root.Right == nil {
		return 1 + GetMinDepth(root.Left)
	}
	return 1 + min(GetMinDepth(root.Left), GetMinDepth(root.Right))
}

func GetMinDepthII(root *TreeNode) int {
	if root == nil {
		return 0
	}
	var depth int
	queue := []*TreeNode{root}
	for len(queue) > 0 {
		size := len(queue)
		depth++
		var flag bool
		for i := 0; i < size; i++ {
			curNode := queue[0]
			queue = queue[1:]
			if curNode.Left != nil {
				queue = append(queue, curNode.Left)
			}
			if curNode.Right != nil {
				queue = append(queue, curNode.Right)
			}
			if curNode.Left == nil && curNode.Right == nil {
				flag = true
				break
			}
		}
		if flag {
			break
		}
	}
	return depth
}

func GetMaxDepth(root *TreeNode) int {
	if root == nil {
		return 0
	}
	return 1+max(GetMaxDepth(root.Left), GetMaxDepth(root.Right))
}

func GetMaxDepthII(root *TreeNode) int {
	if root == nil {
		return 0
	}
	queue := []*TreeNode{root}
	var depth int
	for len(queue) > 0 {
		size := len(queue)
		depth++

		for i := 0; i < size; i++ {
			curNode := queue[0]
			queue = queue[1:]
			if curNode.Left != nil {
				queue = append(queue, curNode.Left)
			}
			if curNode.Right != nil {
				queue = append(queue, curNode.Right)
			}
		}
	}
	return depth
}

func SumOfLeftLeaves(root *TreeNode) int {
	if root == nil {
		return 0
	}
	leftSum := SumOfLeftLeaves(root.Left)
	rightSum := SumOfLeftLeaves(root.Right)
	midVal := 0
	if root.Left != nil && root.Left.Left == nil && root.Left.Right == nil {
		midVal = root.Left.Val
	}
	return midVal + leftSum + rightSum
}

func SumOfLeftLeavesII(root *TreeNode) int {
	if root == nil {
		return 0
	}
	stack := []*TreeNode{root}
	var res int
	for len(stack) > 0 {
		curNode := stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		if curNode.Left != nil && curNode.Left.Left == nil && curNode.Left.Right == nil {
			res += curNode.Left.Val
		}
		// if curNode.Right != nil {
		// 	stack = append(stack, curNode.Right)
		// }
		if curNode.Left != nil {
			stack = append(stack, curNode.Left)
		}
		if curNode.Right != nil {
			stack = append(stack, curNode.Right)
		}
	}
	return res
}

func SumOfLeftLeavesIII(root *TreeNode) int {
	return sumOfLeftLeavesHelper(root, false)
}

func sumOfLeftLeavesHelper(node *TreeNode, isLeftNode bool) int {
	if node == nil {
		return 0
	}
	if isLeftNode && node.Left == nil && node.Right == nil {
		return node.Val
	}
	leftSum := sumOfLeftLeavesHelper(node.Left, true)
	rightSum := sumOfLeftLeavesHelper(node.Right, false)

	return leftSum + rightSum
}

// 根据先序和中序数组构造二叉树
// PreOrder: [3,9,20,15,7]
// InOrder:  [9,3,15,20,7]
// Output: [3,9,20,null,null,15,7]
/*
      3
	 / \
	9  20
	   / \
	  15 7
*/
func BuildTreeFromPreOrderAndInOrder(preOrder, inOrder []int) *TreeNode {
	pos := map[int]int{}
	n := len(preOrder)
	for i := 0; i < n; i++ {
		pos[inOrder[i]] = i
	}
	return dfsBuildTreeFromPreOrderAndInOrder(preOrder, inOrder, 0, n-1, 0, n-1, pos)
}

func dfsBuildTreeFromPreOrderAndInOrder(preOrder, inOrder []int, pl, pr, il, ir int, pos map[int]int) *TreeNode {
	if pl > pr {
		return nil
	}
	k := pos[preOrder[pl]] - il
	root := &TreeNode{Val: preOrder[pl]}
	root.Left = dfsBuildTreeFromPreOrderAndInOrder(preOrder, inOrder, pl+1, pl+k, il, il+k-1, pos)
	root.Right = dfsBuildTreeFromPreOrderAndInOrder(preOrder, inOrder, pl+k+1, pr, il+k+1, ir, pos)
	return root
}

/*
 InOrder:   [9,3,15,20,7]
 PostOrder: [9,15,7,20,3]
 Output: [3,9,20,null,null,15,7]

      3
	 / \
	9  20
	   / \
	  15 7
*/
func BuildTreeFromInOrderAndPostOrder(inOrder, postOrder []int) *TreeNode {
	pos := map[int]int{}
	n := len(postOrder)
	for i := 0; i < n; i++ {
		pos[inOrder[i]] = i
	}
	return dfsBuildTreeFromInOrderAndPostOrder(inOrder, postOrder, 0, n-1, 0, n-1, pos)
}

func dfsBuildTreeFromInOrderAndPostOrder(inOrder, postOrder []int, il, ir, pl, pr int, pos map[int]int) *TreeNode {
	if pl > pr {
		return nil
	}
	//InOrder:   [9,3,15,20,7]
    //PostOrder: [9,15,7,20,3]
	k := pos[postOrder[pr]] - il
	root := &TreeNode{Val: postOrder[pr]}
	root.Left = dfsBuildTreeFromInOrderAndPostOrder(inOrder, postOrder, il, il+k-1, pl, pl+k-1, pos)
	root.Right = dfsBuildTreeFromInOrderAndPostOrder(inOrder, postOrder,il+k+1, ir, pl+k, pr-1, pos)
	return root
}


/* 
给定前序与后序无法唯一确定一个二叉树
preOrder: [1,2,3]
postOrder: [3,2,1]
      1     1
	 /       \
    2        2
   /          \
  3            3

*/

