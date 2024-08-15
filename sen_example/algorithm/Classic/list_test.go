package Classic

import "testing"

func TestBuildListFromArray(t *testing.T) {
	testcases := []struct{
		arr []int
		expected string
	}{
		{
			arr: []int{1,2,3,4,5},
			expected: "1->2->3->4->5",
		},
		{
			arr: nil,
			expected: "<nil>",
		},
		{
			arr: []int{},
			expected: "<nil>",
		},
		{
			arr: []int{3,2,1,4,6,78,9},
			expected: "3->2->1->4->6->78->9",
		},
		{
			arr: []int{1},
			expected: "1",
		},
	}

	for _, tc := range testcases {
		res := BuildListFromArray(tc.arr)
		t.Logf("res: %s", res)
		if res.String() != tc.expected {
			t.Fatalf("Failed to build list from array, array: %v, got %s, but want %s", tc.arr, res, tc.expected)
		}
	}
}

func TestReverseList(t *testing.T) {
	testcases := []struct{
		arr []int
		expected string
	}{
		{
			arr: []int{1,2,3,4,5},
			expected: "5->4->3->2->1",
		},
		{
			arr: nil,
			expected: "<nil>",
		},
		{
			arr: []int{},
			expected: "<nil>",
		},
		{
			arr: []int{3,2,1,4,6,78,9},
			expected: "9->78->6->4->1->2->3",
		},
		{
			arr: []int{1},
			expected: "1",
		},
	}

	for _, tc := range testcases {
		head1 := BuildListFromArray(tc.arr)
		res1 := ReverseListByIterator(head1)
		if res1.String() != tc.expected {
			t.Fatalf("Failed to reverse list by iterator, got %s, but want %s", res1, tc.expected)
		}

		head2 := BuildListFromArray(tc.arr)
		res2 := ReverseListByRecursive(head2)
		if res2.String() != tc.expected {
			t.Fatalf("Failed to reverse list by recursive, got %s, but want %s", res2, tc.expected)
		}


		head3 := BuildListFromArray(tc.arr)
		res3 := ReverseListByRecursiveII(head3)
		if res3.String() != tc.expected {
			t.Fatalf("Failed to reverse list by recursiveII, got %s, but want %s", res3, tc.expected)
		}
	}
}

func TestReverseListInPairs(t *testing.T) {
	testcases := []struct{
		arr []int
		expected string
	}{
		{
			arr: []int{1,2,3,4,5},
			expected: "2->1->4->3->5",
		},
		{
			arr: nil,
			expected: "<nil>",
		},
		{
			arr: []int{},
			expected: "<nil>",
		},
		{
			arr: []int{3,2,1,4,6,78,9},
			expected: "2->3->4->1->78->6->9",
		},
		{
			arr: []int{1},
			expected: "1",
		},
	}

	for _, tc := range testcases {
		head1 := BuildListFromArray(tc.arr)
		res1 := ReverseListInPairs(head1)
		if res1.String() != tc.expected {
			t.Fatalf("Failed to swap list %v in pairs, got %s, but want %s", tc.arr, res1, tc.expected)
		}

		head2 := BuildListFromArray(tc.arr)
		res2 := ReverseListInPairsByRecursive(head2)
		if res2.String() != tc.expected {
			t.Fatalf("Failed to swap list %v in pairs, got %s, but want %s", tc.arr, res2, tc.expected)
		}
	}
}

func TestReverseListInKGroup(t *testing.T) {
	testcases := []struct{
		arr []int
		k int
		expected string
	}{
		{
			arr: []int{1,2,3,4,5},
			k:2,
			expected: "2->1->4->3->5",
		},
		{
			arr: nil,
			k: 2,
			expected: "<nil>",
		},
		{
			arr: []int{},
			k: 2,
			expected: "<nil>",
		},
		{
			arr: []int{3,2,1,4,6,78,9},
			k: 2,
			expected: "2->3->4->1->78->6->9",
		},
		{
			arr: []int{1},
			k: 3,
			expected: "1",
		},
		{
			arr: []int{1,2,3,4,5},
			k:2,
			expected: "2->1->4->3->5",
		},
		{
			arr: []int{3,2,1,4,6,78,9},
			k: 2,
			expected: "2->3->4->1->78->6->9",
		},
	}

	for _, tc := range testcases {
		head1 := BuildListFromArray(tc.arr)
		res1 := ReverseListInKGroup(head1, tc.k)
		if res1.String() != tc.expected {
			t.Fatalf("Failed to reverse list %v in `%d` group, got %s, but want %s", tc.arr, tc.k, res1, tc.expected)
		}

		head2 := BuildListFromArray(tc.arr)
		res2 := ReverseListInKGroupByRecursive(head2, tc.k)
		if res2.String() != tc.expected {
			t.Fatalf("Failed to reverse list %v in `%d` group in recursive way, got %s, but want %s", tc.arr, tc.k, res2, tc.expected)
		}

	}

}
func TestReverseListBetweenMN(t *testing.T) {
	testcases := []struct{
		arr []int
		m,n int
		expected string
	}{
		{
			arr: []int{1,2,3,4,5},
			m: 2,
			n: 4,
			expected: "1->4->3->2->5",
		},
		{
			arr: []int{3,2,1,4,6,78,9},
			m: 3,
			n: 5,
			expected: "3->2->6->4->1->78->9",
		},
	}

	for _, tc := range testcases {
		head := BuildListFromArray(tc.arr)
		res := ReverseListBetweenMN(head, tc.m, tc.n)

		if res.String() != tc.expected {
			t.Fatalf("Failed to reverse list %s from %d to %d, got %s, but want %s", head, tc.m, tc.n, res, tc.expected)
		}

		head2 := BuildListFromArray(tc.arr)
		res2 := ReverseListBetweenMNII(head2, tc.m, tc.n)
		if res2.String() != tc.expected {
			t.Fatalf("Failed to reverse list(II) %s from %d to %d, got %s, but want %s", head2, tc.m, tc.n, res2, tc.expected)
		}

		head3 := BuildListFromArray(tc.arr)
		res3 := ReverseListBetweenMNIII(head3, tc.m, tc.n)
		if res3.String() != tc.expected {
			t.Fatalf("Failed to reverse list(III) %s from %d to %d, got %s, but want %s", head3, tc.m, tc.n, res3, tc.expected)
		}
	}
}
