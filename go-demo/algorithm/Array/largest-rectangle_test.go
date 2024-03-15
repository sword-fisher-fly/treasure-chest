package Array

import "testing"

func TestLargestRectangle(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected int
	}{
		{[]int{2, 1, 5, 6, 2, 3}, 10},
		{[]int{2, 4}, 4},
	}

	for _, tc := range testcases {
		res := LargestRectangle(tc.arr)
		if res != tc.expected {
			t.Fatalf("Failed to calculate largest rectangle, got %d, but want %d", res, tc.expected)
		}

		res2 := LargestRectangleII(tc.arr)
		if res2 != tc.expected {
			t.Fatalf("Failed to calculate largest rectangleII, got %d, but want %d", res2, tc.expected)
		}

		res3 := LargestRectangleIII(tc.arr)
		if res3 != tc.expected {
			t.Fatalf("Failed to calculate largest rectangleIII, got %d, but want %d", res3, tc.expected)
		}

		res4 := LargestRectangleIIII(tc.arr)
		if res4 != tc.expected {
			t.Fatalf("Failed to calculate largest rectangleIIII, got %d, but want %d", res4, tc.expected)
		}

		// res5 := LargestRectangleV(tc.arr)
		// if res5 != tc.expected {
		// 	t.Fatalf("Failed to calculate largest rectangleV, got %d, but want %d", res5, tc.expected)
		// }
	}
}
