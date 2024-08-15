package List

import "testing"

func TestIsPalindrome(t *testing.T) {

	testcases := []struct {
		input    []int
		expected bool
	}{
		{[]int{1, 2, 3, 2, 1}, true},
		{[]int{1, 2, 2, 1}, true},
		{[]int{1, 3, 4, 5, 5}, false},
		{[]int{1, 2, 3, 4}, false},
		{[]int{1, 2, 3, 4, 3, 2, 1}, true},
		{[]int{1, 2, 3, 3, 2, 1}, true},
		{[]int{1, 2, 2, 3, 2, 1}, false},
	}
	for _, tc := range testcases {
		res := IsPalindrome(ConstructListFromArray(tc.input))
		if res != tc.expected {
			t.Fatalf("failed to judge palindrome, input: %v, got %t, but want %t", tc.input, res, tc.expected)
		}
	}
}
