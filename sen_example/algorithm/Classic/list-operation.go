package Classic

import (
	"math"
	"strconv"
)

type LinkList struct {
	dummyHead *ListNode
	size      int
}

func NewLinkList() *LinkList {
	return &LinkList{dummyHead: &ListNode{Val: -1}, size: 0}
}

func (l LinkList) Get(index int) int {
	if index < 0 || index > l.size-1 {
		return math.MinInt
	}
	cur := l.dummyHead
	for index >= 0 {
		cur = cur.Next
		index--
	}
	return cur.Val
}

func (l *LinkList) AddTail(val int) {
	newNode := &ListNode{Val: val}
	cur := l.dummyHead
	for cur.Next != nil {
		cur = cur.Next
	}
	cur.Next = newNode
	l.size++
} 

func (l *LinkList) AddHead(val int) {
	newNode := &ListNode{Val: val}
	if l.size == 0 {
		l.dummyHead.Next = newNode
		l.size++
		return
	}
	headNext := l.dummyHead.Next.Next
	l.dummyHead.Next = newNode
	newNode.Next = headNext
	l.size++
}

func (l *LinkList) AddHeadII(val int) {
	newNode := &ListNode{Val: val}
	newNode.Next = l.dummyHead.Next
	l.dummyHead.Next = newNode
	l.size++
}

func (l *LinkList) AddAtIndex(index int, val int) {
	if index < 0 || index >= l.size {
		return
	}
	cur := l.dummyHead
	newNode := &ListNode{Val: val}
	for index > 0 {
		cur = cur.Next
		index--
	}

	newNode.Next = cur.Next
	cur.Next = newNode
	l.size++
}

func (l *LinkList) DeleteAtIndex(index int) {
	if index < 0 || index > l.size - 1 {
		return
	}
	cur := l.dummyHead
	for index > 0 {
		cur = cur.Next
		index--
	}
	cur.Next = cur.Next.Next
	l.size--
}

func (l LinkList) String() string {
	var ret string
	cur := l.dummyHead
	for cur.Next != nil {
		cur = cur.Next
		ret += strconv.Itoa(cur.Val) + "->"
	}
	if len(ret) > 0 {
		ret = ret[:len(ret)-2]
	}
	return ret
}
