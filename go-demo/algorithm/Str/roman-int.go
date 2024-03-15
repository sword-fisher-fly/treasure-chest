package Str

func RomanToInt(s string) int {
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
		if i+1 < n && m[s[i]] < m[s[i+1]] {
			ans += m[s[i+1]] - m[s[i]]
			i++
		} else {
			ans += m[s[i]]
		}
	}
	return ans
}

func RomanToIntII(s string) int {
	if len(s) == 0 {
		return 0
	}
	preNum := getValue(s[0])
	var ans int
	n := len(s)
	for i := 1; i < n; i++ {
		num := getValue(s[i])
		if preNum < num {
			ans -= preNum
		} else {
			ans += preNum
		}
		preNum = num
	}
	ans += preNum
	return ans
}

func getValue(v byte) (ret int) {
	switch v {
	case 'I':
		ret = 1
	case 'V':
		ret = 5
	case 'X':
		ret = 10
	case 'L':
		ret = 50
	case 'C':
		ret = 100
	case 'D':
		ret = 500
	case 'M':
		ret = 1000
	}
	return
}

func RomanToIntIII(s string) int {
	var ans int
	m := func(c byte) int {
		var ret int
		switch c {
		case 'I':
			ret = 1
		case 'V':
			ret = 5
		case 'X':
			ret = 10
		case 'L':
			ret = 50
		case 'C':
			ret = 100
		case 'D':
			ret = 500
		case 'M':
			ret = 1000
		}
		return ret
	}
	for i := 0; i < len(s); i++ {
		if i > 0 && m(s[i]) > m(s[i-1]) {
			ans += m(s[i]) - 2*m(s[i-1])
		} else {
			ans += m(s[i])
		}
	}
	return ans
}
