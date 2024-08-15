package List

func MergeKLists(lists []*ListNode) *ListNode {
	if len(lists) == 0 {
		return nil
	}
	if len(lists) == 1 {
		return lists[0]
	}
	k := len(lists) / 2
	l1 := MergeKLists(lists[:k])
	l2 := MergeKLists(lists[k:])
	return mergeTwoList(l1, l2)
}

func mergeTwoList(l1, l2 *ListNode) *ListNode {
	if l1 == nil {
		return l2
	}
	if l2 == nil {
		return l1
	}
	if l1.Val < l2.Val {
		l1.Next = mergeTwoList(l1.Next, l2)
		return l1
	}
	l2.Next = mergeTwoList(l1, l2.Next)
	return l2
}

func MergeKListsII(lists []*ListNode) *ListNode {
	if len(lists) == 0 {
		return nil
	}
	if len(lists) == 1 {
		return lists[0]
	}
	l := lists[0]
	for i := 1; i < len(lists); i++ {
		l = mergeTwoList(l, lists[i])
	}
	return l
}
