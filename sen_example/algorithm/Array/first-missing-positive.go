package Array

//https://leetcode-cn.com/problems/first-missing-positive/solution/que-shi-de-di-yi-ge-zheng-shu-by-leetcode-solution/
//时间复杂度为 O(N) 且空间复杂度为 O(1)
func FirstMissingPositive(nums []int) int {
	n := len(nums)
	for i := range nums {
		if nums[i] <= 0 {
			nums[i] = n + 1
		}
	}

	for i := range nums {
		num := abs(nums[i])
		if num-1 < n &&nums[num-1] > 0 {
			nums[num-1] = -nums[num-1]
		}
	}

	for i := range nums {
		if nums[i] > 0 {
			return i + 1
		}
	}
	return n + 1
}

func abs(a int) int {
	if a < 0 {
		return -a
	}
	return a
}

func FirstMissingPositiveII(nums []int) int {
	n := len(nums)
	for i := 0; i < n; i++ {
		//nums[i]-1 != i wrong
		for 0 < nums[i] && nums[i] <= n && nums[nums[i]-1] != nums[i] {
			nums[i], nums[nums[i]-1] = nums[nums[i]-1], nums[i]
		}
	}
	for i := range nums {
		if i+1 != nums[i] {
			return i + 1
		}
	}
	return n + 1
}
