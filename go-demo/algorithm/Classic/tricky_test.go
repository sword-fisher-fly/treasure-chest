package Classic

import (
	"reflect"
	"testing"
)

func TestConvertToNLines(t *testing.T) {
	testcases := []struct {
		s        string
		numRows  int
		expected string
	}{
		{
			s: "abc",
			numRows: 2,
			expected: "acb",
		},
		{
			s: "abc",
			numRows: 3,
			expected: "abc",
		},
		/*
		P A H N
  		APLSIIG
  		Y I R
		*/
		{
			s: "PAYPALISHIRING",
			numRows: 3,
			expected: "PAHNAPLSIIGYIR",
		},
	}

	for _, tc := range testcases {
		res1 := ConvertToNLines(tc.s, tc.numRows)
		if res1 != tc.expected {
			t.Fatalf("Failed to convert to %d lines, got %s, but want %s", tc.numRows, res1, tc.expected)
		}

		res2 := ConvertToNRowsInTrickyWay(tc.s, tc.numRows)

		if res2 != tc.expected {
			t.Fatalf("Failed to convert to %d lines in a tricky way, got %s, but want %s", tc.numRows, res2, tc.expected)
		}
	}
}

func TestFirstMissingPositive(t *testing.T) {
	testcases := []struct{
		nums []int
		expected int
	}{
		{
			nums: []int{1,2,0},
			expected: 3,
		},
		{
			nums: []int{3,4,-1,1},
			expected: 2,
		},
		{
			nums: []int{7,8,9,11,12},
			expected: 1,
		},
	}

	for _, tc := range testcases {
		res := FirstMissingPositive(tc.nums)

		if res != tc.expected {
			t.Fatalf("Failed to find first missing positive in %v, got %d, but want %d", tc.nums, res, tc.expected)
		}
	}
}

func TestMajorityElement(t *testing.T) {
	testcases := []struct{
		nums []int
		expected int
	}{
		{
			nums: []int{1,2,3,2,2,5,4,2,2,2},
			expected: 2,
		},
		{
			nums: []int{1,1,2,2,3,1,3,3,3,3,3},
			expected: 3,
		},
		{
			nums: []int{1,2,1,3,1},
			expected: 1,
		},
		{
			nums: []int{1},
			expected: 1,
		},
	}

	for _, tc := range testcases {
		res := MajorityNum(tc.nums)

		if res != tc.expected {
			t.Fatalf("Failed to find majority element in %v, got %d, but want %d", tc.nums, res, tc.expected)
		}
	}
}

func TestFindMajorityElementOneThird(t *testing.T) {
	testcases := []struct{
		nums []int
		expected []int
	}{
		{
			nums: []int{1,2,3,2,2,5,4,2,2,2},
			expected: []int{2},
		},
		{
			nums: []int{1,1,2,2,3,1,2,3,2,3,3},
			expected: []int{2,3},
		},
		{
			nums: []int{1,2,1,3,1},
			expected: []int{1},
		},
		{
			nums: []int{1},
			expected: []int{1},
		},
	}

	for _, tc := range testcases {
		res := MajorityElementExceedOneThird(tc.nums)

		if !reflect.DeepEqual(tc.expected, res) {
			t.Fatalf("Failed to find majority element in %v(%d) that has exceed one-third, got %v, but want %v", tc.nums, len(tc.nums), res, tc.expected)
		}
	}
}

func TestCountBits(t *testing.T) {
	testcases := []struct{
		n int
		expected int
	}{
		{
			n: 0,
			expected: 0,
		},
		{
			n: 1,
			expected: 1,
		},
		{
			n: 2,
			expected: 1,
		},
		{
			n: 3,
			expected: 2,
		},
		{
			n: 4,
			expected: 1,
		},
		{
			n: 5,
			expected: 2,
		},
		{
			n: 6,
			expected: 2,
		},
		{
			n: 7,
			expected: 3,
		},
		{
			n: 8,
			expected: 1,
		},
		{
			n: 9,
			expected: 2,
		},
		{
			n: 10,
			expected: 2,
		},
	}

	for _, tc := range testcases {
		res1 := CountBits(tc.n)

		if res1 != tc.expected {
			t.Fatalf("Failed to count bits of %d, got %d, but want %d", tc.n, res1, tc.expected)
		}

		res2 := CountBitsII(tc.n)

		if res2 != tc.expected {
			t.Fatalf("Failed to count bits(II) of %d,got %d, but want %d", tc.n, res2, tc.expected)
		}
	}
}
