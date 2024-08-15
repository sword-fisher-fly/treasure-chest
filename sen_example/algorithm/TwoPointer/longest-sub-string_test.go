package TwoPointer

import "testing"

func TestLengthOfLongestSubString(t *testing.T) {
	testcases := []struct {
		str      string
		expected int
	}{
		{
			"abcefgabc",
			6,
		},
		{
			"abcdabcdefg",
			7,
		},
		{
			"aaaa",
			1,
		},
		{
			"",
			0,
		},
		{
			"abcdcabefgh",
			8,
		},
		// {
		// 	"我爱中国",
		// 	4,
		// },
	}

	for _, tc := range testcases {
		res := LengthOfLongestSubString(tc.str)
		if res != tc.expected {
			t.Fatalf("Failed to calculate length of %s's longest sub-string, got %d, but want %d", tc.str, res, tc.expected)
		}

		res2 := LengthOfLongestSubStringII(tc.str)

		if res2 != tc.expected {
			t.Fatalf("Failed to calculate length of %s's longest sub-string, got %d, but want %d", tc.str, res2, tc.expected)
		}
	}
}
