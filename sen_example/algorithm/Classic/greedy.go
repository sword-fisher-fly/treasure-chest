package Classic

import (
	"fmt"
	"math"
	"sort"
)

func GasStationII(gas, costs []int) int {
	curSum, totalSum := 0, 0
	start := 0
	for i := range gas {
		curSum += gas[i] - costs[i]
		totalSum = curSum
		if curSum < 0 {
			start = i + 1
			curSum = 0
		}
	}
	if totalSum < 0 {
		return -1
	}
	return start
}

//https://leetcode-cn.com/problems/partition-labels/
// 字符串s由小写字母组成，将字符串分成尽可能多的片段，同一个字母最多出现在一个片段中。
// 返回一个表示每个字符串片段的长度的列表
// 输入: "ababcbacadefegdehijhklij"
// 输出：[9,7,8] 划分结果为: "ababcbaca", "defegde", "hijhklij"

func PartionLabels(s string) []int {
	hash := [27]int{}
	for i := range s {
		hash[s[i]-'a'] = i
	}
	var res []int
	left, right := 0, 0
	for i := 0; i < len(s); i++ {
		right = max(right, hash[s[i]-'a'])
		if i == right {
			res = append(res, right-left+1)
			left = i + 1
		}
	}
	return res
}

//https://leetcode-cn.com/problems/jump-game/
/*
	给定一个非负整数数组，最初位于数组第一个位置
	数组中每一个元素值代表在该位置可以跳跃的最大长度，判断能否到达最后一个位置
*/

func CanJump(nums []int) bool {
	rightMost := 0

	for i := range nums {
		if i <= rightMost {
			rightMost = max(rightMost, i+nums[i])
		} else {
			return false
		}
	}
	return true
}

func CanJumpII(nums []int) bool {
	rightMost := 0

	for i := range nums {
		if i <= rightMost {
			rightMost = max(rightMost, i+nums[i])
			if rightMost >= len(nums) {
				return true
			}
			continue
		}
		return false
	}
	return true
}

//https://leetcode-cn.com/problems/jump-game-ii/
// 使用最少的跳跃次数到达数组的最后一个位置(假定肯定可以跳到最后一个位置)
// 思路: 局部最优，当前可移动距离尽可能多走，如果没到终点，步数+1。
//      整体最优：一步尽可能多走，从而达到最优
func Jump(nums []int) int {
	curDistance, nextDistance := 0, 0

	var res int
	//2 3 1 1 4
	for i := range nums {
		nextDistance = max(nums[i]+i, nextDistance)
		if i == curDistance {
			curDistance = nextDistance
			res++
			fmt.Printf("curDistance=%d, res=%d\n", curDistance, res)
			if curDistance >= len(nums)-1 {
				break
			}
		}
	}
	return res
}

//https://leetcode-cn.com/problems/wiggle-subsequence/
/*
如果连续数字之间的差严格地在正数和负数之间交替，则数字序列称为摆动序列
给定一个整数序列，返回作为摆动序列的最长子序列的长度。
*/
func WiggleMaxLength(nums []int) int {
	if len(nums) < 2 {
		return len(nums)
	}
	curDiff, preDiff := 0, 0
	result := 1
	for i := 1; i < len(nums); i++ {
		curDiff = nums[i] - nums[i-1]
		if curDiff > 0 && preDiff <=0 || curDiff < 0 && preDiff >= 0{
			result++
			preDiff= curDiff
		}
	}
	return result
}

//https://leetcode-cn.com/problems/maximize-sum-of-array-after-k-negations/
/*
  给定一个整数数组A，我们只能用以下方式修改数组：选择某个索引i并将A[i]替换为-A[i]，然后
总共重复这个过程K次。以这种方式修改数组后，返回数组可能的最大值
贪心：
   1） 尽可能的把负数绝对值大的数翻转
   2） 如K还大于0，则重复返回最小的数
*/

func LargestSumAfterKNegations(nums []int, K int) int {
	A := make([]int, len(nums))
	copy(A, nums)
	sort.Sort(Abs(A))
	var res int
	for i := 0; i < len(A); i++ {
		if A[i] < 0 && K > 0 {
			A[i] *=-1
			K--
		}
	}
	for K > 0 {
		A[len(A)-1] *= -1
		K--
	}
	for i := 0; i < len(A); i++ {
		res += A[i]
	}
	return res
}

func LargestSumAfterKNegationsII(nums []int, K int) int {
	A := make([]int, len(nums))
	copy(A, nums)
	sort.Sort(Abs(A))
	var res int
	for i := range A {
		if A[i] < 0 && K > 0 {
			res += -A[i]
			K--
		} else {
			res += A[i]
		}
	}
	if K <= 0 {
		return res
	}

	if K & 1 == 1 {
		res -= 2*A[len(A)-1]
	}
	return res
}

type Abs []int

func (a Abs) Len() int {
	return len(a)
}

func (a Abs) Less(i, j int) bool {
	return math.Abs(float64(a[i])) > math.Abs(float64(a[j]))
}

func (a Abs) Swap(i, j int) {
	a[i], a[j] = a[j], a[i]
}

//https://leetcode-cn.com/problems/queue-reconstruction-by-height/
/*
    people[i] = [hi,ki]
	hi: 第i个人的身高为hi, ki: 正好有ki个身高大于或等于hi的人
	重新排列使得最终格式化的数组queue满足要求，即queue[j]=[hj,kj]是队列中第j个人的属性

	Note: 前提条件是可解
*/

func ReconstructQueue(people [][2]int) [][2]int{
	pq := make(PeopleQueue, len(people))
	for i := range people {
		pq[i] = People{people[i][0], people[i][1]}
	}
	sort.Sort(pq)
	res := [][2]int{}
	for i := 0; i < len(pq); i++ {
		pos := pq[i].above
		if len(res) <= pos {
			res = append(res, [2]int{pq[i].height, pq[i].above})
		} else {
			temp := append([][2]int{}, res[pos:]...)
			res = append(res[:pos], [2]int{pq[i].height, pq[i].above})
			res = append(res, temp...)
		}
	}
	return res
}

type People struct {
	height int
	above int
}

type PeopleQueue []People

func (q PeopleQueue) Len() int {
	return len(q)
}

func (q PeopleQueue) Less(i, j int) bool {
	if q[i].height == q[j].height {
		return q[i].above < q[j].above
	}
	return q[i].height > q[j].height
}

func (q PeopleQueue) Swap(i, j int) {
	q[i], q[j] = q[j], q[i]
}

/*
https://leetcode-cn.com/problems/minimum-number-of-arrows-to-burst-balloons
一支弓箭可以沿着 x 轴从不同点完全垂直地射出。在坐标 x 处射出一支箭，若有一个气球的直径的开始和结束坐标为 xstart，xend， 
且满足  xstart ≤ x ≤ xend，则该气球会被引爆。可以射出的弓箭的数量没有限制。 弓箭一旦被射出之后，可以无限地前进。我们想
找到使得所有气球全部被引爆，所需的弓箭的最小数量。
*/

func FindMinArrowsShot(points [][2]int) int {
	ps := make(Points, len(points))
	for i := range points {
		ps[i] = Point{start: points[i][0], end: points[i][1]}
	}
	sort.Sort(ps)
	res := 1

	for i := 1; i < len(points); i++ {
		if ps[i].start > ps[i-1].end {
			res++
		} else {
			ps[i].end = min(ps[i].end, ps[i-1].end)
		}
	}
	return res
}

type Point struct {
	start, end int
}

type Points []Point

func (p Points) Len() int {
	return len(p)
}

func (p Points) Less(i, j int) bool {
	return p[i].start < p[j].start
}

func (p Points) Swap(i, j int) {
	p[i], p[j] = p[j], p[i]
}


// 默认最小值为0
func MaxSubArray(nums []int) int {
	var ret int 
	count := 0
	for i := 0; i < len(nums); i++ {
		count += nums[i]
		if count > ret {
			ret = count
		}
		if count < 0 {
			count = 0
		}
	}
	return ret
}
