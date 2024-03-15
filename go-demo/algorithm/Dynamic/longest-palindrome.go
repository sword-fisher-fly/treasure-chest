package Dynamic

func LongestPalindrome(str string) string {
	dp := make([][]bool, len(str))
	for i := range dp {
		dp[i] = make([]bool, len(str))
	}

	//从下到上
	n := len(str)
	var res string
	for i := n - 1; i >= 0; i-- {
		for j := i; j < n; j++ {
			dp[i][j] = str[i] == str[j] && (j-i < 2 || dp[i+1][j-1])
			//fmt.Printf("dp[%d][%d]=%t\n", i, j, dp[i][j])
			if dp[i][j] && j-i+1 > len(res) {
				res = str[i : j+1]
			}
		}
	}
	return res
}

func LongestPalindromeII(str string) string {
	n := len(str)
	var start, end int
	for i := 0; i <= n/2; i++ {
		len1 := expandAroundCenter(str, i, i)
		len2 := expandAroundCenter(str, i, i+1)
		len := max(len1, len2)
		if len > end-start {
			start = i - (len-1)/2
			end = i + len/2 + 1
		}
	}
	return str[start:end]
}

// abcdcb  d:3 left=0 right=6 len=3 start=3-2=1 end=3+2=5
func expandAroundCenter(str string, left, right int) int {
	for left >= 0 && right < len(str) && str[left] == str[right] {
		left--
		right++
	}
	return right - left - 1
}
