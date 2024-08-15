package Tree

import (
	"fmt"
	"math"
	"strconv"
	"strings"
)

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
				stack = append(stack,nil,nil)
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
	fmt.Printf("bfsOrder: %v\n", bfsOrder)
	queue := make([]*TreeNode, 0)
	root := newTreeNode(bfsOrder[0])
	cur := 1
	queue =append(queue, root)
	for len(queue) != 0 {
		if cur == len(bfsOrder) {
			break
		}
		curNode := queue[0]
		queue = queue[1:]

		if bfsOrder[cur] == math.MinInt32 && (cur+1 < len(bfsOrder) && bfsOrder[cur+1] == math.MinInt32) {
			cur = cur + 2
			fmt.Printf("curNode: %d\n", curNode.Val)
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
