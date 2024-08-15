package Array

import "sort"

/*
给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。

你可以假设每种输入只会对应一个答案。但是，数组中同一个元素在答案里不能重复出现。

你可以按任意顺序返回答案。
 */
func TwoSum(nums []int, target int) []int {
	numMap := make(map[int]int, len(nums))
	for i, num := range nums {
		if v, ok := numMap[target-num]; ok {
			return []int{v, i}
		}
		numMap[num] = i
	}
	return []int{-1,-1}
}

func TwoSumII(nums []int, target int) []int {
	numMap := make(map[int]int, len(nums))
	for i, num := range nums {
	    numMap[num] = i
	}

	for i, num := range nums {
	    if v, ok := numMap[target-num]; ok {
	        if v != i { // if num == target/2, and it appears twice
	            return []int{i, v}
	        }
	    }
	}
	return []int{-1,-1}
}

func TwoSumIII(nums []int, target int) []int {
	numMap := make(map[int]int, len(nums))
	dupMap := make(map[int]int)
	for i, num := range nums {
		if _, ok := numMap[num]; !ok {
			numMap[num] = i
		} else {
			dupMap[num] = i
		}
	}

	sort.Ints(nums)
	left, right := 0, len(nums)-1
	for left < right {
		if nums[left] + nums[right] == target {
			if nums[left] == nums[right] {
				return []int{numMap[nums[left]], dupMap[nums[right]]}
			}
			return []int{numMap[nums[left]], numMap[nums[right]]}
		} else if nums[left] + nums[right] < target {
			left++
		} else if nums[left] + nums[right] > target {
			right--
		}
	}
	return []int{-1,-1}
}

