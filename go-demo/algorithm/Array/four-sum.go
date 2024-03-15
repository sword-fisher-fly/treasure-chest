package Array

import "sort"

// 规律性
func FourSum(nums []int) [][]int {
	res := [][]int{}
	sort.Ints(nums)

	for i := 0; i < len(nums)-3; i++ {
		if i == 0 || (i > 0 && nums[i] != nums[i-1]) {
			for j := i+1; j < len(nums)-2; j++ {
				if j == i+1 || nums[j] != nums[j-1] {
					left, right := j+1, len(nums)-1
					sum := -nums[i]-nums[j]
					for left < right {
						if nums[left] + nums[right] == sum {
							res = append(res, []int{nums[i], nums[j], nums[left], nums[right]})
							for left < right && nums[left] == nums[left+1] {
								left++
							}
							for left < right && nums[right] == nums[right-1] {
								right--
							}
							left++
							right--
					 	} else if nums[left]+nums[right] < sum{
							left++
						} else {
							right--
						}
					}
				}
			}
		}
	}
	return res
}
