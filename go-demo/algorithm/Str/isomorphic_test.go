package Str

import "testing"

func TestIsomorphic(t *testing.T) {
	testcases := []struct {
		s, t     string
		expected bool
	}{
		{"foo", "bar", false},
		{"good", "fuck", false},
		{"title", "paper", true},
		{"egg", "add", true},
		{"abdc", "abab", false},
	}

	for _, tc := range testcases {
		res := Isomorphic(tc.s, tc.t)
		if res != tc.expected {
			t.Fatalf("Failed to judge %s and %s, got %t, but want %t", tc.s, tc.t, res, tc.expected)
		}

		res2 := IsomorphicII(tc.s, tc.t)
		if res2 != tc.expected {
			t.Fatalf("Failed to judge %s and %s, got %t, but want %t", tc.s, tc.t, res2, tc.expected)
		}
	}
}
