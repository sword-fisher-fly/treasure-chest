package Array

func MaxProfit(prices []int) int {
	if len(prices) == 0 {
		return 0
	}
	var ans int
	minPrice := prices[0]
	for i := 1; i < len(prices); i++ {
		minPrice = min(minPrice, prices[i])
		ans = max(ans, prices[i]-minPrice)
	}

	return ans
}
