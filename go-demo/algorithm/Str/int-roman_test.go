package Str

import "testing"

/*
intMap := map[int]string{
		1: "I",
		4: "IV",
		5: "V",
		9: "IX",
		10: "X",
		40: "XL",
		50: "L",
		90: "XC",
		100: "C",
		400: "CD",
		500: "D",
		900: "CM",
		1000: "M",
	}
*/
func TestIntToRoman(t *testing.T) {
	testcases := []struct {
		roman    int
		expected string
	}{
		{3999, "MMMCMXCIX"},
		{9, "IX"},
		{24, "XXIV"},
		{3, "III"},
		{4,"IV"},
	}

	for _, tc := range testcases {
		roman := IntToRoman(tc.roman)
		if roman != tc.expected {
			t.Fatalf("Failed to format int to roman: %d, got %s, but want %s", tc.roman, roman, tc.expected)
		}

		romanII := IntToRomanII(tc.roman)
		if romanII != tc.expected {
			t.Fatalf("Failed to format int to romanII: %d, got %s, but want %s", tc.roman, romanII, tc.expected)
		}

		romanIII := IntToRomanIII(tc.roman)
		if romanIII != tc.expected {
			t.Fatalf("Failed to format int to romanIII: %d, got %s, but want %s", tc.roman, romanIII, tc.expected)
		}
	}
}
