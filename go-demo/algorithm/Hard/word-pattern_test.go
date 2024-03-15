package Hard

import "testing"

func TestIsMatch(t *testing.T) {
	testcases := []struct {
		s, p     string
		expected bool
	}{
		{
			s:        "aa",
			p:        "a*",
			expected: true,
		},
		{
			s:        "aa",
			p:        "a",
			expected: false,
		},
		{
			s:        "ab",
			p:        ".*",
			expected: true,
		},
		{
			s:        "aab",
			p:        "c*a*b",
			expected: true,
		},
		{
			s:        "mississippi",
			p:        "mis*is*p*.",
			expected: false,
		},
	}

	for _, tc := range testcases {
		res1 := IsMatchByrecursive(tc.s, tc.p)
		if res1 != tc.expected {
			t.Fatalf("Failed to match `%s` with `%s`, got %t, but want %t", tc.s, tc.p, res1, tc.expected)
		}

		res2 := IsMatchByDynamic(tc.s, tc.p)
		if res2 != tc.expected {
			t.Fatalf("Failed to match `%s` with `%s`, got %t, but want %t", tc.s, tc.p, res2, tc.expected)
		}
	}
}
