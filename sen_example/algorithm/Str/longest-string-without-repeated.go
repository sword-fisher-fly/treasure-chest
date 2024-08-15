package Str

import "fmt"

func LengthOfLongestSubString(s string) int {
	if len(s) < 2 {
		return len(s)
	}
	var flag [256]bool
	flag[s[0]] = true
	max := 1
	left, right := 0, 1
	for right < len(s) {
		if !flag[s[right]] {
			flag[s[right]] = true
			right++
		} else {
			flag[s[left]] = false
			left++
		}
		if right-left > max {
			max = right - left
		}
	}
	return max
}

func LengthOfLongestSubStringII(s string) int {
	var last [255]int
	var start int
	for i := range last {
		last[i] = -1
	}
	var ans int
	//"abcaefgab"
	for i := 0; i < len(s); i++ {
		if last[s[i]] >= start {
			if ans < i-start {
				ans = i - start
			}
			start = last[s[i]] + 1

			fmt.Printf("i=%d, last[s[i]]=%d, start=%d, ans=%d\n", i, last[s[i]], start, ans)
		}
		last[s[i]] = i
	}
	if ans < len(s)-start {
		ans = len(s) - start
	}
	return ans
}

func LongestSubString(str string) string {
	if len(str) < 2 {
		return str
	}
	var flag [256]bool
	start, end, max := 0, 1, 1
	flag[str[0]] = true
	left, right := 0, 1
	for right < len(str) {
		if flag[str[right]] {
			flag[str[left]] = false
			left++
		} else {
			flag[str[right]] = true
			right++
		}
		if right-left > max {
			max = right - left
			start, end = left, right
		}
	}
	return str[start:end]
}
