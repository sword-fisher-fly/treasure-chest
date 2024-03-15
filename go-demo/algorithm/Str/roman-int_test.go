package Str

import "testing"

func TestRomanToInt(t *testing.T) {
	testcases := []struct {
		roman    string
		expected int
	}{
		{"V", 5},
		{"III", 3},
		{"IV", 4},
		{"LVIII", 58},
		{"MD", 1500},
	}

	for _, tc := range testcases {
		res := RomanToInt(tc.roman)
		if res != tc.expected {
			t.Fatalf("Failed to convert roman to int: %s, got %d, but want %d", tc.roman, res, tc.expected)
		}

		res2 := RomanToIntII(tc.roman)
		if res2 != tc.expected {
			t.Fatalf("Failed to convert roman to intII: %s, got %d, but want %d", tc.roman, res2, tc.expected)
		}

		res3 := RomanToIntIII(tc.roman)
		if res3 != tc.expected {
			t.Fatalf("Failed to convert roman to intIII: %s, got %d, but want %d", tc.roman, res3, tc.expected)
		}
	}
}
