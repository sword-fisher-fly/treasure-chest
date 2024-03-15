package Classic

import "fmt"

func FindMin(nums []int) int {
	start, end := 0, len(nums)-1
	for start < end {
		mid := start + (end-start)>>1
		if nums[mid] > nums[end] {
			start = mid + 1
		} else {
			end = mid
		}
	}
	return nums[start]
}

/*
   Suppose an array sorted in ascending order is ratated at some pivot unknown to you beforehand.
i.e., [0,1,2,3,5,6,7] might become [5,6,7,0,1,2,3]
You are given a target value to search.If found in the array return its index, otherwise return -1.
You may assume no duplicate exists in the array.
Your algorithms's runtime complexity must be in the order of O(log n)
*/
func SearchInRotatedArray(nums []int, target int) int {
	left, right := 0, len(nums)

	for left < right {
		mid := (left + right) / 2
		if target == nums[mid] {
			return mid
		}
		// Left side is ordered
		if nums[left] < nums[mid] {
			if nums[left] <= target && target < nums[mid] {
				right = mid
			} else {
				left = mid + 1
			}
		} else {
			//Right side is ordered
			if nums[mid] < target && target <= nums[right-1] {
				left = mid + 1
			} else {
				right = mid
			}
		}
		fmt.Printf("left:%d, right:%d\n", left, right)
	}

	return -1
}
