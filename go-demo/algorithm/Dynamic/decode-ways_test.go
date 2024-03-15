package Dynamic

import "testing"

func TestNDecodeWays(t *testing.T) {
	testcases := []struct {
		s        string
		expected int
	}{
		{"12", 2},
		{"102", 1},
		{"112", 3},  //1,1,2  11,2 1,12
		{"1122", 5}, // 1,1,2,2  11,2,2, 1,12,2 1,1,22 11,22
	}
	for _, tc := range testcases {
		res := DecodeWays(tc.s)
		if res != tc.expected {
			t.Fatalf("Failed to calculate decode ways of %s, got %d, but want %d", tc.s, res, tc.expected)
		}
	}
}
