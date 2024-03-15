package Math

import "math"

func Divide(dividend, divisor int32) int32 {
	if dividend == 0 {
		return 0
	}
	if dividend == math.MinInt32 && divisor == -1 {
		return math.MaxInt32
	}

	diffSign := false
	if (dividend < 0) != (divisor < 0) {
		diffSign = true
	}

	var i,j,sum int32
	for {
		var tmp int32
		if diffSign {
			tmp = sum - divisor<<j
		} else {
			tmp = sum + divisor<<j
		}
		if (dividend > 0 && tmp > dividend) || (dividend < 0 && tmp < dividend) {
			if j == 0 {
				break
			}
			j-- //步长减半
			continue
		}
		sum = tmp
		i += 1 << j
		j++ //步长加倍
	}

	if diffSign {
		return -i
	}
	return i
}

func DivideII(dividend, divisor int32) int32 {
	if dividend == 0 {
		return 0
	}
	if dividend == math.MinInt32 && divisor == -1 {
		return math.MaxInt32
	}
	sign := int32(1)
	if (dividend < 0) != (divisor < 0) {
		sign = -1
	}
	if dividend < 0 {
		dividend = -dividend
	}

	if divisor < 0 {
		divisor = -divisor
	}

	res := div(dividend, divisor)
	return sign * res
}

func div(dividend, divisor int32) int32 {
	if dividend < divisor {
		return 0
	}
	tb := divisor
	count := int32(1)
	for tb+tb < dividend {
		count += count
		tb += tb
	}
	return count + div(dividend-tb, divisor)
}

//https://leetcode-cn.com/problems/divide-two-integers/submissions/
func DivideIII(dividend, divisor int32) int32 {
	if dividend == 0 {
		return 0
	}
	if dividend == math.MinInt32 && divisor == -1 {
		return math.MaxInt32
	}
	var sign int32=1
	if (dividend < 0) != (divisor < 0) {
		sign = -1
	}
	if dividend < 0 {
		dividend = -dividend
	}

	if divisor < 0 {
		divisor = -divisor
	}
	bitCount := 0
	// 10/3=3
	// bitcount=2 divisor=12
	for dividend >= divisor {
		bitCount++
		divisor <<= 1
	}
	var res int32
	for bitCount > 0 {
		bitCount--
		divisor >>= 1
		if dividend >= divisor {
			res += 1 << bitCount
			dividend -= divisor
		}
	}
	return int32(sign) * res
}
