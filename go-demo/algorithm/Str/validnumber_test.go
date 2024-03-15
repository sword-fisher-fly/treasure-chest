package Str

import "testing"

func TestIsValidNumber(t *testing.T) {
	testcases := []struct {
		number   string
		expected bool
	}{
		{
			number:   "+0",
			expected: true,
		},
		{
			number:   "-0",
			expected: true,
		},
		{
			number:   "1.3",
			expected: true,
		},
		{
			number:   "00",
			expected: false,
		},
		{
			number:   " 100  ",
			expected: true,
		},
		{
			number:   "1.2e+0",
			expected: false,
		},
		{
			number:   "##$$",
			expected: false,
		},
		{
			number:   "",
			expected: false,
		},
		{
			number:   "1.2.3",
			expected: false,
		},
		{
			number:   "13.e",
			expected: false,
		},
		{
			number:   "333ee",
			expected: false,
		},
		{
			number:   "e12",
			expected: true,
		},
		{
			number:   "1e23e",
			expected: false,
		},
		{
			number:   "12 e-12",
			expected: false,
		},
		{
			number:   "1e-12",
			expected: true,
		},
		{
			number:   "3.3e12-",
			expected: false,
		},
		{
			number:   "3.3e12+",
			expected: false,
		},
		{
			number:   ".",
			expected: false,
		},
		{
			number:   ".3",
			expected: false,
		},
		{
			number:   "e",
			expected: false,
		},
		{
			number:   "ee",
			expected: false,
		},
		{
			number:   "1.",
			expected: false,
		},
		{
			number:   "   00.11",
			expected: false,
		},
	}
	for _, tc := range testcases {
		res := IsValidNumber(tc.number)
		if res != tc.expected {
			t.Fatalf("number: |%s|, got %t, but want %t", tc.number, res, tc.expected)
		}
		res2 := IsValidNumberII(tc.number)
		if res2 != tc.expected {
			t.Fatalf("II: number: |%s|, got %t, but want %t", tc.number, res2, tc.expected)

		}
	}
}
