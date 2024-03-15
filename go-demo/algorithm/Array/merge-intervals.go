package Array

import (
	"fmt"
	"sort"
)

//https://leetcode-cn.com/problems/merge-intervals/submissions/
type point [][]int

func (p point) Len() int {
	return len(p)
}

func (p point) Less(i, j int) bool {
	// fmt.Printf("Before: p[%d]=%v, p[%d]= %v\n", i, p[i], j, p[j])

	// fmt.Printf("p[%d][0], p[%d][0]=%d, %d\n", i, j, p[i][0], p[j][0])
	if p[i][0] < p[j][0] {
		//fmt.Printf("=====%d < %d\n", p[i][0], p[j][0])
		return true
	}
	//fmt.Printf("p[%d]=%v, p[%d]= %v\n", i, p[i], j, p[j])
	return p[i][0] == p[j][0] && p[i][1] < p[j][1]
}

func (p point) Swap(i, j int) {
	p[i], p[j] = p[j], p[i]
}

func MergeIntervals(intervals [][]int) [][]int {
	if len(intervals) < 2 {
		return intervals
	}
	// sort.Slice(intervals, func(i, j int) bool {
	// 	if intervals[i][0] < intervals[j][0] {
	// 		return true
	// 	}
	// 	return intervals[i][0] == intervals[j][0] && intervals[i][1] < intervals[j][1]
	// })
	sort.Sort(point(intervals))
	fmt.Printf("res: %v\n", intervals)
	res := [][]int{}
	n := len(intervals)
	preStart, preEnd := intervals[0][0], intervals[0][1]
	// [1,2] [3,4]
	for i := 1; i < n; i++ {
		if preEnd < intervals[i][0] {
			res = append(res, []int{preStart, preEnd})
			preEnd = intervals[i][1]
			preStart = intervals[i][0]
		} else {
			if preEnd < intervals[i][1] {
				preEnd = intervals[i][1]
			} else {
				continue
			}
		}
	}
	if preEnd == intervals[n-1][1] {
		res = append(res, []int{preStart, intervals[n-1][1]})
	}
	if preEnd > intervals[n-1][1] {
		res = append(res, []int{preStart, preEnd})
	}
	return res
}
