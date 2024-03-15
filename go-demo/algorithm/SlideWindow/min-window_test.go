package SlideWindow

import "testing"

func TestMinWindow(t *testing.T) {
	testcases := []struct {
		s, t     string
		expected string
	}{
		{"aa", "a", "a"},
		{"ADOBECODEBANC", "ABC", "BANC"},
	}

	for _, tc := range testcases {
		res := MinWindow(tc.s, tc.t)
		if res != tc.expected {
			t.Fatalf("Failed to find min window for %s in %s, got %s, but want %s", tc.t, tc.s, res, tc.expected)
		}
		res2 := MinWindowII(tc.s, tc.t)
		if res2 != tc.expected {
			t.Fatalf("Failed to find min windowII for %s in %s, got %s, but want %s", tc.t, tc.s, res2, tc.expected)
		}

	}
}
