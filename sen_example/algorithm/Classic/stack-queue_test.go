package Classic

import "testing"

func TestStackModel(t *testing.T) {
	s := NewStackModel()
	s.Push(1)
	s.Push(2)

	if s.Top() != 2 {
		t.Fatalf("Failed to get the top of stack, got %d, but want 2", s.Top())
	}
	s.Push(3)
	s.Push(4)
	if s.Pop() != 4 {
		t.Fatalf("Failed to pop the stack, got %d, but want 4", s.Pop())
	}

	if s.Top() != 3 {
		t.Fatalf("Failed to get the top of the stack, got %d, but want 3", s.Top())
	}
}

func TestQueueModel(t *testing.T) {
	q := NewQueueModel()

	q.Push(1)
	q.Push(2)
	q.Push(3)
	q.Push(4)
	x := q.Pop()
	if x != 1 {
		t.Fatalf("Failed to pop the element of the queue, got %d, but want 1", x)
	}

	if q.Peek() != 2 {
		t.Fatalf("Failed to peek the element of the queue, got %d, but want 2", q.Peek())
	}
	q.Pop()
	q.Pop()
	x = q.Pop()
	if x != 4 {
		t.Fatalf("Failed to pop the element of the queue, got %d, but want 4", x)
	}


}
