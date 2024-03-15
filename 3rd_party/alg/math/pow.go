package math

import "fmt"

/*
	double myPow(double x, int n) {
        typedef long long LL;
        bool is_minus = n < 0;
        double res = 1;
        for (LL k = abs(LL(n)); k; k >>= 1) {
            if (k & 1) res *= x;
            x *= x;
        }
        if (is_minus) res = 1 / res;
        return res;
    }
*/

func myPow(x float64, n int32) float64 {
	is_minus := n < 0
	res := 1.0
	if is_minus {
		n = -n
	}
	for k := n; k > 0; k >>= 1 {
		if k&1 == 1 {
			res *= x
		}
		x *= x
		fmt.Printf("k=%d, res=%f, x=%f\n", k, res, x)
	}

	return res
}
