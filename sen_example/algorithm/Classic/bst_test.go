package Classic

import "testing"

func TestIsValidBST(t *testing.T) {

	testcases := []struct {
		s        string
		expected bool
	}{
		{
			s: "5,1,4,null,null,3,6",
			expected: false,
		},
		{
			s: "2,1,3",
			expected: true,
		},
		{
			s: "1,2,3",
			expected: false,
		},
	}

	for _, tc := range testcases {
		tree := Deserialize(tc.s)

		t.Logf("Serialize: %s", Serialize(tree))
		res := IsValidBST(tree)
		if res != tc.expected {
			t.Fatalf("Failed to judge %s, got %t, but want %t", tc.s, res, tc.expected)
		}

		t.Logf("After serialize: %s", Serialize(tree))
		res2 := IsValidBSTII(tree)
		if res2 != tc.expected {
			t.Fatalf("Failed to judgeII %s whether it is a valid BST, got %t, but want %t", tc.s, res2, tc.expected)
		}

		res3 := IsValidBSTIII(tree)
		if res3 != tc.expected {
			t.Fatalf("Failed to judgeIII %s whether it is a valid BST, got %t, but want %t", tc.s, res3, tc.expected)
		}
	}
}

func TestSortedArrayToBST(t *testing.T) {
	testcases := []struct{
		nums []int
		expected string
	}{
		{nums:[]int{1,2,3,4,5,6,7,8}, expected: "4,2,6,1,3,5,7,null,null,null,null,null,null,null,8"},
		{nums:[]int{1,2,3}, expected: "2,1,3"},
	}
	for _, tc := range testcases {
		root := SortedArrayToBST(tc.nums)
		ret := Serialize(root)
		if tc.expected != ret {
			t.Fatalf("Failed to build BST from sorted array, got %s, but want %s", ret, tc.expected)
		}
		t.Logf("Tree serialize: %s", ret)

		root2 := SortedArrayToBSTII(tc.nums)
		ret2 := Serialize(root2)
		if tc.expected != ret2 {
			t.Fatalf("Failed to build BSTII from sorted array, got %s, but want %s", ret2, tc.expected)
		}
		t.Logf("Tree serializeII: %s", ret2)
	}
}
