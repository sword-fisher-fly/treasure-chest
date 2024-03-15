package Classic

type ListNode struct {
	Val  int
	Next *ListNode
}

func BuildListFromArray(arr []int) *ListNode {
	dummyHead := &ListNode{-1, nil}
	head := dummyHead
	for i := range arr {
		head.Next = &ListNode{arr[i], nil}
		head = head.Next
	}
	return dummyHead.Next
}

func (l *ListNode) String() string {
	if l == nil {
		return "<nil>"
	}
	head := l
	var res string
	for ; head != nil; head = head.Next {
		res += itoa(head.Val) + "->"
	}
	return res[:len(res)-2]
}

//          1 -> 2 -> 3 -> 4 -> nil
// 1)pre  head  next
func ReverseListByIterator(head *ListNode) *ListNode {
	var pre *ListNode
	var next *ListNode
	for head != nil {
		next = head.Next
		head.Next = pre
		pre = head
		head = next
	}
	return pre
}

//   1 -> 2 -> 3 -> 4 -> nil
//   newHead = ReverseListByRecursive(head.Next) newHead -> 4->3->2->nil
func ReverseListByRecursive(head *ListNode) *ListNode {
	if head == nil || head.Next == nil {
		return head
	}
	newHead := ReverseListByRecursive(head.Next)
	head.Next.Next = head
	head.Next = nil
	return newHead
}

func ReverseListByRecursiveII(head *ListNode) *ListNode {
	var pre *ListNode

	return reverseListByRecursive(pre, head)
}

func reverseListByRecursive(pre, cur *ListNode) *ListNode {
	if cur == nil {
		return pre
	}
	temp := cur.Next
	cur.Next = pre
	return reverseListByRecursive(cur, temp)
}

// Input:  1->2->3->4->5->nil
// Output: 2->1->4->3->5->nil

//   dummy->1->2 ...
//    cur   p1 p2
func ReverseListInPairs(head *ListNode) *ListNode {
	dummy := &ListNode{-1, nil}
	dummy.Next = head
	cur := dummy
	for cur.Next != nil && cur.Next.Next != nil {
		p1, p2 := cur.Next, cur.Next.Next
		cur.Next = p2
		p1.Next = p2.Next
		p2.Next = p1
		cur = p1
	}
	return dummy.Next
}

func ReverseListInPairsByRecursive(head *ListNode) *ListNode {
	if head == nil || head.Next == nil {
		return head
	}
	next := head.Next
	head.Next = ReverseListInPairsByRecursive(head.Next.Next)
	next.Next = head
	return next
}

/*
	Given a linked list, reverse the nodes of a linked list k at a time and return its modified list.
	K is a positive integer and is less than or equal to the length of the linked list.
	If the number of nodes is not a multiple of k then left-out nodes in the end should remain as it is.
*/
// Input: 1->2->3->4->5  k=3  Output: 3->2->1->4->5
func ReverseListInKGroup(head *ListNode, k int) *ListNode {
	if head == nil {
		return head
	}
	dummy := &ListNode{-1, head}
	tail := dummy
	curNode, toNull := head, head
	for curNode != nil {
		i := k
		for i > 1 {
			toNull = toNull.Next
			if toNull == nil {
				return dummy.Next
			}
			i--
		}
		subHead := toNull.Next
		toNull.Next = nil
		preSubReverseHead := ReverseListByIterator(curNode)
		tail.Next = preSubReverseHead //fist change dummy's next node
		tail = curNode
		curNode = subHead
		toNull = curNode
		tail.Next = curNode
	}
	return dummy.Next
}

func ReverseListInKGroupByRecursive(head *ListNode, k int) *ListNode {
	if head == nil {
		return nil
	}
	curNode := head
	for i := 1; i < k; i++ {
		curNode = curNode.Next
		if curNode == nil {
			return head
		}
	}
	nextNode := curNode.Next
	curNode.Next = nil

	newHead := ReverseListByIterator(head)
	head.Next = ReverseListInKGroupByRecursive(nextNode, k)
	return newHead
}

// Reverse a linked list from position m to n. Do it in one-pass.
// 1 <= m <= n
// Input: 1->2->3->4->5 m=2, n=4
// Output: 1->4->3->2->5
func ReverseListBetweenMN(head *ListNode, m, n int) *ListNode {
	if m == n {
		return head
	}
	dummy := &ListNode{-1, head}
	count := 0
	var l1, l2 *ListNode
	pre := dummy
	for head != nil {
		count++
		if count == m {
			l1, l2 = pre, head
		}

		if count > m && count < n {
			temp := head.Next
			head.Next = pre
			pre = head
			head = temp
			continue
		}

		if count == n {
			l2.Next = head.Next
			head.Next = pre
			l1.Next = head
			//fmt.Printf("Done: %s\n", dummy.Next)
			break
		}
		head = head.Next
		pre = pre.Next
	}

	return dummy.Next
}

func ReverseListBetweenMNII(head *ListNode, m, n int) *ListNode {
	dummyNode := &ListNode{Val: -1}
	dummyNode.Next = head
	pre := dummyNode

	for i := 0; i < m-1; i++ {
		pre = pre.Next
	}
	cur := pre.Next
	var next *ListNode
	/*
		for head != nil {
			next = head.Next
			head.Next = pre
			pre = head
			head = next
		}
	*/

	for i := 0; i < n-m; i++ {
		next = cur.Next
		cur.Next = next.Next
		next.Next = pre.Next
		pre.Next = next
	}

	return dummyNode.Next
}

func ReverseListBetweenMNIII(head *ListNode, m, n int) *ListNode {
	dummyNode := &ListNode{Val: -1}
	dummyNode.Next = head
	pre := dummyNode

	for i := 0; i < m-1; i++ {
		pre = pre.Next
	}
	cur := pre.Next
	var next *ListNode
	/*
		for head != nil {
			next = head.Next
			head.Next = pre
			pre = head
			head = next
		}
	*/
	var count int
	var preHead *ListNode
	nodeM := cur
	for count < n-m+1 {
		next = cur.Next
		cur.Next = preHead
		preHead = cur
		cur = next
		count++
	}
	nodeM.Next = cur
	pre.Next = preHead
	return dummyNode.Next
}

//cyclic list

//merge list
