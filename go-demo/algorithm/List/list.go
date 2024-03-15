package List

import (
	"fmt"
	"strconv"
)

type ListNode struct {
	Val  int
	Next *ListNode
}

func NewListNode(val int) *ListNode {
	return &ListNode{val, nil}
}

func ConstructListFromArray(arr []int) *ListNode {
	if len(arr) == 0 {
		return nil
	}
	dummyHead := &ListNode{-1, nil}
	dummyHead.Next = &ListNode{arr[0], nil}
	head := dummyHead.Next
	for i := 1; i < len(arr); i++ {
		head.Next = &ListNode{arr[i], nil}
		head = head.Next
	}
	head.Next = nil
	return dummyHead.Next
}

func SerializedList(l *ListNode) string {
	if l == nil {
		return ""
	}
	res := ""
	for l != nil && l.Next != nil {
		res += fmt.Sprintf("%d->", l.Val)
		l = l.Next
	}
	res += strconv.Itoa(l.Val)
	return res
}

func ListToArray(l *ListNode) []int {
	var arr []int
	for l != nil {
		arr = append(arr, l.Val)
		l = l.Next
	}
	return arr
}

func MergeTwoSortedList(l1 *ListNode, l2 *ListNode) *ListNode {
	if l1 == nil && l2 == nil {
		return nil
	}
	if l1 != nil && l2 == nil {
		return l1
	}
	if l1 == nil && l2 != nil {
		return l2
	}
	var head, cur *ListNode
	if l1.Val < l2.Val {
		head = l1
		l1 = l1.Next
	} else {
		head = l2
		l2 = l2.Next
	}
	cur = head
	for l1 != nil && l2 != nil {
		if l1.Val < l2.Val {
			cur.Next = l1
			l1 = l1.Next
		} else {
			cur.Next = l2
			l2 = l2.Next
		}
		cur = cur.Next
	}

	if l1 != nil {
		cur.Next = l1
	} else {
		cur.Next = l2
	}
	return head
}

//Positive Value for ListNode
func MergeTwoSortedListII(l1, l2 *ListNode) *ListNode {
	dummyHead := &ListNode{-1, nil}
	head := dummyHead

	for l1 != nil && l2 != nil {
		if l1.Val < l2.Val {
			head.Next = l1
			l1 = l1.Next
		} else {
			head.Next = l2
			l2 = l2.Next
		}
		head = head.Next
	}
	if l1 != nil {
		head.Next = l1
	}
	if l2 != nil {
		head.Next = l2
	}
	return dummyHead.Next
}

func MergeTwoListIII(l1 *ListNode, l2 *ListNode) *ListNode {
	if l1 == nil {
		return l2
	}
	if l2 == nil {
		return l1
	}
	if l1.Val < l2.Val {
		l1.Next = MergeTwoListIII(l1.Next, l2)
		return l1
	}
	l2.Next = MergeTwoListIII(l1, l2.Next)
	return l2
}

func Reverse(head *ListNode) *ListNode {
	if head == nil || head.Next == nil {
		return head
	}
	var pre, next *ListNode
	for head != nil {
		next = head.Next
		head.Next = pre
		pre = head
		head = next
	}
	return pre
}

//Looks good, but after perform it is really bad.
//func ReverseII(head *ListNode, pre *ListNode) *ListNode {
//	if head == nil {
//		return nil
//	}
//	next := head.Next
//	head.Next = pre
//	return ReverseII(next, head)
//}

func ReverseII(head *ListNode) *ListNode {
	if head == nil || head.Next == nil {
		return head
	}
	//fmt.Printf("head.val: %d\n", head.Val)
	newHead := ReverseII(head.Next)
	//fmt.Printf("after: head->%d, head.Next-> %d, newHead->%d\n", head.Val, head.Next.Val, newHead.Val)
	head.Next.Next = head
	//fmt.Printf("head->%d, head.Next->%d\n", head.Val, head.Next.Val)

	head.Next = nil
	return newHead
}
