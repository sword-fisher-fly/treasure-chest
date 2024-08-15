package Classic

import "testing"

func TestNumOfUniqueBST(t *testing.T) {
	testcases := []struct{
		n int
		expected int
	}{
		{
			n: 3,
			expected: 5,
		},
	}

	for _, tc := range testcases {
		num := NumOfUniqueBST(tc.n)
		if num != tc.expected {
			t.Fatalf("Failed to calculate for %d, got %d, but want %d", tc.n, num, tc.expected)
		}
	}
}

func TestFindLongestSubAscendingSequenceLength(t *testing.T) {
	testcases := []struct{
		arr []int
		expected int
	}{
		{
			arr: []int{1},
			expected: 1,
		},
		{
			arr: []int{1,2},
			expected: 2,
		},
		{
			arr: []int{1,9,5,9,3},
			expected: 3,
		},
		{
			arr: []int{1,-3,2,4,5,7,8},
			expected: 6,
		},
		{
			arr: []int{1,-3,2,4,-5,7,8},
			expected: 5,
		},
		{
			arr: []int{1,-3,-2,4,-5,7,8},
			expected: 5,
		},
	}

	for _, tc := range testcases {
		res := FindLongestAscendingSubSequenceLength(tc.arr)

		if res != tc.expected {
			t.Fatalf("Failed to find longest ascending sub-sequence length in %v, got %d, but want %d", tc.arr, res, tc.expected)
		}
	}
}

func TestFindMaxSubArraySum(t *testing.T) {
	testcases := []struct{
		arr []int
		expected int
	}{
		{
			arr: []int{1,9,5,9,3},
			expected: 27,
		},
		{
			arr: []int{1,-3,2,4,5,7,8},
			expected: 26,
		},
		{
			arr: []int{1,-3,2,4,-5,7,8},
			expected: 16,
		},
		{
			arr: []int{1,-3,-2,4,-5,7,8},
			expected: 15,
		},
	}

	for _, tc := range testcases {
		res := FindMaxSubArraySum(tc.arr)
		if res != tc.expected {
			t.Fatalf("Failed to find max sub-array sum in %v, got %d, but want %d", tc.arr, res, tc.expected)
		}
	}
}

func TestDecodeWays(t *testing.T) {
	testcases := []struct{
		s string
		expected int
	}{
		{s: "12", expected: 2},
		{s: "226", expected: 3},
		{s: "205", expected: 1},
		{s: "2015", expected: 2},
	}

	for _, tc := range testcases {
		res := DecodeWays(tc.s)
		if res != tc.expected {
			t.Fatalf("Failed to calculate the decode ways of `%s`, got %d, but want %d", tc.s, res, tc.expected)
		}

		res2 := DecodeWaysII(tc.s)
		if res2 != tc.expected {
			t.Fatalf("Failed to calculate the decode waysII of `%s`, got %d, but want %d", tc.s, res2, tc.expected)
		}

		res3 := DecodeWaysIII(tc.s)
		if res3 != tc.expected {
			t.Fatalf("Failed to calculate the decode waysIII of `%s`, got %d, but want %d", tc.s, res3, tc.expected)
		}

		res4 := DecodeWaysIV(tc.s)
		if res2 != tc.expected {
			t.Fatalf("Failed to calculate the decode waysIV of `%s`, got %d, but want %d", tc.s, res4, tc.expected)
		}
	}
}
