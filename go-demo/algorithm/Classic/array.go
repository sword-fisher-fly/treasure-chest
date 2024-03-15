package Classic

import (
	"fmt"
	"math"
)

// 给定一个数组，固定长度的滑动窗口从左到右，依次输出滑动窗口内的最大值

// 滑动窗口每次向右移动一个数字，意味着左边可能需要删除，右边界窗口对应数字需要压入队列

// 构造一个队列, 最大容量k
// pop(x): 当x==队列头部，才删除对头数据
// push(x): 如队尾>x, 直接进队列，否则，依次缩减队列直到 队尾为空或是队尾数据>x
// front(x): 返回对头数据，为当前滑动窗口最大值

type Queue struct {
	buf []int
}

func NewQueue(k int) *Queue {
	return &Queue{buf: make([]int, 0, k)}
}

func (q *Queue) Pop(x int) {
	if q.Front() == x {
		q.buf = q.buf[1:]
	}
}

func (q *Queue) Push(x int) { 
	for v := len(q.buf)-1; v >= 0; v-- {
		if q.buf[v] < x {
			q.buf = q.buf[:v]
		}
	}
	q.buf = append(q.buf, x)
	fmt.Printf("Queue: %v\n", q.buf)
}

func (q *Queue) Front() int {
	if !q.IsEmpty() {
		return q.buf[0]
	}
	return math.MinInt
}

func (q *Queue) IsEmpty() bool {
	return len(q.buf) == 0
}

func MaxValueInSlidingWindow(arr []int, k int) []int {
	if k > len(arr) {
		return []int{}
	}
	queue := NewQueue(k)
	for i := 0; i < k; i++ {
		queue.Push(arr[i])
	}
	res := []int{queue.Front()}
	for i := k; i < len(arr); i++ {
		queue.Pop(arr[i-k])
		queue.Push(arr[i])
		res = append(res, queue.Front())
	}
	return res
} 

// 给定一个有序数组和目标值，如目标值在数组中，则输出目标值在数组中的左右边界, 如不存在则输出 [-1,-1]
// Input: 1,2,3,3,4,5  target:3  Output: [2,3]
// Input: 1,2,3,4,5    target:6  Output: [-1,-1]
func SearchRange(nums []int, target int) []int {
	res := []int{-1,-1}
	left, right := 0, len(nums)
	for left < right {
		mid := left + (right-left)>>1
		if nums[mid]  == target {
			i, j := mid, mid
			for i >= 0 && nums[i] == target {
				i--
			}
			for j < len(nums) && nums[j] == target {
				j++
			}
			res = []int{i+1, j-1}
			break
		} else if nums[mid] > target {
			right = mid
		} else {
			left = mid + 1
		}
	}
	return res
}

func FindMedianOfTwoSortedArray(nums1, nums2 []int) float64 {
	m, n := len(nums1), len(nums2)
	if m > n {
		return FindMedianOfTwoSortedArray(nums2, nums1)
	}
	length := m+n
	if length & 1 == 1 {
		return float64(findKthInTwoSortedArray(nums1, nums2, len(nums1), len(nums2), (length+1)/2))
	}
	return (float64(findKthInTwoSortedArray(nums1,nums2,len(nums1), len(nums2), length/2)) + float64(findKthInTwoSortedArray(nums1,nums2,len(nums1), len(nums2), length/2+1)))/2
}

func findKthInTwoSortedArray(nums1, nums2 []int, m, n, k int) int {
	if m == 0 {
		return nums2[k-1]
	}
	if n == 0 {
		return nums1[k-1]
	}

	if k == 1 {
		return min(nums1[0], nums2[0])
	}

	idx1 := min(m, k/2)
	idx2 := k - idx1
	// idx1 + idx2 == k  m+n=10 k=5 idx1=2 idx2=3  nums1[0...1] nums2[0...2]
	// nums1[idx1-1] < nums2[idx2-1] nums1[idx1-1] <= nums1[idx1]...
	// nums1[idx-1] > nums2[idx2-1]  nums2[idx2-1] <= nums2[idx2]
	if nums1[idx1-1] < nums2[idx2-1] {
		return findKthInTwoSortedArray(nums1[idx1:], nums2, m-idx1, n, k-idx1)
	} else if nums1[idx1-1] > nums2[idx2-1] {
		return findKthInTwoSortedArray(nums1, nums2[idx2:], m, n-idx2, k-idx2)
	}
	return nums1[idx1-1]


}
