package Array

func RemoveElement(arr []int, target int) int {
	var slowIndex, fastIndex int
	for fastIndex = 0; fastIndex < len(arr); fastIndex++ {
		if target != arr[fastIndex] {
			arr[slowIndex] = arr[fastIndex]
			slowIndex++
		}
	}
	return slowIndex
}
