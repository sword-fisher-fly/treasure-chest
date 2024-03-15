package Tree

//https://leetcode.wang/leetCode-95-Unique-Binary-Search-TreesII.html
// Generate unique BST
func GenerateBinarySearchTree(n int) []*TreeNode {
	ans := []*TreeNode{}
	if n == 0 {
		return ans
	}

	return generateBSTHelper(1, n)
}

func generateBSTHelper(start, end int) []*TreeNode {
	ans := []*TreeNode{}
	if start > end {
		ans = append(ans, nil)
		return ans
	}

	if start == end {
		node := newTreeNode(start)
		ans = append(ans, node)
		return ans
	}

	for i := start; i <= end; i++ {
		leftTrees := generateBSTHelper(start, i-1)
		rightTrees := generateBSTHelper(i+1, end)

		for _, leftTree := range leftTrees {
			for _, rightTree := range rightTrees {
				root := newTreeNode(i)
				root.Left = leftTree
				root.Right = rightTree
				ans = append(ans, root)
			}
		}
	}
	return ans
}

func NumOfUniqueBST(n int) int {
	if n == 0 || n == 1 {
		return 1
	}
	var ans int

	for i := 1; i <=n; i++ {
		leftNum := NumOfUniqueBST(i-1)
		rightNum := NumOfUniqueBST(n-i)
		ans += leftNum*rightNum
	}
	return ans
}
