package DFS

import "testing"

func TestGenerateParenthesis(t *testing.T) {
	testcases := []struct {
		n int
	}{
		{2},
		{3},
		{5},
	}

	for _, tc := range testcases {
		t.Logf("Generate parenthesis for %d, got %v", tc.n, GenerateParenthesis(tc.n))

		t.Logf("Generate parenthesisII for %d, got %v", tc.n, GenerateParenthesisII(tc.n))

		t.Logf("GenerateparenthesisIII for %d, got %v", tc.n, GenerateParenthesisIII(tc.n))
	}
}
