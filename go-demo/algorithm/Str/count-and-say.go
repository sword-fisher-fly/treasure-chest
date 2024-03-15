package Str

import (
	"fmt"
	"strconv"
)

func CountAndSay(n int) string {
	if n == 1 {
		return "1"
	}
	preRes := "1"
	res := ""
	for i := 1; i < n; i++ {
		res = countString(preRes)
		preRes = res
	}
	return res
}

func countString(s string) string {
	if len(s) == 0 {
		return ""
	}
	pre := s[0]
	count := 1
	res := ""
	for i := 1; i < len(s); i++ {
		if pre != s[i] {
			res += fmt.Sprintf("%d%c", count, pre)
			count = 1
			pre = s[i]
		} else {
			count++
		}
	}
	res += fmt.Sprintf("%d%c", count, pre)
	return res
}

func CountAndSayII(n int) string {
	if n < 1 {
		return ""
	}
	res := "1"
	n--
	for n > 0 {
		curRes := ""
		for i := 0; i < len(res); i++ {
			count := 1
			for i+1 < len(res) && res[i] == res[i+1] {
				count++
				i++
			}
			curRes += strconv.Itoa(count) + string(res[i])
		}
		res = curRes
		n--
	}
	return res
}

//recursive https://leetcode-cn.com/problems/count-and-say/solution/di-gui-by-dongiao-9xb4/

func CountAndSayIII(n int) string {
	if n == 1 {
		return "1"
	}

	pre := CountAndSayIII(n - 1)
	ans := ""
	count := 1
	for i := 0; i < len(pre); i++ {
		if i+1 < len(pre) && pre[i] != pre[i+1] {
			ans += string(rune(count+'0')) + string(pre[i])
			count = 1
		} else if i+1 < len(pre){
			count++
		}
	}
	ans += string(rune(count+'0')) + string(pre[len(pre)-1])
	return ans
}
