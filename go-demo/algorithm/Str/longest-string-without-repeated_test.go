package Str

import "testing"

func TestLengthOfLongestSubString(t *testing.T) {
	testcases := []struct {
		str    string
		ret    int
		substr string
	}{
		{
			str:    "",
			ret:    0,
			substr: "",
		},
		{
			str:    "1",
			ret:    1,
			substr: "1",
		},
		{
			str:    "abcabcbb",
			ret:    3,
			substr: "abc",
		},
		{
			str:    "bbbbb",
			ret:    1,
			substr: "b",
		},
		{
			str:    "aabababcaefgab",
			ret:    6,
			substr: "bcaefg",
		},
	}
	for _, tc := range testcases {
		res := LengthOfLongestSubString(tc.str)
		if res != tc.ret {
			t.Fatalf("length of longest sub-string %s, got %d, but want %d", tc.str, res, tc.ret)
		}
		res2 := LongestSubString(tc.str)
		if res2 != tc.substr {
			t.Fatalf("longest sub-string of %s, got %s, but want %s", tc.str, res2, tc.substr)
		}

		res3 := LengthOfLongestSubStringII(tc.str)
		if res3 != tc.ret {
			t.Fatalf("Length of longest sub-stringII: %s, got %d, but want %d", tc.str, res3, tc.ret)
		}
	}
}
