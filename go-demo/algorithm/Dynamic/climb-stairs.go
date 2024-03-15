package Dynamic

func ClimbStairs(n int) int {
	if n < 2 {
		return n
	}
	//f(n) = f(n-1)+f(n-2)
	f0, f1 := 1, 1
	for n >= 2 {
		f0, f1 = f1, f0+f1
		n--
	}
	return f1

}
