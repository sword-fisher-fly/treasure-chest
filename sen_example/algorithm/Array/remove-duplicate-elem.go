package Array

func RemoveDuplicatesFromSortedArray(arr []int) []int {
	if len(arr) == 0 {
		return []int{}
	}
	res := []int{arr[0]}
	for i := 1; i < len(arr); i++ {
		if arr[i] == res[len(res)-1] {
			continue
		}
		res = append(res, arr[i])
	}
	return res
}

func RemoveDuplicatesFromSortedArrayII(arr []int) []int {
	if len(arr) < 2 {
		return arr
	}
	slowIndex, fastIndex := 0, 1
	for fastIndex < len(arr) {
		if arr[slowIndex] == arr[fastIndex] {
			for fastIndex < len(arr) && arr[slowIndex] == arr[fastIndex] {
				fastIndex++
			}
			if fastIndex < len(arr) {
				slowIndex++
				arr[slowIndex] = arr[fastIndex]
			}
			continue
		}
		slowIndex++
		fastIndex++
	}
	return arr[:slowIndex+1]
}
