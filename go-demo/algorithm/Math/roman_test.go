package Math

import "testing"


/*
字符          数值
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
*/
func TestRomonToInt(t *testing.T) {
	testscase := []struct {
		roman    string
		expected int
	}{
		{"LVIII",58},
		{"MCMXCIV",1994},
	}
	for _, tc := range testscase {
		res := RomonToInt(tc.roman)
		if res != tc.expected {
			t.Fatalf("Failed to roman to int, got %d, but want %d", res, tc.expected)
		}
	}
}
