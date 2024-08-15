package Backtracing

import "sort"

func CombinationSum(nums []int, target int) [][]int {
	var res [][]int
	var comb []int
	sort.Ints(nums)
	combinationSumHelper(nums, target, 0, comb, &res)
	return res
}

func combinationSumHelper(nums []int, target int, index int, comb []int, res *[][]int) {
	if target == 0 {
		tmp := make([]int, len(comb))
		copy(tmp, comb)
		*res = append(*res, tmp)
		return
	}
    // 1)剪枝 2）追加 3）递归 4）回溯
	for i := index; i < len(nums); i++ {
		if nums[i] > target {
			break
		}
		comb = append(comb, nums[i])
		combinationSumHelper(nums, target-nums[i], i, comb, res)
		comb = comb[:len(comb)-1]
	}
}
