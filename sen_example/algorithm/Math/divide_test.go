package Math

import (
	"math"
	"testing"
)

func TestDivide(t *testing.T) {
	testcases := []struct {
		dividend, divisor int32
		expected          int32
	}{
		{7, -2, -3},
		{7, 2, 3},
		{0, -1, 0},
		{math.MinInt32, -1, math.MaxInt32},
		{1000000, 2, 500000},
	}
	for _, tc := range testcases {
		res1 := Divide(tc.dividend, tc.divisor)
		if res1 != tc.expected {
			t.Fatalf("Failed to divide %d/%d, got %d, but want %d", tc.dividend, tc.divisor, res1, tc.expected)
		}

		res2 := DivideII(tc.dividend, tc.divisor)
		if res2 != tc.expected {
			t.Fatalf("Failed to divideII %d/%d, got %d, but want %d", tc.dividend, tc.divisor, res2, tc.expected)
		}

		res3 := DivideIII(tc.dividend, tc.divisor)
		if res3 != tc.expected {
			t.Fatalf("Failed to divideII %d/%d, got %d, but want %d", tc.dividend, tc.divisor, res3, tc.expected)
		}
	}
}
