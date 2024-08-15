package Tree

func Flatten(root *TreeNode) {
	if root == nil {
		return
	}
	Flatten(root.Left)
	Flatten(root.Right)
	if root.Left == nil {
		return
	}
	p := root.Left
	for p.Right != nil {
		p = p.Right
	}
	p.Right = root.Right
	root.Right = root.Left
	root.Left = nil
}

// 方法二： 递归辅助
func FlattenII(root *TreeNode) {
	flattenII(root, nil)
}

func flattenII(root, tail *TreeNode) *TreeNode {
	if root == nil {
		return tail
	}
	root.Right = flattenII(root.Left, flattenII(root.Right, tail))
	root.Left = nil
	return root
}

/*
     1
	/ \
   2  3
   \  \
   4  5
*/

// 1) root->1 p=1 stack [3,2] p(1).Left=nil, p(1).Right=2
// 2)         p=2 stack[3,4]  p(2).Left=nil, p(2).Right=4
// 3)         p=4 stack[3]    p(4).Left=nil  p(4).Right=3
// 4)         p=3 stack[5]    p(3).Left=nil  p(3).Right=5
func FlattenIII(root *TreeNode) {
	if root == nil {
		return
	}
	stack := []*TreeNode{}
	stack = append(stack, root)
	for len(stack) != 0 {
		p := stack[len(stack)-1]
		stack = stack[:len(stack)-1]
		if p.Right != nil {
			stack = append(stack, p.Right)
		}
		if p.Left != nil {
			stack = append(stack, p.Left)
		}
		p.Left = nil
		if len(stack) != 0 {
			p.Right = stack[len(stack)-1]
		}
	}
}
