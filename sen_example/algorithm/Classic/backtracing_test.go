package Classic

import (
	"reflect"
	"testing"
)

// 经典与模板接近
func TestCombine(t *testing.T) {
	testcases := []struct{
		n, k int
		expected [][]int
	}{
		{n: 3, k: 2, expected: [][]int{{1,2},{1,3},{2,3}}},
		{n: 4, k: 2, expected: [][]int{{1,2},{1,3},{1,4},{2,3},{2,4},{3,4}}},
	}

	for _, tc := range testcases {
		res := Combine(tc.n, tc.k)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to combine(%d,%d), got %v, but want %v", tc.n, tc.k, res, tc.expected)
		}
	}
}

func TestCombineSum(t *testing.T) {
	testcases := []struct{
		n, k int
		expected [][]int
	}{
		{n: 7, k: 3, expected: [][]int{{1,2,4}}},
		{n: 9, k: 3, expected: [][]int{{1,2,6},{1,3,5},{2,3,4}}},
	}

	for _, tc := range testcases {
		res := CombineSum(tc.n, tc.k)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to find combine sum of (%d, %d), got %v, but want %v", tc.n, tc.k, res, tc.expected)
		}
	}
}

func TestCombinationSum(t *testing.T) {
	testcases := []struct{
		nums []int
		target int
		expected [][]int
	}{
		{
			nums: []int{2,3,5},
			target: 8,
			expected: [][]int{{2,2,2,2},{2,3,3},{3,5}},
		},
		{
			nums: []int{2,3,6,7},
			target: 7,
			expected: [][]int{{2,2,3},{7}},
		},
	}

	for _, tc := range testcases {
		res := CombinationSum(tc.nums, tc.target)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to combination sum in %d to %d, got %v, but want %v", tc.nums, tc.target, res, tc.expected)
		}
	}
}

func TestCombinationCandicates(t *testing.T) {
	testcases := []struct{
		candidates []int
		targetSum int
		expected [][]int
	}{
		{candidates: []int{10,1,2,7,6,1,5}, targetSum: 8, expected: [][]int{{1,1,6},{1,2,5},{1,7},{2,6}}},
		{candidates: []int{2,5,2,1,2}, targetSum: 5, expected: [][]int{{1,2,2},{5}}},
	}

	for _, tc := range testcases {
		res := CombinationFromCandidates(tc.candidates, tc.targetSum)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to find combinations for targetSum %d from candidates `%v`, got %v, but want %v", tc.targetSum, tc.candidates, res, tc.expected)
		}
	}
}


func TestRestoreIPAddress(t *testing.T) {
	testcases := []struct{
		s string
		expected []string
	}{
		{
			s: "25525511135",
			expected: []string{"255.255.11.135", "255.255.111.35"},
		},
		{
			s: "2353453263426346",
			expected: nil,
		},
		{
			s: "02334233",
			expected: nil,
		},
		{
			s: "22001",
			expected: []string{"2.20.0.1", "22.0.0.1"},
		},
	}

	for _, tc := range testcases {
		res := RestoreIPAddressDFS(tc.s)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to restore IP address from `%s`, got %v, but want %v", tc.s, res, tc.expected)
		}

		res2 := RestoreIPAddressDFSII(tc.s)
		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to restore IP address II from `%s`, got %v, but want %v", tc.s, res2, tc.expected)
		}
	}
}
func TestLetterCombinations(t *testing.T) {
	testcases := []struct{
		digits string
		expected []string
	} {
		{
			digits: "23",
			expected: []string{"ad","ae","af","bd","be","bf","cd","ce","cf"},
		},
	}

	for _, tc := range testcases {
		res := LetterCombinations(tc.digits)

		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to get letter combinations of %s, got %v, but want %v", tc.digits, res, tc.expected)
		}

		res2 := LetterCombinationsII(tc.digits)

		if !reflect.DeepEqual(res2, tc.expected) {
			t.Fatalf("Failed to get letter combinationsIIs of %s, got %v, but want %v", tc.digits, res2, tc.expected)
		}

		res3 := LetterCombinationsIII(tc.digits)
		if !reflect.DeepEqual(tc.expected, res3) {
			t.Fatalf("Failed to get letter combinationsIII of %s, got %v, but want %v", tc.digits, res3, tc.expected)
		}

		res4 := LetterCombinationsIII(tc.digits)
		if !reflect.DeepEqual(tc.expected, res4) {
			t.Fatalf("Failed to get letter combinationsIIII of %s, got %v, but want %v", tc.digits, res4, tc.expected)
		}
	}
}

func TestGenerateParenthese(t *testing.T) {
	testcases := []struct{
		n int
		expected []string
	}{
		{
			n: 0,
			expected: []string{""},
		},
		{
			n: 1,
			expected: []string{"()"},
		},
		{
			n: 2,
			expected: []string{"(())", "()()"},
		},
		{
			n: 3,
			expected: []string{"((()))", "(()())", "(())()", "()(())", "()()()"},
		},
	}

	for _, tc := range testcases {
		res1 := GenerateParenthesis(tc.n)

		if !reflect.DeepEqual(res1, tc.expected) {
			t.Fatalf("Failed to generate parenthese for `%d`, got %v, but want %v", tc.n, res1, tc.expected)
		}

		res2 := GenerateParenthesisII(tc.n)
		t.Logf("Generate parenthesisII: %v", res2)
		// if !reflect.DeepEqual(res2, tc.expected) {
		// 	t.Fatalf("Failed to generate parentheseII for `%d`, got %v, but want %v", tc.n, res2, tc.expected)
		// }
	}
}


