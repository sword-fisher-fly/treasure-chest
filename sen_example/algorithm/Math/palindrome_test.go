package Math

import "testing"

func TestIsPalindrome(t *testing.T) {
	testcases := []struct {
		x        int32
		expected bool
	}{
		{1221, true},
		{-1221, false},
		{1, true},
		{131, true},
		{12, false},
	}
	for _, tc := range testcases {
		res := IsPalindrome(tc.x)
		if res != tc.expected {
			t.Fatalf("Failed to judge num %d whether it is a palindrome, got %t, but want %t", tc.x, res, tc.expected)
		}

		res2 := IsPalindromeII(tc.x)
		if res2 != tc.expected {
			t.Fatalf("Failed to judge num %d whether it is a palindrome, got %t, but want %t", tc.x, res2, tc.expected)
		}
	}
}
