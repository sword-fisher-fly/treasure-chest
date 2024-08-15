package Str

//https://leetcode-cn.com/problems/isomorphic-strings/

func Isomorphic(s, t string) bool {
	if len(s) != len(t) {
		return false
	}

	sMap := make(map[byte]byte, len(s))
	tMap := make(map[byte]byte, len(s))
	for i :=0 ; i <len(s); i++ {
		if _, ok := sMap[s[i]]; !ok {
			sMap[s[i]] = t[i]
		}
		if _, ok := tMap[t[i]]; !ok {
			tMap[t[i]] = s[i]
		}
		if sMap[s[i]] != t[i] || tMap[t[i]] != s[i] {
			return false
		}
	}
	return true
}

func IsomorphicII(s, t string) bool {
	if len(s) != len(t) {
		return false
	}

	var sMap, tMap [255]int
	for i := 0; i <255; i++ {
		sMap[i] = -1
		tMap[i] = -1
	}
	for i :=0 ; i <len(s); i++ {
		if sMap[s[i]] == -1 {
			sMap[s[i]] = int(t[i]) -int(s[i])
		} else {
			if sMap[s[i]]+int(s[i]) != int(t[i]) {
				return false
			}
		}
		if tMap[t[i]] == -1 {
			tMap[t[i]] = int(s[i]) - int(t[i])
		} else {
			if tMap[t[i]] + int(t[i]) != int(s[i]) {
				return false
			}
		}
	}
	return true
}


