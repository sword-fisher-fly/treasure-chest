package Math

import "math"

func IsPalindrome(x int32) bool {
	if x < 0 {
		return false
	}

	if x == reverse(x) {
		return true
	}
	return false
}

func reverse(x int32) int32 {
	var rev int32
	for x != 0 {
		pop := x % 10
		x /= 10
		if x > math.MaxInt32/10 {
			return 0
		}
		if x < math.MinInt32/10 {
			return 0
		}
		rev = rev*10 + pop
	}
	return rev
}

func IsPalindromeII(x int32) bool {
	if x < 0 {
		return false
	}

	digit := int(math.Log10(float64(x)))+1
	//右半部
	var revert int32
	for i := 0; i < digit/2; i++ {
		pop := x%10
		revert = revert*10+pop
		x /=10
	}
	if digit & 1 == 1 && x/10==revert {
		return true
	}

	if digit & 1 == 0 && x==revert {
		return true
	}
	return false
}
