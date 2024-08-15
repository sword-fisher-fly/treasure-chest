package List

func SwapPairs(head *ListNode) *ListNode {
	if head == nil || head.Next == nil {
		return head
	}
	s := head.Next
	var behind *ListNode

	//1->2->3->4->nil
	//1) headNext:2 next:3 1->3 2->1 behind:1 head:3
	//2) headNext:4 1->4  next:nil  3->nil 4->3 behind:3
	for head.Next != nil {
		headNext := head.Next
		if behind != nil && behind.Next != nil {
			behind.Next = head.Next
		}
		var next *ListNode
		if head.Next.Next != nil {
			next = head.Next.Next
			head.Next = next
		} else {
			head.Next = nil
		}
		headNext.Next = head
		behind = head
		if head.Next != nil {
			head = next
		}
	}

	return s
}
