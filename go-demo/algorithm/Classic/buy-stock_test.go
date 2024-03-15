package Classic

import (
	"testing"
)

func TestMaxProfit(t *testing.T) {
	testcases := []struct{
		arr []int
		expected int
	}{
		{
			arr: []int{1,2,3,4,5},
			expected: 4,
		},
		{
			arr: []int{3,1,4,2,6},
			expected: 7,
		},
		{
			arr: []int{3,1,4,4,6},
			expected: 5,
		},
		{
			arr: []int{2,3,5,8,2,9},
			expected: 13,
		},
	}

	for _, tc := range testcases {
		res := MaxProfit(tc.arr)
		if res != tc.expected {
			t.Fatalf("Failed to buy stock in %v for the max profit, got %d, but want %d", tc.arr, res, tc.expected)
		}
	}
}

func TestMaxProfitOnlyOnce(t *testing.T) {
	testcases := []struct{
		arr []int
		expected int
	}{
		{
			arr: []int{1,2,3,4,5},
			expected: 4,
		},
		{
			arr: []int{3,1,4,2,6},
			expected: 5,
		},
		{
			arr: []int{3,1,4,4,6},
			expected: 5,
		},
		{
			arr: []int{2,3,5,8,2,9},
			expected: 7,
		},
	}

	for _, tc := range testcases {
		res := MaxProfitOnlyOnce(tc.arr)

		if res != tc.expected {
			t.Fatalf("Failed to calculate max profit in %v by buy-sell only once, got %d, but want %d", tc.arr, res, tc.expected)
		}
	}
} 


func TestMaxProfitAtMostTwo(t *testing.T) {
	testcases := []struct{
		prices []int
		expected int
	}{
		{
			prices: []int{1,5,2,6},
			expected: 8,
		},
		{
			prices: []int{3,3,5,0,0,3,1,4},
			expected: 6,
		},
	}

	for _, tc := range testcases {
		res := MaxProfitAtMostTwo(tc.prices)

		if res != tc.expected {
			t.Fatalf("Failed to calculate max profit in `%v`, got %d, but want %d", tc.prices, res, tc.expected)
		}
	}
}
