package Str

import (
	"math"
	"testing"
)

func TestMyAtoi(t *testing.T) {
	testcases := []struct {
		str      string
		expected int
	}{
		{"  -0012a42", -12},
		{"   -42", -42},
		{"4193 with words", 4193},
		{"words and 987", 0},
		{"  -232543525242", math.MinInt32},
		{" +34321534334", math.MaxInt32},
	}
	for _, tc := range testcases {
		res := MyAtoi(tc.str)
		if res != tc.expected {
			t.Fatalf("Failed to atoi |%s|, got %d, but want %d", tc.str, res, tc.expected)
		}
		res2 := MyAtoiII(tc.str)
		if res2 != tc.expected {
			t.Fatalf("Failed to atoiII |%s|, got %d, but want %d", tc.str, res2, tc.expected)
		}
	}
}
