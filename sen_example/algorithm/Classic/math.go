package Classic

import (
	"math"
)

/*
  N 个孩子站成一条线，老师根据每个孩子表现，预先给他们评分
 1) 每个孩子至少分配到一个糖果
 2）相邻孩子中，评分高的孩子必须获得更多糖果
问题: 老师至少需要准备多少糖果？

Input: [1,0,2]  Output: 5
Input: [1,2,2]  Output: 4
*/
func Candy(ratings []int) int {
	ret := make([]int, len(ratings))

	for i := range ret {
		ret[i] = 1
	}
	for i := 1; i < len(ratings); i++ {
		if ratings[i]>ratings[i-1] {    // 后 > 前
			ret[i] = ret[i-1]+1
		}
	}

	for i := len(ratings)-2; i >= 0; i-- {
		if ratings[i] > ratings[i+1] { // 前 > 后
			ret[i] = max(ret[i], ret[i+1]+1)
		}
	}
	var sum int
	for i := range ret {
		sum += ret[i]
	}
	return sum
}

//https://leetcode-cn.com/problems/gas-station/
// 一辆邮箱容量无限的汽车，从第i个加油站开往第i+1个加油站需要消耗汽油cost[i], 加油量为gas[i]
// 从某一个加油站出发，开始邮箱为空，如可绕环路一周，则返回出发时加油站的编号，否则返回-1

// Input: gas [1,2,3,4,5] cost [3,4,5,1,2] Output: 3
// Input: gas [2,3,4] cost [3,4,3]   Output: -1
func GasStation(gas, costs []int) int {
	curSum, minVal := 0, math.MaxInt

	for i := range gas {
		curSum += gas[i] - costs[i]
		if curSum < minVal {
			minVal = curSum
		}
	}
	if curSum < 0 {
		return -1
	}
	if minVal >= 0 {
		return 0
	}

	for i := len(gas)-1; i >=0; i-- {
		minVal += gas[i]-costs[i]
		if minVal >= 0 {
			return i
		}
	}
	return -1
}

