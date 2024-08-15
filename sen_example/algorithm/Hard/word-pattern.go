package Hard

// Given an input string s and pattern p, implement regular expression matching with
// support for '.' and '*'.
// 1) '.' matches any single character.
// 2) '*' matches zero or more of the preceding element.

// The matching should cover the entire input string(not partial).

// s could be empty and contains only lowercase letters a-z.
// p could be empty and contains only lowercase letters a-z, and characters like '.' or '*'.

// Example:
// Input: s => "aa"  p => "a*" Output: true
// Input: s => "ab"  p => ".*" Output: true
// Input: s => "aab" p => "c*a*b" Output: true
// Input: s => "mississippi" p => "mis*is*p*" Output: false

func IsMatchByrecursive(s, p string) bool {
	if len(p) == 0 {
		return len(s) == 0
	}

	var firstMatch bool
	if len(s) > 0 && (p[0] == s[0] || p[0] == '.') {
		firstMatch = true
	} 
	if len(p) > 1 && p[1] == '*' {
		return IsMatchByrecursive(s, p[2:]) || (firstMatch && IsMatchByrecursive(s[1:], p))
	}
	return firstMatch && IsMatchByrecursive(s[1:], p[1:])
}

// dp[i][j]表示 s[i:] 和 p[j:] 是否匹配
func IsMatchByDynamic(s, p string) bool {
	dp := make([][]bool, len(s)+1)
	for i := range dp {
		dp[i] = make([]bool, len(p)+1)
	}
	dp[len(s)][len(p)] = true

	for i := len(s); i >= 0; i-- {
		for j := len(p); j >= 0; j-- {
			if i == len(s) && j == len(p) {
				continue
			}
			var firstMatch bool 
			if i < len(s) && j < len(p) && (p[j] == s[i] || p[j] == '.') {
				firstMatch = true
			}
			// i := len(s), s is empty, s[i:] p[j:], s[i+1:] p[j:]
			// 1) s[i:]   p[j+2:] p[j+1] == '*'
			// 2) s[i+1:] p[j:]
			if j + 1 < len(p) && p[j+1] == '*' {
				if dp[i][j+2] || (firstMatch && dp[i+1][j]) {
					dp[i][j] = true
				}
			} else {
				// if firstMatch is true, it means i < len(s) && j < len(p)
				// s[i+1:] p[j+1:]
				if firstMatch && dp[i+1][j+1] {
					dp[i][j] = true
				}
			}
		}
	}
	return dp[0][0]
}

// dp[i][j] 表示 s[:i] 和 p[:j] 是否匹配

func IsMatchByDynamicII(s, p string) bool {
	dp := make([][]bool, len(s)+1)
	for i := range dp {
		dp[i] = make([]bool, len(p)+1)
	}
	// s[:0] empty string p[:j]
	dp[0][0] = true
	for j := 1; j <= len(p); j++ {
		if p[j] == '*' && dp[0][j-1] {
			dp[0][j] = true
		}
	}

	for i := 0; i <= len(s); i++ {
		for j := 0; j <= len(p); j++ {

		}
	}
	return dp[len(s)][len(p)]
}
