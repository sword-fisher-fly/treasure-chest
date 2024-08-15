package List

func AddTwoSum(l1 *ListNode, l2 *ListNode) *ListNode {
	carry := 0
	dummyHead := &ListNode{-1, nil}
	head := dummyHead
	for l1 != nil && l2 != nil {
		c := (l1.Val+l2.Val+carry)%10
		carry = (l1.Val+l2.Val+carry)/10
		head.Next = &ListNode{c, nil}
		head = head.Next
		l1= l1.Next
		l2= l2.Next
	}
	var tail *ListNode
	if l1 != nil {
		tail = l1
	} else {
		tail = l2
	}
	for tail != nil {
		c := (tail.Val+carry) %10
		carry = (tail.Val+carry)/10
		head.Next = &ListNode{c, nil}
		head = head.Next
		tail = tail.Next
	}
	if carry > 0 {
		head.Next = &ListNode{1, nil}
	}

	return dummyHead.Next
}


func AddTwoSumII(l1 *ListNode, l2 *ListNode) *ListNode {
	dummyHead := &ListNode{-1, nil}
	head := dummyHead
	carry := 0
	for l1 != nil || l2 != nil {
		v1, v2 := 0, 0
		if l1 != nil {
			v1 = l1.Val
		}
		if l2 != nil {
			v2 = l2.Val
		}
		sum := v1+v2+carry
		c := sum%10
		carry = sum/10
		head.Next = &ListNode{c, nil}
		head = head.Next
		if l1 != nil {
			l1 = l1.Next
		}
		if l2 != nil {
			l2 = l2.Next
		}
	}
	if carry > 0 {
		head.Next = &ListNode{1,nil}
	}
	return dummyHead.Next
}
