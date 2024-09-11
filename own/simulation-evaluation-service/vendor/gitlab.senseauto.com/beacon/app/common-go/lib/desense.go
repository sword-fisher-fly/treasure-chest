package lib

import "strings"

func DesenseStrPtr(s *string, f func(string) string) *string {
	if s == nil {
		return nil
	}

	v := f(*s)

	return &v
}

func DesenseRealname(s string) string {
	runes := []rune(s)
	if len(runes) <= 1 {
		return s
	}

	return string(runes[0]) + strings.Repeat("*", len(runes)-1)
}

func DesenseMobile(s string) string {
	if s == "" {
		return ""
	}

	rs := []rune(s)
	total, left, right := calcDesensParam(len(rs), 14, 6, 4)

	return string(rs[:left]) + strings.Repeat("*", total-left-right) + string(rs[total-right:])
}

func DesenseCredential(s string) string {
	return strings.Repeat("*", len(s))
}

func DesenseEmail(s string) string {
	idx := strings.LastIndex(s, "@")
	if idx == -1 {
		return strings.Repeat("*", len(s))
	}

	return strings.Repeat("*", idx) + s[idx:]
}

func calcDesensParam(total int, expectTotal int, expectLeft, expectRight int) (int, int, int) {
	left := expectLeft
	right := expectRight
	isExpect := total == expectTotal

	if !isExpect {
		hide := total / 2
		left = (total - hide) / 2
		right = total - hide - left
	}

	return total, left, right
}
