package Greedy

func jumpWithLeastStep(nums []int) int {
	if len(nums) == 1 {
		return 0
	}
	var step, left, right int
	for left <= right {
		step++
		old_right := right
		for i := left; i <= old_right; i++ {
			new_right := i + nums[i]
			if new_right >= len(nums)-1 {
				return step
			}
			if new_right > right {
				right = new_right
			}
		}
		left = old_right + 1
	}
	return 0
}
// Something is wrong!!

//func jumpWithLeastStepII(nums []int) int {
//	var result, last, cur int
//	for i := 0; i < len(nums); i++ {
//		if i > last {
//			last = cur
//			result++
//		}
//		cur = max(cur, i+nums[i])
//		fmt.Printf("result=%d, cur=%d, i=%d, nums[%d]=%d\n", result, cur, i, i, nums[i])
//	}
//	if cur < len(nums) {
//		return 0
//	}
//	return result
//}
