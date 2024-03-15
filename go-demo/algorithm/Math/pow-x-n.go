package Math

func pow(x float64, n int) float64 {
	if n < 0 {
		return 1/pow(x, -n)
	}
	if n == 0 {
		return 1
	}
	if n == 1 {
		return x
	}
	if n&1 == 1 {
		return x * pow(x, n-1)
	}
	return pow(x, n/2) * pow(x, n/2)
}