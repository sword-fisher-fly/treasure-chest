package Array

func SearchRange(nums []int, target int) []int {
	res := []int{-1, -1}
	left, right := 0, len(nums)-1
	for left <= right {
		mid := (left + right) / 2
		if nums[mid] < target {
			left = mid + 1
		} else if nums[mid] > target {
			right = mid - 1
		} else {
			for mid > 0 && nums[mid-1] == nums[mid] {
				mid--
			}
			res[0] = mid
			for mid < len(nums)-1 && nums[mid] == nums[mid+1] {
				mid++
			}
			res[1] = mid
			break
		}
	}
	return res
}

func SearchRangeII(nums []int, target int) []int {
	left, right := 0, len(nums)-1
	for left <= right {
		if nums[right] < target || nums[left] > target {
			break
		}
		if nums[left] < target && target < nums[right] {
			left++
			right--
			continue
		}
		if nums[left] == target {
			for nums[right] != target {
				right--
			}
			return []int{left, right}
		}
		if nums[right] == target {
			for nums[left] != target {
				left++
			}
			return []int{left, right}
		}
	}
	return []int{-1, -1}
}
