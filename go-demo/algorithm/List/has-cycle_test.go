package List

import "testing"

func constructListFromArray(arr []int, cycleHead int, cycleTail int) *ListNode {
	list := make([]*ListNode, len(arr))
	for i := range arr {
		list[i] = NewListNode(arr[i])
	}
	for i := 0; i < len(arr)-1; i++ {
		list[i].Next = list[i+1]
	}
	if cycleHead == -1 {
		return list[0]
	}
	list[cycleTail].Next = list[cycleHead]
	return list[0]
}

func getNodeVal(n *ListNode) int {
	if n == nil {
		return -1
	}
	return n.Val
}
func TestDetectCycle(t *testing.T) {
	testcases := []struct {
		arr                  []int
		cycleHead, cycleTail int
		expected             int
	}{
		{[]int{3, 2, 0, -4}, 1, 3, 2},
		{[]int{1, 2}, 0, 1, 1},
		{[]int{1}, 0, 0, 1},
		{[]int{1}, -1, -1, -1},
	}

	for _, tc := range testcases {
		head := constructListFromArray(tc.arr, tc.cycleHead, tc.cycleTail)
		res := getNodeVal(DetectCycle(head))
		if res != tc.expected {
			t.Fatalf("Failed to get cycle head node: %v, got %v, but want %d", tc.arr, res, tc.expected)
		}

		head = constructListFromArray(tc.arr, tc.cycleHead, tc.cycleTail)
		res2 := getNodeVal(DetectCycleII(head))
		if res2 != tc.expected {
			t.Fatalf("Failed to get cycle head nodeII: %v, got %v, but want %d", tc.arr, res2, tc.expected)
		}

	}
}
