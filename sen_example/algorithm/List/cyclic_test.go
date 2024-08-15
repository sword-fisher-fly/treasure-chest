package List

import "testing"

func buildCyclicList() *ListNode {
	node1 := NewListNode(1)
	node2 := NewListNode(2)
	node3 := NewListNode(3)
	node4 := NewListNode(4)
	node5 := NewListNode(5)
	node6 := NewListNode(6)
	node7 := NewListNode(7)
	node8 := NewListNode(8)
	node9 := NewListNode(9)
	node1.Next = node2
	node2.Next = node3
	node3.Next = node4
	node4.Next = node5
	node5.Next = node6
	node6.Next = node5
	node7.Next = node8
	node8.Next = node9
	node9.Next = node5
	return node1
}

func TestCyclic(t *testing.T) {
	testcases := []struct {
		list     *ListNode
		expected bool
	}{
		{ConstructListFromArray([]int{1, 3, 4, 5}), false},
		{buildCyclicList(), true},
	}
	for _, tc := range testcases {
		res := Cyclic(tc.list)
		if res != tc.expected {
			t.Fatalf("Failed to judge cyclic list, got %t, but want %t", res, tc.expected)
		}
	}
}
