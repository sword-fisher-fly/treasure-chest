package lib

import "strings"

// NewPath 以step开头，step结尾,相邻元素间隔一个step
func NewPath(step string, params ...string) string {
	var sb strings.Builder

	pre := step
	sb.WriteString(pre)

	for _, cur := range params {
		if !strings.HasSuffix(pre, step) {
			sb.WriteString(step)
		}

		sb.WriteString(strings.TrimPrefix(cur, step))
		pre = cur
	}

	if !strings.HasSuffix(pre, step) {
		sb.WriteString(step)
	}

	return sb.String()
}
