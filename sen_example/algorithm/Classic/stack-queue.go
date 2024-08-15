package Classic

import (
	"fmt"
	"math"
)

// 原始stack和queue是否需要pop有返回值
type stack struct {
	elems []int
	size  int
}

type queue struct {
	elems []int
	size  int
}

const MAX_STACK_SIZE = 100

func newstack() *stack {
	return &stack{elems: make([]int, 0, MAX_STACK_SIZE), size: 0}
}

func (s *stack) pop() int {
	if s.size == 0 {
		return math.MinInt
	}
	top := s.elems[s.size-1]
	s.elems = s.elems[:s.size-1]
	s.size--
	return top
}

func (s *stack) push(x int) {
	s.elems = append(s.elems, x)
	s.size++
}

func (s *stack) top() int {
	x := s.pop()
	s.push(x)
	return x
}

func (s stack) len() int {
	return s.size
}

func (s *stack) empty() bool {
	return s.size == 0
}

const MAX_QUEUE_SIZE = 100

func newqueue() *queue {
	return &queue{elems: make([]int, 0, MAX_QUEUE_SIZE), size: 0}
}

func (q *queue) push(x int) {
	q.elems = append(q.elems, x)
	q.size++
}

func (q *queue) pop() int {
	if q.size == 0 {
		return math.MinInt 
	}
	x := q.elems[0]
	q.elems = q.elems[1:]
	q.size--
	return x
}

func (q *queue) front() int {
	if q.size == 0 {
		return math.MinInt
	}
	return q.elems[0]
}

func (q *queue) peek() int {
	x := q.pop()
	q.push(x)
	return x
}

func (q *queue) empty() bool {
	return q.size == 0
}

func (q queue) len() int {
	return q.size
}

type StackModel struct {
	que1, que2 *queue
}

type QueueModel struct {
	in, out *stack
}

func NewStackModel() *StackModel {
	return &StackModel{que1: newqueue(), que2: newqueue()}
}

func (s *StackModel) Push(x int) {
	s.que1.push(x)
}

func (s *StackModel) Pop() int {
	count := s.que1.len()
	for count > 1 {
		s.que2.push(s.que1.pop())
		count--
	}
	ret := s.que1.pop()
	//
	for !s.que2.empty() {
		s.que1.push(s.que2.pop())
	}
	return ret
}

func (s StackModel) Top() int {
	x := s.Pop()
	s.Push(x)
	return x
}

func (s StackModel) Empty() bool {
	return s.que1.empty() && s.que2.empty()
}

func NewQueueModel() *QueueModel {
	return &QueueModel{in: newstack(), out: newstack()}
}

func (q *QueueModel) Push(x int) {
	q.in.push(x)
}

func (q *QueueModel) Pop() int {
	if q.out.empty() {
		for !q.in.empty() {
			q.out.push(q.in.top())
			q.in.pop()
		}
	}
	ret := q.out.top()
	q.out.pop()
	return ret
}

func (q *QueueModel) Peek() int {
	x := q.Pop()
	q.out.push(x) // instead of q.Push(x), it is wrong here
	return x
}

func (q *QueueModel) Empty() bool {
	return q.in.empty() && q.out.empty()
}

func (q *QueueModel) String() string {
	return fmt.Sprintf("In: %v, Out: %v", q.in.elems, q.out.elems)
}
