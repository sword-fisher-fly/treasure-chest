package List

//https://leetcode-cn.com/problems/remove-nth-node-from-end-of-list/solution/shan-chu-lian-biao-de-dao-shu-di-nge-jie-dian-b-61/

func RemoveNthFromEnd(head *ListNode, n int) *ListNode {
	if head == nil {
		return nil
	}
	var pre, cur *ListNode
	tmpHead := head
	count := 0
	for head != nil {
		count++
		head = head.Next
	}

	cur = tmpHead
	for i := 0; i < count-n; i++ {
		pre = cur
		cur = cur.Next
	}
	if cur != nil && cur != tmpHead {
		pre.Next = cur.Next
	}
	if cur == tmpHead {
		return tmpHead.Next
	}
	return tmpHead
}

func RemoveNthFromEndII(head *ListNode, n int) *ListNode {
	dummyHead := &ListNode{-1, head}
	stack := []*ListNode{}
	cur := dummyHead.Next
	for cur != nil {
		stack = append(stack, cur)
		cur = cur.Next
	}

	for i := 0; i < n; i++ {
		stack = stack[:len(stack)-1]
	}
	if len(stack) == 0 {
		return nil
	}
	pre := stack[len(stack)-1]
	pre.Next = pre.Next.Next

	return dummyHead.Next
}

func RemoveNthFromEndIII(head *ListNode, n int) *ListNode {
	dummyHead := &ListNode{-1, head}
	first := head
	second := dummyHead
	for i := 0; i < n; i++ {
		first = first.Next
	}
	for first != nil {
		first = first.Next
		second = second.Next
	}
	second.Next = second.Next.Next

	return dummyHead.Next
}
