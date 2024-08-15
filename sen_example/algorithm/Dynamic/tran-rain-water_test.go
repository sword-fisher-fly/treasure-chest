package Dynamic

import "testing"

func TestTrap(t *testing.T) {
	testcases := []struct {
		height   []int
		expected int
	}{
		{[]int{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}, 6},
		{[]int{4, 2, 0, 3, 2, 5}, 9},
	}

	for _, tc := range testcases {
		res := Trap(tc.height)
		if res != tc.expected {
			t.Fatalf("Failed to trap rain water: %v, got %d, but want %d", tc.height, res, tc.expected)
		}

		res2 := TrapII(tc.height)
		if res2 != tc.expected {
			t.Fatalf("Failed to trap rain waterII: %v, got %d, but want %d", tc.height, res2, tc.expected)
		}

		res3 := TrapIII(tc.height)
		if res2 != tc.expected {
			t.Fatalf("Failed to trap rain waterIII: %v, got %d, but want %d", tc.height, res3, tc.expected)
		}

		res4 := TrapIIII(tc.height)
		if res4 != tc.expected {
			t.Fatalf("Failed to trap rain waterIIII: %v, got %d, but want %d", tc.height, res4, tc.expected)
		}
	}
}
