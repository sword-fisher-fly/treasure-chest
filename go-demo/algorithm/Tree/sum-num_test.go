package Tree

import "testing"

/*
-1: represent the nil node

   [1,2,-1,3,4,-1,-1]
     1
    / \
    2
   / \
   3 4
    0 1 2   3  4 5  6
   [3,9,20,-1,-1,15,7]
     3
    / \
   9  20
      / \
     15  7   39+32015+3207
   [1,2,6,3,-1,-1,-1,4,-1,-1,-1,-1,-1,-1,-1,5]
         1
        / \
       2  6
      /
      3
     /
     4
    /
   5
*/
func TestSumNum(t *testing.T) {
	testcases := []struct {
		arr      []int
		expected int
	}{
		{[]int{1, 2, 3}, 25},
		{[]int{1, 2, -1, 3, 4, -1, -1}, 247},
		//{[]int{3, 9, 20, -1, -1, 15, 7}, 35261},
		{[]int{1, 2, 6, 3, -1, -1, -1, 4, -1, -1, -1, -1, -1, -1, -1, 5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1}, 12361},
	}

	for _, tc := range testcases {
		res := SumNum(ConstructTreeFromArray(tc.arr))
		if res != tc.expected {
			t.Fatalf("Failed to calculate sumNum of %v, got %d, but want %d", tc.arr, res, tc.expected)
		}
	}
}
