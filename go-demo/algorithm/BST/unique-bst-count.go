package BST

// Given n, how many structurally unique BST's that store values 1...n?
// For example, Given n = 3, there are a total of 5 unique BST's.

// f(3) = f(0) * f(2) + f(1) * f(1) + f(2) * f(0)
func NumOfUniqueBST(n int) int {
	if n < 2 {
		return 1
	}
	dp := make([]int, n+1)
	dp[0], dp[1] = 1, 1
	for i := 2; i <= n; i++ {
		for k := 1; k <= i; k++ {
			dp[i] += dp[k-1] * dp[i-k]
		}
	}
	return dp[n]
}
