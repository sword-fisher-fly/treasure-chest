package Math

func RomonToInt(s string) int {
	m := map[byte]int{
		'I': 1,
		'V': 5,
		'X': 10,
		'L': 50,
		'C': 100,
		'D': 500,
		'M': 1000,
	}
	var ans int
	n := len(s)
	for i := 0; i < n; i++ {
		v := m[s[i]]
		if i < n-1 && v < m[s[i+1]] {
			ans -= v
			ans += m[s[i+1]]
			i++
		} else {
			ans +=v
		}
	}
	return ans
}