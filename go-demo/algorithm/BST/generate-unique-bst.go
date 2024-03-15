package BST

func GenerateAllUniqueBST(n int) []*TreeNode {
	if n == 0 {
		return generate(1, 0)
	}
	return generate(1, n)
}

func generate(start, end int) []*TreeNode {
	subTree := make([]*TreeNode, 0)
	if start > end {
		subTree = append(subTree, nil)
		return subTree
	}
	for k := start; k <= end; k++ {
		leftSubs := generate(start, k-1)
		rightSubs := generate(k+1, end)
		for _, i := range leftSubs {
			for _, j := range rightSubs {
				node := newTreeNode(k)
				node.Left = i
				node.Right = j
				subTree = append(subTree, node)
			}
		}
	}
	return subTree
}
