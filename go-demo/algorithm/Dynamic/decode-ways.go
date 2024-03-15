package Dynamic

import "fmt"

// "12322"
// if s[i-1] !=0  f(n) = f(n)+f(n-1)
// if i > 1 && s[i-2] != 0 && 10*s[i-2]+s[i-1] <= 26 f(n) = f(n)+f(n-2)
func DecodeWays(s string) int {
	// f(i) 表示s[0...i-1] 的解码个数
	f := make([]int, len(s)+1)

	f[0] = 1

	for i := 1; i <= len(s); i++ {
		if s[i-1] != '0' {
			f[i] += f[i-1]
		}
		fmt.Printf("f[%d]=%d\n", i, f[i])
		if i > 1 && s[i-2] != '0' && ((s[i-2]-'0')*10+(s[i-1]-'0') <= 26) {
			f[i] += f[i-2]
		}
	}
	return f[len(s)]
}
