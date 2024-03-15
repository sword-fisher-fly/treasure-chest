package Classic

func RestoreIPAddressII(s string) []string {
	if len(s) > 0 && s[0] == '0' {
		return nil
	}
	var res []string
	length := len(s)

	for i := 1; i < 4 && i < length-2; i++ {
		for j := i + 1; j < i+4 && j < length-1; j++ {
			for k := j + 1; k < j+4 && k < length; k++ {
				s1 := s[:i]
				s2 := s[i:j]
				s3 := s[j:k]
				s4 := s[k:]
				if isValid(s1) && isValid(s2) && isValid(s3) && isValid(s4) {
					res = append(res, s1+"."+s2+"."+s3+"."+s4)
				}
			}
		}
	}
	return res
}

func isValid(s string) bool {
	if len(s) == 0 || (s[0] == '0' && len(s) > 1) {
		return false
	}

	return atoi(s) <= 255
}

// Given a string, find the length of the longest substring without repeating characters.
// Input: "abcabcbb"  Output: 3
// Input: "bbbb"      Output: 1
// Input: "pwwkew"    Output: 3

func LengthOfLongestSubstring(s string) int {
	index := [128]int{}
	maxLen := 0
	j := 0
	for i := 0; i < len(s); i++ {
		j = max(index[s[i]], j) //index['w']=2  j不可以是局部变量
		maxLen = max(maxLen, i-j+1)
		index[s[i]] = i + 1 // 必须大于0
	}
	return maxLen
}

func LongestPalindrome(s string) string {
	n := len(s)
	dp := make([][]bool, n)
	for i := range dp {
		dp[i] = make([]bool, n)
	}
	maxLen := 0
	var ans string
	// abbcda
	for len := 1; len <= n; len++ {
		for start := 0; start < n; start++ {
			end := start + len - 1
			if end >= n {
				break
			}

			// if len == 1 || (len == 2 && s[start] == s[end]) || (dp[start+1][end-1] && s[start] == s[end]) {
			// 	dp[start][end] = true
			// }

			if (len < 3 || dp[start+1][end-1]) && s[start] == s[end] {
				dp[start][end] = true
			}
			if dp[start][end] && len > maxLen {
				ans = s[start : end+1]
				maxLen = len
			}
		}
	}
	return ans
}

func LongestPalindromeII(s string) string {
	n := len(s)
	var ans string
	dp := make([][]bool, n)
	for i := range dp {
		dp[i] = make([]bool, n)
	}

	for i := n - 1; i >= 0; i-- {
		for j := i; j < n; j++ {
			dp[i][j] = s[i] == s[j] && (j-i < 2 || dp[i+1][j-1])
			if dp[i][j] && j-i+1 >= len(ans) {
				ans = s[i : j+1]
			}
		}
	}

	return ans
}

func LongestPalindromeIII(s string) string {
	n := len(s)
	var ans string
	dp := make([]bool, n)

	for i := n - 1; i >= 0; i-- {
		for j := n - 1; j >= i; j-- {
			dp[j] = s[i] == s[j] && (j-i < 3 || dp[j-1])
			if dp[j] && j-i+1 >= len(ans) {
				ans = s[i : j+1]
			}
		}
	}
	return ans
}

func LongestPalindromeIIII(s string) string {
	n := len(s)

	start, end := 0, 1

	for i := 0; i < n; i++ {
		len1 := expandPalindrome(s, i, i)
		len2 := expandPalindrome(s, i, i+1)
		len := max(len1, len2)
		if len > end-start {
			start = i - (len-1)/2 //len=4
			end = i + len/2 + 1
		}
	}
	return s[start:end]
}

func expandPalindrome(s string, left, right int) int {
	for left >= 0 && right < len(s) && s[left] == s[right] {
		left--
		right++
	}
	return right - left - 1
}

// 补充
//https://leetcode.wang/leetCode-5-Longest-Palindromic-Substring.html

// Given a string containing digits from 2-9 inclusive, return all possible letter combinations
// that the number could represent. A mapping of digit to letters(just like on the telephone buttons)
// is given below.Note that 1 does not map to any letters.

// var phoneLetters = [...]string{
// 	"",
// 	"",
// 	"abc",
// 	"def",
// 	"ghi",
// 	"jkl",
// 	"mno",
// 	"pqrs",
// 	"tuv",
// 	"wxyz",
// }

func LetterCombinationsIII(digits string) []string {
	res := []string{}
	for i := 0; i < len(digits); i++ {
		num := atoi(digits[i : i+1])
		res = concatenateTwoStringList(res, seperateStringIntoOneLetterList(letterMap[num]))
	}
	return res
}

func seperateStringIntoOneLetterList(str string) []string {
	res := make([]string, len(str))
	for i := range str {
		res[i] = str[i : i+1]
	}
	return res
}

func concatenateTwoStringList(l1, l2 []string) []string {
	if len(l1) == 0 {
		return l2
	}

	if len(l2) == 0 {
		return l1
	}

	var res []string
	for i := 0; i < len(l1); i++ {
		for j := 0; j < len(l2); j++ {
			res = append(res, l1[i]+l2[j])
		}
	}
	return res
}

func LetterCombinationsIIII(digits string) []string {
	if len(digits) == 0 {
		return []string{}
	}
	var ans []string
	for i := 0; i < len(digits); i++ {
		num := atoi(digits[i : i+1])
		mapLetters := letterMap[num]
		count := len(ans)
		first := count == 0

		for first && count == 0 || count > 0 {
			front := ans[0]
			ans = ans[1:]
			for j := range mapLetters {
				ans = append(ans, front+mapLetters[j:j+1])
			}
			count--
		}
	}
	return ans
}

/*
  I love China.
  I%20love%20China.
*/
func ReplaceSpaceWithEscapeCharacter(s string) string {
	var count int
	for i := range s {
		if s[i] == ' ' {
			count++
		}
	}

	res := make([]byte, len(s)+2*count)

	for i, j := len(s)-1, len(res)-1; i >= 0; i-- {
		if s[i] != ' ' {
			res[j] = s[i]
		} else {
			res[j] = '0'
			res[j-1] = '2'
			res[j-2] = '%'
			j -= 2
		}
		j--
	}
	return string(res)
}
