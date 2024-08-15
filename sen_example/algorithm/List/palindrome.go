package List

func IsPalindrome(head *ListNode) bool {
	if head == nil || head.Next == nil {
		return true
	}
	slow, fast := head, head
	for fast.Next != nil && fast.Next.Next != nil {
		slow = slow.Next
		fast = fast.Next.Next
	}
	//1 -> 2 -> 3 -> 4 -> 5
	// slow: 2 fast:3 pre:2 slow:3 fast:5
	//1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7
	// slow: 4 fast: 7
	//1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 ->8
	// slow: 4 fast:7
	//1 -> 2 -> 3 -> 4
	// slow: 2, fast:3
	fast = slow.Next
	slow.Next = nil
	fast = Reverse(fast)

	for fast != nil {
		if head.Val != fast.Val {
			return false
		}
		head = head.Next
		fast = fast.Next
	}

	return true
}
