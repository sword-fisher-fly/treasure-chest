package Greedy

import "testing"

func TestJumpWithLeastStep(t *testing.T) {
	testcases := []struct {
		nums     []int
		expected int
	}{
		{[]int{1, 3, 1, 2, 0}, 2},
		{[]int{1, 2, 1, 0, 1}, 0},
		{[]int{1, 0}, 1},
	}

	for _, tc := range testcases {
		steps := jumpWithLeastStep(tc.nums)
		if steps != tc.expected {
			t.Fatalf("Failed to calculate the least step jumping from begin to end %v,got %d, but want %d", tc.nums, steps, tc.expected)
		}

		//stepsII := jumpWithLeastStepII(tc.nums)
		//if stepsII != tc.expected {
		//	t.Fatalf("Failed to calculate the least stepII jumping from begin to end %v,got %d, but want %d", tc.nums, stepsII, tc.expected)
		//}
	}
}
