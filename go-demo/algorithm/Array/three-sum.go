package Array

import "sort"

//https://leetcode-cn.com/problems/3sum/solution/yi-miao-jiu-neng-kan-dong-de-dong-tu-jie-unfp/
func ThreeSum(nums []int) [][]int {
	var uniqNum []int
	numMap := make(map[int]int)
	for _, num := range nums {
		if _, ok := numMap[num]; !ok {
			numMap[num] = 1
			uniqNum = append(uniqNum, num)
		} else {
			numMap[num] += 1
		}
	}

	sort.Ints(uniqNum)
	res := make([][]int, 0)
	for i, uniq := range uniqNum {
		if numMap[uniq] >= 3 && uniq == 0 {
			res = append(res, []int{0, 0, 0})
			continue
		}
		if numMap[uniq] >= 2 && uniq != 0 {
			if _, exist := numMap[-uniq*2]; exist {
				res = append(res, []int{uniq, uniq, -uniq * 2})
			}
		}
		for j := i + 1; j < len(uniqNum); j++ {
			if _, exist := numMap[-uniq-uniqNum[j]]; exist && -uniq-uniqNum[j] > uniqNum[j] {
				res = append(res, []int{uniq, uniqNum[j], -uniq - uniqNum[j]})
			}
		}
	}
	return res
}

func ThreeSumII(nums []int) [][]int {
	res := [][]int{}
	sort.Ints(nums)

	for i, num := range nums {
		target := 0 - num
		if i > 0 && nums[i] == nums[i-1] {
			continue
		}
		left, right := i+1, len(nums)-1
		for left < right {
			if nums[left]+nums[right] == target {
				res = append(res, []int{num, nums[left], nums[right]})
				for left < right && nums[left] == nums[left+1] {
					left++
				}
				for left < right && nums[right] == nums[right-1] {
					right--
				}
				left++
				right--
			} else if nums[left]+nums[right] < target {
				left++
			} else {
				right--
			}
		}
	}
	return res
}

func ThreeSumIII(nums []int) [][]int {
	sort.Ints(nums)
	res := [][]int{}
	for i := 0; i < len(nums)-2; i++ {
		if i == 0 || (i>0 && nums[i] != nums[i-1]) {
			left, right := i+1, len(nums)-1
			sum := -nums[i]
			for left < right {
				if nums[left] + nums[right] == sum {
					res = append(res, []int{nums[i], nums[left], nums[right]})
					for left < right && nums[left] == nums[left+1] {
						left++
					}
					for left < right && nums[right] == nums[right-1] {
						right--
					}
					left++
					right--
				} else if nums[left]+nums[right] < sum {
					left++
				} else {
					right--
				}
			}
		}
	}
	return res
}
