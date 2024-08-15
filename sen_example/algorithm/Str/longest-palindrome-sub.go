package Str

// dp[i][j]:
// represent the longest  s[i:j] is a palindrome or not
// if j-i >1 && s[i] == s[j], dp[i][j] = dp[i+1][j-1]
// else if j !=i && s[i] != s[j], dp[i][j] = false
func LongestPalindromeSubString(s string) (int, string) {
	if len(s) < 2 {
		return len(s), s
	}
	n := len(s)
	dp := make([][]bool, n)
	for i := range dp {
		dp[i] = make([]bool, n)
	}
	ans := 1
	start := 0
	for i := 0; i < n; i++ {
		dp[i][i] = true
		for j := 0; j < i; j++ {
			if (i-j < 2 || dp[j+1][i-1]) && s[j] == s[i] {
				dp[j][i] = true
			}
			if dp[j][i] && ans < i-j+1 {
				//fmt.Printf("j:%d,i:%d, ans:%d\n", j, i, ans)
				ans = i - j + 1
				start = j
			}
		}
	}

	return ans, s[start : start+ans]
}
