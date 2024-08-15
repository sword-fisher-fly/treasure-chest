package Dynamic

import "testing"

func TestUniquePath(t *testing.T) {
	testcases := []struct {
		m, n     int
		expected int
	}{
		{
			3, 2, 3,
		},
		{
			3,4,10,
		},
	}

	for _, tc := range testcases {
		res := UniquePath(tc.m, tc.n)
		if res != tc.expected {
			t.Fatalf("Failed to calculate the steps from the top-left to botton-right in the grid of (%d,%d), got %d, but want %d", tc.m, tc.n, res, tc.expected)
		}

		res2 := UniquePathII(tc.m, tc.n)
		if res2 != tc.expected {
			t.Fatalf("Failed to calculate UniquePathII in the grid of (%d, %d), got %d, but want %d", tc.m, tc.n, res2, tc.expected)
		}
	}
}
