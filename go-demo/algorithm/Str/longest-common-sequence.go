package Str

func LongestCommonSequence(s1, s2 string, len1, len2 int) int {
	if len1 == 0 || len2 == 0 {
		return 0
	}
	if s1[len1-1] == s2[len2-1] {
		return 1 + LongestCommonSequence(s1, s2, len1-1, len2-1)
	}
	return max(LongestCommonSequence(s1, s2, len1-1, len2), LongestCommonSequence(s1, s2, len1, len2-1))
}

func max(a, b int) int {
	if a > b {
		return a
	}
	return b
}
