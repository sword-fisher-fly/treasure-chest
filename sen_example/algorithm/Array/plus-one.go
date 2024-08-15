package Array

func PlusOne(digits []int) []int {
	var carry int
	if digits[len(digits)-1] == 9 {
		digits[len(digits)-1] = 0
		carry = 1
	} else {
		digits[len(digits)-1] += 1
		return digits
	}
	for i := len(digits) - 2; i >= 0; i-- {
		if digits[i]+carry == 10 {
			carry = 1
			digits[i] = 0
		} else {
			digits[i] += carry
			carry = 0
			break
		}
	}

	if carry == 1 {
		return append([]int{1}, digits...)
	}
	return digits
}
