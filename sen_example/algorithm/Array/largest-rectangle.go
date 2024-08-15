package Array

//https://leetcode-cn.com/problems/largest-rectangle-in-histogram/solution/zhu-zhuang-tu-zhong-zui-da-de-ju-xing-by-leetcode-/

func LargestRectangle(arr []int) int {
	if len(arr) == 0 {
		return 0
	}
	var minHeight, ans int
	minHeight = arr[0]
	n := len(arr)
	for left := 0; left < n; left++ {
		minHeight = arr[left]
		for right := left; right < n; right++ {
			minHeight = min(minHeight, arr[right])
			ans = max(ans, (right-left+1)*minHeight)
		}
	}
	return ans
}

func LargestRectangleII(heights []int) int {
	if len(heights) == 0 {
		return 0
	}

	n := len(heights)
	var ans int
	for i := 0; i < n; i++ {
		mid := heights[i]
		left, right := i, i
		if left-1 >= 0 && heights[left-1] >= mid {
			left--
		}
		if right+1 < n && heights[right+1] >= mid {
			right++
		}
		ans = max(ans, (right-left+1)*mid)
	}
	return ans

}

//log(n) 分别找出左右第一个小于当前元素值得下标，如左边越界则为-1，如右边越界则为n+1, 宽度为right[i]-left[i]-1
// heights: [6, 7, 5, 2,4,5,9,3]
// left:    [−1,0,−1,−1,3,4,5,3]
// right:   [2, 2, 3, 8,7,7,7,8]
func LargestRectangleIII(heights []int) int {
	n := len(heights)
	var ans int
	stack := []int{}
	left, right := make([]int, n), make([]int, n)
	for i := 0; i < n; i++ {
		if len(stack) > 0 && heights[stack[len(stack)-1]] >= heights[i] {
			stack = stack[:len(stack)-1]
		}
		if len(stack) == 0 {
			left[i] = -1
		} else {
			left[i] = stack[len(stack)-1]
		}
		stack = append(stack, i)
	}
	stack = make([]int, 0)
	for i := n - 1; i >= 0; i-- {
		if len(stack) > 0 && heights[stack[len(stack)-1]] >= heights[i] {
			stack = stack[:len(stack)-1]
		}
		if len(stack) == 0 {
			right[i] = n
		} else {
			right[i] = stack[len(stack)-1]
		}
		stack = append(stack, i)
	}

	for i := 0; i < n; i++ {
		ans = max(ans, (right[i]-left[i]-1)*heights[i])
	}
	return ans
}

func LargestRectangleIIII(heights []int) int {
	n := len(heights)
	left, right := make([]int, n), make([]int, n)
	for i := range right {
		right[i] = n
	}

	var stack []int
	for i := 0; i < n; i++ {
		for len(stack) > 0 && heights[stack[len(stack)-1]] >= heights[i] {
			//[6, 7, 5, 2,4,5,9,3]
			right[stack[len(stack)-1]] = i
			stack = stack[:len(stack)-1]
		}

		if len(stack) == 0 {
			left[i] = -1
		} else {
			left[i] = stack[len(stack)-1]
		}
		stack = append(stack, i)
	}
	var ans int
	for i := 0; i < n; i++ {
		ans = max(ans, (right[i]-left[i]-1)*heights[i])
	}
	return ans
}

// func LargestRectangleV(heights []int) int {
// 	if len(heights) == 0 {
// 		return 0
// 	}
// 	stack := []int{}
// 	var maxArea int
// 	for i := 0; i <= len(heights); i++ {
// 		cur := -1
// 		if i < len(heights) {
// 			cur = heights[i]
// 		}
// 		for len(stack) != 0 && cur <= heights[len(stack)-1] {
// 			curHeight := heights[len(stack)-1]
// 			stack = stack[:len(stack)-1]
// 			curWidth := i
// 			if len(stack) != 0 {
// 				curWidth = i - stack[len(stack)-1] - 1
// 			}
// 			maxArea = max(maxArea, curHeight*curWidth)
// 		}
// 		stack = append(stack, i)
// 	}
// 	return maxArea
// }

// func LargestRectangleV(heights []int) int {
// 	stack := []int{}
// 	var ans int
// 	//heights = append(heights, 0)
// 	var i int
// 	for i < len(heights) {
// 		if len(stack) == 0 || heights[i] > heights[len(stack)-1] {
// 			stack = append(stack, i)
// 			i++
// 		} else {
// 			top := stack[len(stack)-1]
// 			stack = stack[:len(stack)-1]
// 			var width int
// 			if len(stack) == 0 {
// 				width = i
// 			} else {
// 				width = i - top - 1
// 			}
// 			ans = max(ans, heights[top]*width)
// 		}
// 	}
// 	return ans
// }
