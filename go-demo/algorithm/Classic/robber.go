package Classic

// 一群房屋里面各放置arr[i]数量的黄金， 不能同时偷相邻房屋的黄金，否则会告警
//  聪明的小偷最大能偷取的黄金数量是多少

// 1) 房屋为一排
// dp[i] 表示 偷到第i个房屋，能偷取的最大黄金数量
// dp[i] = max(dp[i-2]+nums[i], dp[i-1])
func RobberHouseInLine(arr []int) int {
	if len(arr) == 0 {
		return 0
	}
	dp := make([]int, len(arr)+1)
	dp[0] = 0
	dp[1] = arr[0]
	for i := 1; i < len(arr); i++ {
		dp[i+1] = max(dp[i-1]+arr[i], dp[i])
	}
	return dp[len(arr)]
}

func RobberHouseInLineCompressSpace(arr []int) int {
	if len(arr) == 0 {
		return 0
	}
	p1, p2 := 0, arr[0]
	var curMax int
	for i := 1; i < len(arr); i++ {
		curMax = max(p1+arr[i], p2)
		p1, p2 =  p2, curMax
	}
	return curMax
}

// 2) 房屋为环形
func RobberHouseInCyclic(arr []int) int {
	if len(arr) == 0 {
		return 0
	}
	if len(arr) == 1 {
		return arr[0]
	}
	return max(RobberHouseInLine(arr[1:]), RobberHouseInLine(arr[:len(arr)-1]))
}

// 3) 房屋为二叉树
func RobberHouseInBinaryTree(root *TreeNode) int {
	if root == nil {
		return 0
	}
	res := robberHouseInBinaryTreeHelper(root)

	return max(res[0], res[1])
}

// 返回值为长度为2的Slice，res[0]: 表示偷root的最大值，res[1]: 表示不偷root的最大值
func robberHouseInBinaryTreeHelper(root *TreeNode) []int {
	if root == nil {
		return []int{0,0}
	}
	left := robberHouseInBinaryTreeHelper(root.Left)
	right := robberHouseInBinaryTreeHelper(root.Right)
	return []int{root.Val+left[1]+right[1], max(left[0], left[1])+max(right[0],right[1])}
}
