package Str

import "testing"

func TestCountAndSay(t *testing.T) {
	testscase := []struct {
		n        int
		expected string
	}{
		{1, "1"},
		{2, "11"},
		{3, "21"},
		{4, "1211"},
		{5, "111221"},
	}
	for _, tc := range testscase {
		res := CountAndSay(tc.n)
		//t.Logf("%d:%s", tc.n, res)
		if res != tc.expected {
			t.Fatalf("Failed to count and say: %d, got %s, but want %s", tc.n, res, tc.expected)
		}

		res2 := CountAndSayII(tc.n)
		if res2 != tc.expected {
			t.Fatalf("Failed to count and sayII: %d, got %s, but want %s", tc.n, res2, tc.expected)
		}

		res3 := CountAndSayIII(tc.n)
		if res3 != tc.expected {
			t.Fatalf("Failed to count and sayIII: %d, got %s, but want %s", tc.n, res3, tc.expected)
		}
	}
}
