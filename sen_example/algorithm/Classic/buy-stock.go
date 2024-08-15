package Classic

import "math"

// 1）arr: 数组值表示每天股票价格，不限次数买卖，求获取利润最大
func MaxProfit(arr []int) int {
	if len(arr) < 2 {
		return 0
	}
	var maxProfit int
	for i := 1; i < len(arr); i++ {
		if arr[i-1] < arr[i] {
			maxProfit += arr[i] - arr[i-1]
		}
	}

	return maxProfit
}

// 2) arr: 数组值表示每天股票价格，只限制买卖一次，求获取利润最大

// Two-Pointer: buy表示第几天买入，sell表示第几天卖出
func MaxProfitOnlyOnce(arr []int) int {
	var maxProfit int
	buy, sell := 0,0
	for ; sell < len(arr); sell++ {
		if arr[sell] < arr[buy] {
			buy = sell
		} else {
			maxProfit = max(maxProfit, arr[sell]-arr[buy])
		}
	}
	return maxProfit
}
// 算出每天卖出后与前一天的差值，转化为求最大子数组和
func MaxProfitAtMostTwo(prices []int) int {
	if len(prices) < 2 {
		return 0
	}
	s1 := -prices[0]
	s2,s3,s4 := math.MinInt, math.MinInt, math.MinInt

	// 1,5,2,6
	// 1) s1=-1,s2=4,s3=-1,s4=4
	// 2) s1=-1,s2=4,s3=2,s4=4
	// 3) s1=-1,s2=5,s3=2,s4=8
	for i := 1; i < len(prices); i++ {
		s1 = max(s1, -prices[i])
		s2 = max(s2, s1+prices[i])
		s3 = max(s3, s2-prices[i])
		s4 = max(s4, s3+prices[i])
	}
	return max(s4,0)
}
