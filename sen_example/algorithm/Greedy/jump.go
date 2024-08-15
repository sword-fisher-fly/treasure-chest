package Greedy

// 0,1,2,3
// 3,2,1,1,5

// 实时更新i的最大边界
func CanJump(arr []int) bool {
	reach := 1
	for i := 0; i < reach && reach < len(arr); i++ {
		reach = max(reach, i+1+arr[i])
	}
	return reach >= len(arr)
}

func CanJumpII(arr []int) bool {
	if len(arr) == 0 {
		return true
	}

	leftMost := len(arr) - 1
	for i := len(arr) - 2; i >= 0; i-- {
		if i+arr[i] >= leftMost {
			leftMost = i
		}
	}
	return leftMost == 0
}

//走到A[i]时剩余最大步数
func CanJumpIII(arr []int) bool {
	if len(arr) == 0 {
		return true
	}
	f := make([]int, len(arr))
	f[0] = 0
	for i := 1; i < len(arr); i++ {
		f[i] = max(f[i-1], arr[i-1]) - 1
		if f[i] < 0 {
			return false
		}
	}
	return f[len(arr)-1] >= 0
}
