package DFS

import "strings"

func RestoreIPAddress(s string) []string {
	res := []string{}
	ip := []string{}
	dfsRestoreIPAddress(s, ip, &res, 0)
	return res
}

func dfsRestoreIPAddress(s string, ip []string, res *[]string, start int) {
	if len(ip) == 4 && start == len(s) {
		tmp := make([]string, len(ip))
		copy(tmp, ip)
		*res = append(*res, strings.Join(ip, "."))
		return
	}

	if len(s)-start > (4-len(ip))*3 {
		return
	}

	if len(s)-start < 4-len(ip) {
		return
	}

	num := 0
	for i := start; i < start+3 && i < len(s); i++ {
		num = num*10 + int(s[i]-'0')
		if num < 0 || num > 255 {
			continue
		}
		ip = append(ip, s[start:i+1])
		dfsRestoreIPAddress(s, ip, res, i+1)
		ip = ip[:len(ip)-1]
		if num == 0 {
			break
		}
	}
}
