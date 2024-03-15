package Math

import (
	"fmt"
	"testing"
)

func TestPow(t *testing.T) {
	testcases := []struct{
		x  float64
		n   int
	}{
		{
			x: -2,
			n: 11,
		},
		{
			x: 1.2,
			n: 2,
		},
		{
			x: 4,
			n: -2,
		},
	}
	for _, tc := range testcases {
		fmt.Printf("pow(%f, %d)=%f\n", tc.x, tc.n, pow(tc.x, tc.n))
	}
}
