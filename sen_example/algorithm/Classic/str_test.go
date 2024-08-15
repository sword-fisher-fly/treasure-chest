package Classic

import (
	"reflect"
	"testing"
)

func TestRestoreIPAddressII(t *testing.T) {
	testcases := []struct {
		s        string
		expected []string
	}{
		{
			s:        "25525511135",
			expected: []string{"255.255.11.135", "255.255.111.35"},
		},
		{
			s:        "2353453263426346",
			expected: nil,
		},
		{
			s: "024255123",
			expected: nil,
		},
	}

	for _, tc := range testcases {
		res := RestoreIPAddressII(tc.s)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to restore IP address from `%s`, got %v, but want %v", tc.s, res, tc.expected)
		}
	}
}

func TestLengthOfLongestSubString(t *testing.T) {
	testcases := []struct{
		s string
		expected int
	}{
		{
			s: "abcedfgabc",
			expected: 7,
		},
		{
			s: "abcabcbb",
			expected: 3,
		},
		{
			s: "bbbb",
			expected: 1,
		},
		{
			s: "pwwkew",
			expected: 3,
		},
	}

	for _, tc := range testcases {
		res := LengthOfLongestSubstring(tc.s)
		if res != tc.expected {
			t.Fatalf("Failed to calculate the length of the longest sub-string in `%s`, got %d, but want %d", tc.s, res, tc.expected)
		}
	}
}


func TestLongestPalindrome(t *testing.T) {
	testcases := []struct{
		s string
		expected string
	}{
		{
			s: "abccba",
			expected: "abccba",
		},
		{
			s: "abbcda",
			expected: "bb",
		},
		{
			s: "abcdefgabcd",
			expected: "a",
		},
		{
			s: "abccbbbabb",
			expected: "bbabb",
		},
	}

	for _, tc := range testcases {
		res := LongestPalindrome(tc.s)
		if res != tc.expected {
			t.Fatalf("Failed to find the longest panlindrome in `%s`, got `%s`, but want `%s`", tc.s, res, tc.expected)
		}

		res2 := LongestPalindromeII(tc.s)
		if res2 != tc.expected {
			t.Fatalf("Failed to find the longest panlindromeII in `%s`, got `%s`, but want `%s`", tc.s, res2, tc.expected)
		}

		res3 := LongestPalindromeIII(tc.s)
		if res3 != tc.expected {
			t.Fatalf("Failed to find the longest panlindromeIII in `%s`, got `%s`, but want `%s`", tc.s, res3, tc.expected)
		}

		res4 := LongestPalindromeIIII(tc.s)
		if res4 != tc.expected {
			t.Fatalf("Failed to find the longest panlindromeIIII in `%s`, got `%s`, but want `%s`", tc.s, res4, tc.expected)
		}
	}
}


func TestReplaceSpaceWithEscapeCharacter(t *testing.T) {
	testcases := []struct{
		s string
		expected string
	}{
		{
			s: "I love China",
			expected: "I%20love%20China",
		},
		{
			s: "IloveChina",
			expected: "IloveChina",
		},
	}

	for _, tc := range testcases {
		res := ReplaceSpaceWithEscapeCharacter(tc.s)

		if res != tc.expected {
			t.Fatalf("Failed to replace space with escape character in `%s`, got %s, but want %s", tc.s, res, tc.expected)
		}
	}
}
