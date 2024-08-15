package Math

import "math"

//  翻转一个整数，如果越界，则返回0
// 1) 1234 -> 4321
// 2) -1256 -> -6521
// 3)
func ReverseNumber(x int32) int32 {
	const INT_MIN = -1 << 31
	const INT_MAX = 1<<31 - 1
	sign := x < 0
	if sign {
		x = -x
	}
	var res int32
	for x > 0 {
		res = res*10 + x%10
		x /= 10
		if !sign && (res > INT_MAX/10 && x > 0 || res == INT_MAX/10 && x > INT_MAX%10) {
			return 0
		}
		if sign && (res > -INT_MIN/10 && x > 0 || res == -INT_MIN/10 && x > -INT_MIN%10) {
			return 0
		}
	}
	if sign {
		return -res
	}
	return res
}

func ReverseNumberII(x int32) int32 {
	var res int32
	for x != 0 {
		res = res * 10 + x %10
		x /=10
		if res > math.MaxInt32/10 && x !=0 || res == math.MaxInt32/10 && x > math.MaxInt32%10 {
			return 0
		}
		if res < math.MinInt32/10 && x !=0 || res == math.MinInt32/10 && x < math.MinInt32%10 {
			return 0
		}
	}
	return res
}

func ReverseNumberIII(x int32) int32 {
	var rev int32
	for x != 0 {
		pop := x%10
		x /= 10
		if rev > math.MaxInt32/10 {
			return 0
		}
		if rev < math.MinInt32/10 {
			return 0
		}
		rev = rev* 10 + pop
	}
	return rev
}
