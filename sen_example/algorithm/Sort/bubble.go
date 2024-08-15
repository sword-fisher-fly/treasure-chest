package Sort

func Bubble(arr []int) []int {
	if len(arr) < 2 {
		return arr
	}
	swapped := false
	length := len(arr)
	for i := 0; i < length; i++ {
		for j := length-1; j > i; j-- {
			if arr[j-1] > arr[j] {
				arr[j-1], arr[j] = arr[j], arr[j-1]
				swapped = true
			}
		}
		if !swapped {
			return arr
		}
	}
	return arr
}
