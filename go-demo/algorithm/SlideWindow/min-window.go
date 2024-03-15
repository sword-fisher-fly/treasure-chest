package SlideWindow

import "math"

func MinWindow(s, t string) string {
	tMap := make(map[byte]int, 0)
	for i := range t {
		tMap[t[i]]++
	}
	sMap := make(map[byte]int, 0)
	count := 0
	left, right := 0, 0
	minStart := left
	minWidth := math.MaxInt32
	for right = 0; right < len(s); right++ {
		if tMap[s[right]] > 0 {
			sMap[s[right]]++
			if sMap[s[right]] <= tMap[s[right]] {
				count++
			}
		}
		if count == len(t) {
			for sMap[s[left]] > tMap[s[left]] || tMap[s[left]] == 0 {
				sMap[s[left]]--
				left++
			}
			if minWidth > right-left+1 {
				minWidth = right - left + 1
				minStart = left
			}
		}
	}
	if minWidth == math.MaxInt32 {
		return ""
	}
	return s[minStart : minStart+minWidth]
}

func MinWindowII(s, t string) string {
	ori, cnt := map[byte]int{}, map[byte]int{}
	for i := 0; i < len(t); i++ {
		ori[t[i]]++
	}

	sLen := len(s)
	len := math.MaxInt32
	ansL, ansR := -1, -1

	check := func() bool {
		for k, v := range ori {
			if cnt[k] < v {
				return false
			}
		}
		return true
	}
	for l, r := 0, 0; r < sLen; r++ {
		if ori[s[r]] > 0 {
			cnt[s[r]]++
		}
		for check() && l <= r {
			if r-l+1 < len {
				len = r - l + 1
				ansL, ansR = l, l+len
			}
			if _, ok := ori[s[l]]; ok {
				cnt[s[l]] -= 1
			}
			l++
		}
	}
	if ansL == -1 {
		return ""
	}
	return s[ansL:ansR]
}
