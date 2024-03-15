package Classic

import "testing"

func TestCandy(t *testing.T) {
	testcases := []struct {
		ratings  []int
		expected int
	}{
		{
			ratings:  []int{1, 0, 2},
			expected: 5,
		},
		{
			ratings:  []int{1, 2, 2},
			expected: 4,
		},
	}

	for _, tc := range testcases {
		res := Candy(tc.ratings)
		if res != tc.expected {
			t.Fatalf("Failed to calculate candy for `%v`, got %d, but want %d", tc.ratings, res, tc.expected)
		}
	}
}
