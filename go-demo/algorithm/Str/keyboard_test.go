package Str

import (
	"reflect"
	"testing"
)

/*
{" ", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"}
*/
func TestLetterCombination(t *testing.T) {
	testcases := []struct {
		digits   string
		expected []string
	}{
		{
			digits:   "23", //ghi
			expected: []string{"ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"},
		},
		{
			digits:   "02",
			expected: []string{" a", " b", " c"},
		},
		{
			digits:   "",
			expected: nil,
		},
		{
			digits: "234",
			//expected: []string{"ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"},
			expected: []string{
				"adg", "adh", "adi", "aeg", "aeh", "aei", "afg", "afh", "afi",
				"bdg", "bdh", "bdi", "beg", "beh", "bei", "bfg", "bfh", "bfi",
				"cdg", "cdh", "cdi", "ceg", "ceh", "cei", "cfg", "cfh", "cfi",
			},
		},
	}
	for _, tc := range testcases {
		res := LetterCombination(tc.digits)
		if !reflect.DeepEqual(tc.expected, res) {
			t.Fatalf("Failed to generate letter combination, got %v, but want %v", res, tc.expected)
		}
		res2 := LetterCombinationII(tc.digits)
		if !reflect.DeepEqual(tc.expected, res2) {
			t.Fatalf("II: Failed to generate letter combination, got %v, but want %v", res2, tc.expected)
		}
	}
}
