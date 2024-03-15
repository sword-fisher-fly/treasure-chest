package Str

import "testing"

func TestIsValid(t *testing.T) {
	testcases := []struct {
		s        string
		expected bool
	}{
		{"[}", false},
		{"()[]{}", true},
		{"(())[}", false},
		{"[]{}()())", false},
		{"(((({{{{]]]]]]", false},
	}

	for _, tc := range testcases {
		res := IsValid(tc.s)
		if res != tc.expected {
			t.Fatalf("Failed to judge if the %s is valid or not, got %t, but want %t", tc.s, res, tc.expected)
		}

		res2 := IsValidII(tc.s)
		if res2 != tc.expected {
			t.Fatalf("Failed to judge if the %s is validII or not, got %t, but want %t", tc.s, res2, tc.expected)
		}

		res3 := IsValidIII(tc.s)
		if res3 != tc.expected {
			t.Fatalf("Failed to judge if the %s is validIII or not, got %t, but want %t", tc.s, res3, tc.expected)
		}
	}
}
