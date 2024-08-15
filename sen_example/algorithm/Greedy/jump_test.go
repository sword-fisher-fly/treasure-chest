package Greedy

import "testing"

func TestCanJump(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected bool
	}{
		{[]int{0}, true},
		{nil, true},
		{[]int{1, 2, 3}, true},
		{[]int{3, 0, 1, 4, 2, 3}, true},
		{[]int{3, 0, 1, 1, 0, 0}, false},
		{[]int{0, 1, 2, 3}, false},
	}

	for _, tc := range testcases {
		res1 := CanJump(tc.arr)
		res2 := CanJumpII(tc.arr)
		res3 := CanJumpIII(tc.arr)
		if res1 != tc.expected {
			t.Fatalf("CanJump: %v, got %t, but want %t", tc.arr, res1, tc.expected)
		}
		if res2 != tc.expected {
			t.Fatalf("CanJumpII: %v, got %t, but want %t", tc.arr, res2, tc.expected)

		}
		if res3 != tc.expected {
			t.Fatalf("CanJumpIII: %v, got %t, but want %t", tc.arr, res3, tc.expected)
		}
	}
}
