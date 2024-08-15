package Math

import (
	"math"
	"reflect"
	"testing"
)

func TestReverseNumber(t *testing.T) {
	testcases := []struct {
		orig     int32
		expected int32
	}{
		{23233, 33232},
		{-13242, -24231},
		{0, 0},
		{2147483618, 0},
		{2147483619, 0},
		{2147483610, 163847412},
		{-2147483647,0},
		{-214748364, -463847412},
	}
	t.Logf("Max: %d, Min: %d", math.MaxInt32, math.MinInt32)

	t.Logf("-99%%10 = %d",(-99)%10)
	for _, tc := range testcases {
		res1 := ReverseNumber(tc.orig)
		res2 := ReverseNumberII(tc.orig)
		res3 := ReverseNumberIII(tc.orig)
		if !reflect.DeepEqual(res1, tc.expected) {
			t.Fatalf("Failed to reverse number: %d, got %d, but want %d", tc.orig, res1, tc.expected)
		}

		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to reverseII number: %d, got %d, but want %d", tc.orig, res2, tc.expected)
		}
		if res3 != tc.expected {
			t.Fatalf("Failed to reverseIII number: %d, got %d, but want %d", tc.orig, res3, tc.expected)
		}
	}
}
