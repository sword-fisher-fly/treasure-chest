package Str

import "testing"

func TestStrStr(t *testing.T) {
	testcases := []struct {
		haystack string
		needle   string
		expected int
	}{
		{
			haystack: "hello",
			needle:   "ll",
			expected: 2,
		},
		{
			haystack: "aaaa",
			needle:   "bba",
			expected: -1,
		},
		{
			haystack: "sss",
			needle:   "",
			expected: 0,
		},
	}
	for _, tc := range testcases {
		res := StrStr(tc.haystack, tc.needle)
		res2 := StrStrII(tc.haystack, tc.needle)
		if res != res2 || res != tc.expected {
			t.Fatalf("res: %d, res2: %d, want: %d", res, res2, tc.expected)
		}
	}
}
