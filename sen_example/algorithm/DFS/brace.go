package DFS

//https://leetcode-cn.com/problems/generate-parentheses/solution/hui-su-suan-fa-by-liweiwei1419/
func GenerateParenthesis(n int) []string {
	res := []string{}
	if n == 0 {
		return res
	}
	dfs("", n, n, &res)
	return res
}

func dfs(cur string, left, right int, res *[]string) {

	if left == 0 && right == 0 {
		*res = append(*res, cur)
		return
	}

	if left > right {
		return
	}

	if left > 0 {
		dfs(cur+"(", left-1, right, res)
	}

	if right > 0 {
		dfs(cur+")", left, right-1, res)
	}
}

func GenerateParenthesisII(n int) []string {
	res := []string{}
	dfsII("", 0, 0, n, &res)
	return res
}

func dfsII(cur string, left, right int, n int, res *[]string) {
	if left == n && right == n {
		*res = append(*res, cur)
		return
	}
	if left < right {
		return
	}
	if left < n {
		dfsII(cur+"(", left+1, right, n, res)
	}
	if right < n {
		dfsII(cur+")", left, right+1, n, res)
	}
}

func GenerateParenthesisIII(n int) []string {
	if n == 0 {
		return []string{""}
	}
	if n == 1 {
		return []string{"()"}
	}

	res := []string{}
	for i := 0; i < n; i++ {
		for _, inner := range GenerateParenthesisIII(i) {
			for _, outer := range GenerateParenthesisIII(n - 1 - i) {
				res = append(res, "("+inner+")"+outer)
			}
		}
	}

	return res
}
