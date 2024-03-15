package Dynamic

// m*n 的方格，每次只能向右或向下走一格，从左上角走到右下角的总走法数

func UniquePath(m, n int) int {
	dp := make([]int,n)
	for i := range dp {
		dp[i] = 1
	}
	for i := 1; i < m; i++ {
		for j := 1; j < n; j++ {
			dp[j] = dp[j]+dp[j-1]
		}
	}
	return dp[n-1]
}

// C(n,k) = (n*(n-1)*....*(n-k+1))/k!
func UniquePathII(m, n int) int {
	N := m+n-2
	k := m-1
	res := 1

	//N=3, k=2  2*3/2
	for i := 1; i <= k; i++ {
		res = res*(N-k+i)/i
	}
	return res
}
