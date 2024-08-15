package Math

import "math"

func Sqrt(x int) int {
	l, r := 0, x
	var ans int
	for l <= r {
		mid := (l + r) >> 1
		if mid*mid <= x {
			ans = mid
			l = mid + 1
		} else {
			r = mid - 1
		}
	}
	return ans
}

/*

   double C = x, x0 = x;
   while (true) {
       double xi = 0.5 * (x0 + C / x0);
       if (fabs(x0 - xi) < 1e-7) {
           break;
       }
       x0 = xi;
   }
*/
func SqrtII(x int) int {
	if x == 0 {
		return 0
	}
	var C, x0 float64
	C = float64(x)
	x0 = C
	for {
		xi := 0.5 * (x0 + C/x0)
		if math.Abs(x0-xi) < 1e-7 {
			break
		}
		x0 = xi
	}
	return int(x0)
}
