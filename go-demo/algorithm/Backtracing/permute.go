package Backtracing

func Permute(nums []int) [][]int {
	res := [][]int{}
	backtracePermute(nums, 0, &res)
	return res
}

func backtracePermute(nums []int, start int, res *[][]int) {
	if start == len(nums) {
		tmp := make([]int, len(nums))
		copy(tmp, nums)
		*res = append(*res, tmp)
		return
	}
	for i := start; i < len(nums); i++ {
		nums[i], nums[start] = nums[start], nums[i]
		backtracePermute(nums, start+1, res)
		nums[i], nums[start] = nums[start], nums[i]
	}
}

func PermuteII(nums []int) [][]int {
	res := [][]int{}
	path := []int{}
	used := make([]bool, len(nums))
	backtracePermuteII(nums, path, used, &res)
	return res
}

func backtracePermuteII(nums []int, path []int, used []bool, res *[][]int) {
	if len(path) == len(nums) {
		tmp := make([]int, len(nums))
		copy(tmp, path)
		*res = append(*res, tmp)
		return
	}

	for i := 0; i < len(nums); i++ {
		if used[i] {
			continue
		}
		used[i] = true
		path = append(path, nums[i])
		backtracePermuteII(nums, path, used, res)
		path = path[:len(path)-1]
		used[i] = false
	}
}
