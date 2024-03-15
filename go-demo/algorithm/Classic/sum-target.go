package Classic

import (
	"math"
	"sort"
)

func TwoSum(nums []int, target int) [][]int {
	res := [][]int{}
	sort.Ints(nums)
	right := len(nums)-1
	for i := 0; i < len(nums); i++ {
		if i > 0 && nums[i] == nums[i-1] {
			continue
		}
		for i < right {
			if nums[i] + nums[right] == target {
				res = append(res, []int{nums[i], nums[right]})
				break
			}
			right--
		}
		
	}
	return res
}

func ThreeSum(nums []int, target int) [][]int {
	sort.Ints(nums)
	res := [][]int{}
	for i := 0; i < len(nums)-2; i++ {
		if i > 0 && nums[i] == nums[i-1] {
			continue
		}
		left, right := i+1, len(nums)-1
		for left < right {
			if nums[i]+nums[left]+nums[right] == target {
				res = append(res, []int{nums[i], nums[left], nums[right]})
				for left < right && nums[right] == nums[right-1]  {
					right--
				}
				for left < right &&  nums[left] == nums[left+1] {
					left++
				}
				left++
				right--
			} else if nums[i]+nums[left]+nums[right] > target {
				right--
			} else {
				left++
			}
		}
	}
	return res
}

func abs(x int) int {
	if x > 0 {
		return x
	}
	return -x
}

func ThreeSumClosest(nums []int, target int) int {
	var res int
	sort.Ints(nums)
	minSub := math.MaxInt
	for i := 0; i < len(nums); i++ {
		if i > 0 && nums[i] == nums[i-1] {
			continue
		}
		left, right := i+1, len(nums)-1
		for left < right {
			if abs(nums[i]+nums[left]+nums[right]-target) < minSub {
				res = nums[i]+nums[left]+nums[right]
				minSub = abs(res-target)
			}
			if nums[i]+nums[left]+nums[right] > target {
				right--
			} else {
				left++
			}
		}
	}
	return res
}

func FourSum(nums []int, target int) [][]int {
	res := [][]int{}
	sort.Ints(nums)
	for i := 0; i < len(nums)-3; i++ {
		if i > 0 && nums[i] == nums[i-1] {
			continue
		}
		for j := i+1; j < len(nums)-2; j++ {
			if j == i+1 ||  nums[j] != nums[j-1] {
				left, right := j+1, len(nums)-1
				for left < right {
					if nums[i] + nums[j] + nums[left] + nums[right] == target {
						res = append(res, []int{nums[i],nums[j],nums[left],nums[right]})
						for left < right && nums[left] == nums[left+1] {
							left++
						}
						for left < right && nums[right] == nums[right-1]  {
							right--
						}
						left++
						right--
					} else if nums[i] + nums[j] + nums[left] + nums[right] < target {
						left++
					} else {
						right--
					}
				}
			}
		}
	}
	return res
}
