package Array

// nums array的每个元素值表示从该位置能跳的最大步数
// 如果能从nums[0]跳到数组最后一个位置，则返回true，否则返回false
func CanJump(nums []int) bool {
    var rightMost int
    for i := 0; i < len(nums); i++ {
        if i <= rightMost { //key condition, if i > rightMost, break the for loop
            if nums[i] + i > rightMost {
                rightMost =nums[i]+i
            }
            if rightMost >= len(nums)-1 {
               return true
            }
        } else {
            break
        }
    }
    return false
}
