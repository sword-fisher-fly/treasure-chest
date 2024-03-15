package Classic

import "strconv"

func min(a, b int) int {
	if a < b {
		return a
	}
	return b
}

func max(a, b int) int {
	if a > b {
		return a
	}
	return b
}

func atoi(s string) int {
	i, _ := strconv.Atoi(s)
	return i
}

func itoa(a int) string {
	return strconv.Itoa(a)
}

func combination(N, K int) int {
	res := 1
	for i := 1; i <= K; i++ {
		res *= (N-K+i)/i
	}
	return res
}
