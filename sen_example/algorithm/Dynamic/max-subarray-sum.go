package Dynamic

import "math"

func MaxSubArray(nums []int) int {
	if len(nums) == 0 {
		return 0
	}
	dp := make([]int, len(nums)+1)
	dp[0] = nums[0]
	ans := nums[0]
	for i := 1; i < len(nums); i++ {
		dp[i] = max(dp[i-1]+nums[i], nums[i])
		ans = max(ans, dp[i])
	}
	return ans
}

func MaxSubArrayII(nums []int) int {
	if len(nums) == 0 {
		return 0
	}
	dp := nums[0]
	ans := nums[0]
	for i := 1; i < len(nums); i++ {
		dp = max(dp+nums[i], nums[i])
		ans = max(ans, dp)
	}
	return ans
}

func MaxSubArrayIII(nums []int) int {
	ans := math.MinInt32
	n := len(nums)
	sum := make([]int, n+1)
	sum[0] = 0
	curMin := sum[0]
	for i :=1; i <=n; i++ {
		sum[i] = sum[i-1]+nums[i-1]
	}
	for i :=1; i<=n; i++ {
		ans = max(ans, sum[i]-curMin)
		curMin = min(curMin, sum[i])
	}
	return ans
}