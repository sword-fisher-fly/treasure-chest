package Math

import "testing"

func TestSqrt(t *testing.T) {

	testcases := []struct {
		x    int
		sqrt int
	}{
		{8, 2},
		{1, 1},
		{2, 1},
		{16, 4},
		{9, 3},
		{7, 2},
	}

	for _, tc := range testcases {
		sqrt := Sqrt(tc.x)
		if sqrt != tc.sqrt {
			t.Fatalf("Failed to get sqrt(%d), got %d, but want %d", tc.x, sqrt, tc.sqrt)
		}
		sqrt2 := SqrtII(tc.x)
		if sqrt2 != tc.sqrt {
			t.Fatalf("Failed to get sqrtII(%d), got %d, but want %d", tc.x, sqrt2, tc.sqrt)
		}
	}
}
