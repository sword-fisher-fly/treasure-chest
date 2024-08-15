package Dynamic

//https://leetcode-cn.com/problems/trapping-rain-water/solution/jie-yu-shui-by-leetcode-solution-tuvc/
func Trap(height []int) int {
	var ans int
	l := len(height)
	for i := 1; i < l-1; i++ {
		var maxLeft, maxRight int
		for j := i; j >= 0; j-- {
			maxLeft = max(maxLeft, height[j])
		}
		for j := i; j < l; j++ {
			maxRight = max(maxRight, height[j])
		}
		ans += min(maxLeft, maxRight) - height[i]
		//fmt.Printf("i=%d, height[i]=%d, ans=%d\n", i, height[i], ans)
	}
	return ans
}

//
func TrapII(height []int) int {
	if len(height) == 0 {
		return 0
	}
	size := len(height)
	leftMax, rightMax := make([]int, size), make([]int, size)
	leftMax[0], rightMax[size-1] = height[0], height[size-1]
	for i := 1; i < size; i++ {
		leftMax[i] = max(leftMax[i-1], height[i])
	}
	for i := size - 2; i >= 0; i-- {
		rightMax[i] = max(rightMax[i+1], height[i])
	}
	var ans int
	for i := 1; i < size; i++ {
		ans += min(leftMax[i], rightMax[i]) - height[i]
	}
	return ans
}

func TrapIII(height []int) int {
	if len(height) <= 1 {
		return 0
	}
	var ans int
	stack := []int{height[0]}
	for i := 1; i < len(height); i++ {
		for len(stack) != 0 && height[i] > height[len(stack)-1] {
			// height: 0 1 0 3
			top := stack[len(stack)-1]
			stack = stack[:len(stack)-1]
			if len(stack) == 0 {
				break
			}
			//第i-1位置雨水
			//i=3, top = 0, left = 1, width=1, height=1
			left := stack[len(stack)-1]
			curWidth := i - left - 1
			curHeight := min(height[left], height[i]) - height[top]
			ans += curWidth * curHeight
		}
		stack = append(stack, height[i])
	}
	return ans
}

func TrapIIII(height []int) int {
	var ans int
	left, right := 0, len(height)-1
	leftMax, rightMax := 0, 0
	for left < right {
		leftMax = max(leftMax, height[left])
		rightMax = max(rightMax, height[right])
		if height[left] < height[right] {
			//leftMax < rightMax min(leftMax, rightMax) = leftMax
			ans += leftMax - height[left]
			left++
		} else {
			//leftMax >= rightMax
			ans += rightMax - height[right]
			right--
		}
	}
	return ans
}
