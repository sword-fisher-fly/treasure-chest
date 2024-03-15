package Dynamic

import "testing"

func TestLongestPalindrome(t *testing.T) {
	testcases := []struct {
		str      string
		expected string
	}{
		{
			"abac",
			"aba",
		},
		{
			"aaaaa",
			"aaaaa",
		},
		{
			"abcdedcbaffffff",
			"abcdedcba",
		},
	}

	for _, tc := range testcases {
		res := LongestPalindrome(tc.str)
		if res != tc.expected {
			t.Fatalf("Failed to find longest palindrome of %s, got %s, but want %s", tc.str, res, tc.expected)
		}

		res2 := LongestPalindromeII(tc.str)
		if res2 != tc.expected {
			t.Fatalf("Failed to find longest palindromeII of %s, got %s, but want %s",tc.str, res2, tc.expected)
		}
	}
}
