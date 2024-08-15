package Backtracing

import (
	"sort"
)

func SubsetsWithNoDup(nums []int) [][]int {
	c, res := []int{}, [][]int{}
	sort.Ints(nums)
	for k := 0; k <= len(nums); k++ {
		generateSubsetWithNoDup(nums, k, 0, c, &res)
	}
	return res
}

func generateSubsetWithNoDup(nums []int, k, start int, c []int, res *[][]int) {
	if len(c) == k {
		tmp := make([]int, len(c))
		copy(tmp, c)
		*res = append(*res, tmp)
		return
	}
	for i := start; i < len(nums); i++ {
		//if i > start && nums[i] == nums[i-1] {
		//	continue
		//}
		c = append(c, nums[i])
		generateSubsetWithNoDup(nums, k, i+1, c, res)
		c = c[:len(c)-1]
	}
}

func SubsetsWithDuplicate(nums []int) [][]int {
	c, res := []int{}, [][]int{}
	sort.Ints(nums)
	for k := 0; k <= len(nums); k++ {
		generateSubsetWithDup(nums, k, 0, c, &res)
	}
	return res
}

func generateSubsetWithDup(nums []int, k, start int, c []int, res *[][]int) {
	if len(c) == k {
		tmp := make([]int, len(c))
		copy(tmp, c)
		*res = append(*res, tmp)
		return
	}
	for i := start; i < len(nums); i++ {
		if i > start && nums[i] == nums[i-1] {
			continue
		}
		c = append(c, nums[i])
		generateSubsetWithDup(nums, k, i+1, c, res)
		c = c[:len(c)-1]
	}
}
