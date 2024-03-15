package math

import (
	libmath "math"
	"testing"
)

var (
	minAbs = 1e-2
)

func TestMyPow(t *testing.T) {
	for _, tc := range []struct {
		x float64
		n int32

		expectResult float64
	}{

		{x: 2.0, n: 13, expectResult: 8192.0},
		{x: 10.0, n: 10, expectResult: 1e10},
		{x: 10.0, n: 13, expectResult: 1e13},
	} {
		ret := myPow(tc.x, tc.n)
		if libmath.Abs(ret-tc.expectResult) > minAbs {
			t.Logf("libmath.Abs(ret-tc.expectResult)=%f", libmath.Abs(ret-tc.expectResult))
			t.Fatalf("failed to pow(%f, %d), expected %f, but got %f", tc.x, tc.n, tc.expectResult, ret)
		}
	}
}
