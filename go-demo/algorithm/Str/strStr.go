package Str

//https://leetcode-cn.com/problems/implement-strstr/solution/shi-xian-strstr-by-leetcode-solution-ds6y/
func StrStr(haystack, needle string) int {
	n, m := len(haystack), len(needle)
	if m == 0 {
		return 0
	}
	pi := make([]int, n)
	j := 0
	for i := 1; i < m; i++ {
		for j > 0 && needle[i] != needle[j] {
			j = pi[j-1]
		}
		if needle[i] == needle[j] {
			j++
		}
		pi[i] = j
	}
	j = 0
	for i := 0; i < n; i++ {
		for j > 0 && haystack[i] != needle[j] {
			j = pi[j-1]
		}
		if haystack[i] == needle[j] {
			j++
		}
		if j == m {
			return i-m+1
		}
	}
	return -1
}

func StrStrII(haystack string, needle string) int {
	if len(needle) == 0 {
		return 0
	}
	if len(needle) > len(haystack) {
		return -1
	}
	for i := 0; i <= len(haystack) - len(needle); i++ {
		count := 0
		for j := 0; j < len(needle); j++ {
			if haystack[i+j] != needle[j] {
				break
			} else {
				count++
			}
		}
		if count == len(needle) {
			return i
		}

	}
	return -1
}