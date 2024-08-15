package Tree

import "testing"

func TestGenerateBinarySearchTree(t *testing.T) {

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
		res := GenerateBinarySearchTree(tc.n)

		for _, v := range res {
			t.Logf("Binary search tree is %v", Serialize(v))
		}

		num := NumOfUniqueBST(tc.n)
		if num != tc.expected {
			t.Fatalf("Failed to calculate number of unique BST for %d, got %d, but want %d", tc.n, num, tc.expected)
		}
	}
}
