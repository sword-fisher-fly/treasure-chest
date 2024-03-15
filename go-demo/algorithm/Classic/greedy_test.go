package Classic

import (
	"reflect"
	"testing"
)

func TestGasStation(t *testing.T) {
	testcases := []struct{
		gas, costs []int
		expected int
	}{
		{
			gas:   []int{1,2,3,4,5},
			costs: []int{4,5,1,2,3},
			expected: 2,
		},
		{
			gas: []int{3,1,2,1},
			costs: []int{5,4,3,2},
			expected: -1,
		},
	}

	for _, tc := range testcases {
		res1 := GasStation(tc.gas, tc.costs) 
		if res1 != tc.expected {
			t.Fatalf("Failed to calculate gas-costs in `%v(gas):%v(cost)`, got start index at %d, but want %d", tc.gas, tc.costs, res1, tc.expected)
		}

		res2 := GasStation(tc.gas, tc.costs) 
		if res2 != tc.expected {
			t.Fatalf("Failed to calculate gas-costsII in `%v(gas):%v(cost)`, got start index at %d, but want %d", tc.gas, tc.costs, res2, tc.expected)
		}
	}
}

// 输入: "ababcbacadefegdehijhklij"
// 输出：[9,7,8] 划分结果为: "ababcbaca", "defegde", "hijhklij"
func TestPartionLabels(t *testing.T) {
	testcases := []struct{
		s string
		expected []int
	}{
		{
			s: "ababcbacadefegdehijhklij",
			expected: []int{9,7,8},
		},
		{
			s: "abc",
			expected: []int{1,1,1},
		},
	}

	for _, tc := range testcases {
		res := PartionLabels(tc.s)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to partions label for `%s`, got %v, but want %v", tc.s, res, tc.expected)
		}
	}
}
/*
	特例
	nums: [0] 是否可以
*/
func TestCanJump(t *testing.T) {
	testcases := []struct{
		nums []int
		expected bool
	}{
		{nums:[]int{2,3,1,1,4}, expected: true},
		{nums:[]int{3,2,1,0,4}, expected: false},
	}

	for _, tc := range testcases {
		res := CanJump(tc.nums)

		if res != tc.expected {
			t.Fatalf("Failed to judge `%v` can reach the end, got %t, but want %t", tc.nums, res, tc.expected)
		}

		res2 := CanJump(tc.nums)
		if res2 != tc.expected {
			t.Fatalf("Failed to judge（II） `%v` can reach the end, got %t, but want %t", tc.nums, res, tc.expected)
		}
	}
}

func TestJump(t *testing.T) {
	testcases := []struct{
		nums []int
		expected int
	}{
		{nums: []int{2,3,1,1,4}, expected: 2},
		{nums: []int{2,1,1,1,0}, expected: 3},
	}

	for _, tc := range testcases {
		res := Jump(tc.nums)

		if res != tc.expected {
			t.Fatalf("Failed to calculate min steps to reach the end of `%v`, got %d, but want %d", tc.nums, res, tc.expected)
		}
	}
}

func TestWiggleMaxLength(t *testing.T) {
	testcases := []struct{
		nums []int
		expected int
	}{
		{nums:[]int{1,7,4,9,2,5}, expected: 6},
		{nums:[]int{1,17,5,10,13,15,10,5,16,8}, expected: 7},
		{nums:[]int{1},expected: 1},
		{nums:[]int{1,2,3,4,5,6,7,8,9}, expected: 2},
	}

	for _, tc := range testcases {
		res := WiggleMaxLength(tc.nums)
		if res != tc.expected {
			t.Fatalf("Failed to calculate max wiggle sequence of `%v`, got the max length is %d, but want %d", tc.nums, res, tc.expected)
		}
	}
}

func TestLargestSumAfterKNegations(t *testing.T) {
	testcases := []struct{
		A []int
		K int
		expected int
	}{
		{A:[]int{3,-1,0,2}, K: 3, expected: 6},
		{A:[]int{4,2,3}, K:1, expected: 5},
		{A:[]int{5,3,5,-9,2,3}, K:2, expected: 23},
		{A:[]int{5,3,5,-9,2,3}, K:3, expected: 27},
	}

	for _, tc := range testcases {
		res := LargestSumAfterKNegations(tc.A, tc.K)
		if res != tc.expected {
			t.Fatalf("Failed to calculate largest sum after `%d` negations of the `%v`, got %d, but want %d", tc.K, tc.A, res, tc.expected)
		}

		res2 := LargestSumAfterKNegationsII(tc.A, tc.K)
		if res2 != tc.expected {
			t.Fatalf("Failed to calculate largest sumII after `%d` negations of the `%v`, got %d, but want %d", tc.K, tc.A, res2, tc.expected)
		}
	}
}

/*
Input: people=[[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]
Output: [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]
Input: people=[[6,0],[5,0],[4,0],[3,2],[2,2],[1,4]]
Output: [[4,0],[5,0],[2,2],[3,2],[1,4],[6,0]]
*/
func TestReconstructQueue(t *testing.T) {
	testcases := []struct{
		people [][2]int
		expected [][2]int
	}{
		{
			people:[][2]int{{7,0},{4,4},{7,1},{5,0},{6,1},{5,2}},
			expected: [][2]int{{5,0},{7,0},{5,2},{6,1},{4,4},{7,1}},
		},
		{
			people: [][2]int{{6,0},{5,0},{4,0},{3,2},{2,2},{1,4}},
			expected: [][2]int{{4,0},{5,0},{2,2},{3,2},{1,4},{6,0}},
		},
	}

	for _, tc := range testcases {
		res := ReconstructQueue(tc.people)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to reconstruct queue %v, got %v, but want %v", tc.people, res, tc.expected)
		}
	}
}

func TestFindMinArrawsShot(t *testing.T) {
	testcases := []struct{
		points [][2]int
		expected int
	}{
		{
			points: [][2]int{{10,16},{2,8},{1,6},{7,12}},
			expected: 2,
		},
		{
			points: [][2]int{{1,2},{3,4},{5,6},{7,8}},
			expected: 4,
		},
		{
			points: [][2]int{{1,2},{2,3},{3,4},{4,5}},
			expected: 2,
		},
		{
			points: [][2]int{{1,2}},
			expected: 1,
		},
	}

	for _, tc := range testcases {
		res := FindMinArrowsShot(tc.points)
		if res != tc.expected {
			t.Fatalf("Failed to find min arrows shot of `%v`, got %d, but want %d", tc.points, res, tc.expected)
		}
	}

}

func TestMaxSubArray(t *testing.T) {
	testcases := []struct{
		nums     []int
		expected int
	}{
		{nums: []int{-2,1,-3,4,-1,2,1,-5,4}, expected: 6},
	}

	for _, tc := range testcases {
		ret := MaxSubArray(tc.nums)
		if ret != tc.expected {
			t.Fatalf("Failed to find the max sum of the sub-array in %v, got %d, but want %d", tc.nums, ret, tc.expected)
		}
	}
}
