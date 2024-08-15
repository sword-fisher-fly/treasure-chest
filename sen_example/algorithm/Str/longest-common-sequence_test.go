package Str

import "testing"

func TestLongestCommonSequence(t *testing.T) {
	testcases := []struct {
		s1, s2   string
		expected int
	}{
		{"abc", "abcd", 3},
		{"acd", "ecgd", 2},
		{"", "abc", 0},
		{"abc", "", 0},
	}

	for _, tc := range testcases {
		res := LongestCommonSequence(tc.s1, tc.s2, len(tc.s1), len(tc.s2))
		if res != tc.expected {
			t.Fatalf("Failed to find the longest common sequence of [%s,%s], got %d, but want %d", tc.s1, tc.s2, res, tc.expected)
		}
	}
}
