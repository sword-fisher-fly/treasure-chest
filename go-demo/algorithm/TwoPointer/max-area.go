package TwoPointer

// Most rain water
func MaxArea(nums []int) int {
	var ans int
	left, right := 0, len(nums)-1

	for left < right {
		ans = max(ans, (right-left)*min(nums[left], nums[right]))
		if nums[left] < nums[right] {
			left++
		} else {
			right--
		}
	}
	return ans
}
