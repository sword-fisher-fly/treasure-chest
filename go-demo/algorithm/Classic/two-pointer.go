package Classic

import "math"

// 在一个数组中删除目标值
func RemoveTarget(nums []int, target int) []int {
	slow, fast := 0, 0
	for fast = 0; fast < len(nums); fast++ {
		if target != nums[fast] {
			nums[slow] = nums[fast]
			slow++
		}
	}
	return nums[:slow]
}

//长度最小的子数组
/*
   给定一个含有n个正整数的数组和一个正整数s，找出该数组中满足和>=s的长度最小的
连续子数组，并返回其长度。如果不存在符合条件的子数组，则返回0

输入: nums=[2,3,1,2,4,3] s=7
*/

func MinSubArrayLen(nums []int, target int) int {
	left, right := 0, 0
	var sum, minLen int
	minLen = math.MaxInt
	for right < len(nums) {
		sum += nums[right]
		for sum >= target {
			minLen = min(minLen, right-left+1)
			sum -= nums[left]
			left++
		}
		right++
	}
	if minLen == math.MaxInt {
		return 0
	}
	return minLen
}
