package Str

/*
   Input: "23"
   Output: {"ad","ae","af","bd","be","bf","cd","ce","cf"}
*/
var (
	keyboard = []string{" ", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"}
)

func LetterCombination(digits string) []string {
	if len(digits) == 0 {
		return nil
	}
	var res []string
	dfs(digits, 0, "", &res)
	return res
}

func dfs(digits string, cur int, path string, res *[]string) {
	if cur == len(digits) {
		*res = append(*res, path)
		return
	}
	for i := range keyboard[digits[cur]-'0'] {
		dfs(digits, cur+1, path+keyboard[digits[cur]-'0'][i:i+1], res)

	}
}

func LetterCombinationII(digits string) []string {
	if len(digits) == 0 {
		return nil
	}
	var res []string
	for i := range digits {
		if len(res) == 0 {
			for k := range keyboard[digits[i]-'0'] {
				res = append(res, keyboard[digits[i]-'0'][k:k+1])
			}
		} else {
			preLen := len(res)
			for j := 0; j < preLen; j++ {
				for k := range keyboard[digits[i]-'0'] {
					res = append(res, res[j]+keyboard[digits[i]-'0'][k:k+1])
				}
			}
			res = res[preLen:]
		}
	}
	return res
}
