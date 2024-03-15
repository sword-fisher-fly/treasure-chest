package Array

/*
  Given an array, the value of each element is between [1,n]. n is the length of the array.
  1) some elem appears twice, but the other appears only once.

  Find out all the element which appears twice without using extra space and the time complexity should be O(n)
*/
func FindElemsAppearTwice(nums []int) []int {
	res := []int{}
	//2, 3, 4, 5, 2, 3, 7, 8
	// 1) 2,-3, 4, 5, 2,3,7,8
	// 2) 2,-3,-4, 5, 2,3,7,8
	// 3) 2,-3,-4,-5, 2,3,7,8
	// 4) 2,-3,-4,-5,-2,3,7,8
	// 5) 2,-3,-4,-5,-2,3,7,8  res ={2}
	// 6) 2,-3,-4,-5,-2,3,7,8  res ={2,3}
	// 7) 2,-3,-4,-5,-2,3,7,8  res ={2,3}
	// 8) 2,-3,-4,-5,-2,3,7,8  res ={2,3}
	for i:= 0; i < len(nums); i++ {
		v := nums[i]
		if v > 0 {
			if nums[v-1] > 0 {
				nums[v-1] = -nums[v-1]
			} else {
				res = append(res, v)
			}
		} else {
			if nums[-v-1] > 0 {
				nums[-v-1] = -nums[-v-1]
			} else {
				res = append(res, -v)
			}
		}
	}
	return res
}
