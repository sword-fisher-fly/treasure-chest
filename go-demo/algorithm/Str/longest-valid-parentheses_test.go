package Str

import "testing"

func TestLongestValidParentheses(t *testing.T) {
	testcases := []struct {
		s        string
		expected int
	}{
		{")(", 0},
		{")((()))(", 6},
		{"()(()", 2},
	}

	for _, tc := range testcases {
		res := LongestValidParentheses(tc.s)
		if res != tc.expected {
			t.Fatalf("Failed to find longest valid parenthese: %s, got %d, but want %d", tc.s, res, tc.expected)
		}
		res2 := LongestValidParenthesesII(tc.s)
		if res2 != tc.expected {
			t.Fatalf("Failed to find longest valid parentheseII: %s, got %d, but want %d", tc.s, res2, tc.expected)
		}

		res3 := LongestValidParenthesesIII(tc.s)
		if res3 != tc.expected {
			t.Fatalf("Failed to find longest valid parentheseIII: %s, got %d, but want %d", tc.s, res3, tc.expected)
		}
	}
}
