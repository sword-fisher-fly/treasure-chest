package List

func ReverseKGroup(head *ListNode, k int) *ListNode {
	node := head
	for i :=0; i < k; i++ {
		if node == nil {
			return head
		}
		node  = node.Next
	}

	newHead := reverse(head, node)
	head.Next = ReverseKGroup(node,k)
	return newHead
}

// 1->2->3->4->nil k =3
// first: 1 last:4
//1) pre:4 tmp:2 1->4 pre:1, first:2
//2)       tmp:3 2->1 pre:2, first:3
//3)       tmp:4 3->2 pre:3, first:4
func reverse(first, last *ListNode) *ListNode {
	pre := last
	for first != last {
		tmp := first.Next
		first.Next = pre
		pre = first
		first = tmp
	}
	return pre
}
