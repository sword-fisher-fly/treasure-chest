package Dynamic

import "testing"

func TestMaxSubArray(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected int
	}{
		{[]int{-2, 1, -3, 4, -1, 2, 1, -5, 4}, 6},
		{[]int{1}, 1},
		{[]int{-1, -3}, -1},
		{[]int{0}, 0},
	}
	for _, tc := range testcases {
		res := MaxSubArray(tc.arr)
		if res != tc.expected {
			t.Fatalf("Failed to calculate max sub-array: %v, got %d, but want %d", tc.arr, res, tc.expected)
		}

		res2 := MaxSubArrayII(tc.arr)
		if res2 != tc.expected {
			t.Fatalf("Failed to calculate max sub-arrayII: %v, got %d, but want %d", tc.arr, res2, tc.expected)
		}

		res3 := MaxSubArrayIII(tc.arr)
		if res3 != tc.expected {
			t.Fatalf("Failed to calculate max sub-arrayIII: %v, got %d, but want %d", tc.arr, res3, tc.expected)
		}
	}
}
