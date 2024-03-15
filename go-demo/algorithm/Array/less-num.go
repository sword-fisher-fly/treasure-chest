package Array

/*
  Input:
    1) nums is an array of non-negative integer
    2) the value of the element is less or equal than 100
  Output:
    accumulate the amount of the numbers less or equal than each element in the array

  Example:
    Input: [30 50 100]
    Output: [1 2 3]
*/

func LessNumber(nums []int) []int {
	if len(nums) < 1 {
		return []int{}
	}
	const N = 101
	seats := make([]int, N)
	for _, num := range nums {
		seats[num] += 1
	}
	count := 0
	for i, seat := range seats {
		if seat > 0 {
			seats[i] += count
			count += seat
		}
	}
	res := make([]int, len(nums))
	for i, num := range nums {
		res[i]= seats[num]
	}
	return res
}
