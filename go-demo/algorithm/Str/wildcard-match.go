package Str

// ?: matches any single character
// *: matches any sequence of characters(including the empty sequence)
//func IsMatch(s, p string) bool {
//	lenp := len(p)
//	for i := 0; i < lenp; i++ {
//		if p[i] == '*' {
//			for p[i] == '*' {
//				i++
//			}
//			if i == lenp {
//				return true
//			}
//			j := 0
//			for len(s[j:]) > 0 && !IsMatch(s[j:], p[i:]) {
//				j++
//			}
//			s = s[j:]
//			p = p[i:]
//			if len(s) > 0 {
//				return true
//			}
//		} else if i < len(s) && (p[i] == s[i] || p[i] == '?') {
//			continue
//		} else if len(s) == 0 || len(p) == 0 {
//			return true
//		} else {
//			return false
//		}
//	}
//	return false
//}
