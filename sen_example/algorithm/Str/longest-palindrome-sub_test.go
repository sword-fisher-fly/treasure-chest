package Str

import "testing"

func TestLongestPanlindromeSubString(t *testing.T) {
	testcases := []struct {
		input    string
		expected string
	}{
		{"abc", "a"},
		{"", ""},
		{"1", "1"},
		{"aba", "aba"},
		{"abcdefgfehihj", "efgfe"},
		{"PATZJUJZTACCBCC", "ATZJUJZTA"},
		{"abcdefgfehihjabcdefedcba", "abcdefedcba"},
	}
	for _, tc := range testcases {
		_, res := LongestPalindromeSubString(tc.input)
		if res != tc.expected {
			t.Fatalf("Failed to find longest palindrome of %s, got %s, but want %s", tc.input, res, tc.expected)
		}
	}
}
