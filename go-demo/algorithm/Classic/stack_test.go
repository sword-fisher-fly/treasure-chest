package Classic

import "testing"

func TestDeleteDuplicateLetterAdjacent(t *testing.T) {
	testcases := []struct {
		s        string
		expected string
	}{
		{
			s:        "abbaca",
			expected: "ca",
		},
		{
			s: "abcd",
			expected: "abcd",	
		},
		{
			s: "abbcddcefg",
			expected: "aefg",
		},
	}

	for _, tc := range testcases {
		res := DeleteDuplicateLetterAdjacent(tc.s)
		if res != tc.expected {
			t.Fatalf("Failed to delete duplicate letter adjacent in `%s`, got %s, but want %s", tc.s, res, tc.expected)
		}
	}
}

// Input: ["2", "1", "+", "3", "*"]    Output: 9  ((2+1)*3)=9
// Input: ["4", "13", "5", "/", "+"]   Output: 6  (4+(13/5))=6
// Input: ["10", "6", "9", "3", "+", "-11", " * ", "/", " * ", "17", "+", "5", "+"] Output: 22

func TestEvalRPN(t *testing.T) {
	testcases := []struct{
		tokens []string
		expected int
	}{
		{
			tokens: []string{"2", "1", "+", "3", "*"},
			expected: 9,
		},
		{
			tokens: []string{"4", "13", "5", "/", "+"},
			expected: 6,
		},
		{
			tokens: []string{"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"},
			expected: 22,
		},
	}

	for _, tc := range testcases {
		res := EvalRPN(tc.tokens) 
		if res != tc.expected {
			t.Fatalf("Failed to RPN tokens: %v, got %d, but want %d", tc.tokens, res, tc.expected)
		}
	}
}

func TestIsValidBracket(t *testing.T) {
	testcases := []struct{
		s string
		expected bool
	}{
		{"()()()", true},
		{"[][][()]", true},
		{"{}{[]}(", false},
		{"(((())))[]{}", true},
		{"[]{()[](({}))}", true},
	}

	for _, tc := range testcases {
		res := IsValidBracket(tc.s)
		if res != tc.expected {
			t.Fatalf("Failed to check `%s` whether it is valid or not, got %t, but want %t", tc.s, res, tc.expected)
		}
	}
} 
