package Stack

import "testing"

func TestMinStack(t *testing.T) {
	minStack := NewMinStack()
	minStack.Push(3)
	minStack.Push(10)
	minStack.Push(2)
	if minStack.GetMin() != 2 {
		t.Logf("stack: %v, min: %v", minStack.elems, minStack.minElems)
		t.Fatalf("Failed to get min of the stack(1), got %d, but want 2", minStack.GetMin())
	}
	minStack.Push(15)
	minStack.Push(20)
	minStack.Push(23)
	minStack.Push(1)

	if minStack.GetMin() != 1 {
		t.Logf("stack: %v, min: %v", minStack.elems, minStack.minElems)
		t.Fatalf("Failed to get min of the stack(2), got %d, but want 1", minStack.GetMin())
	}
	//t.Logf("stack before: %v, min: %v", minStack.elems, minStack.minElems)
	minStack.Pop()
	//t.Logf("stack after: %v, min: %v", minStack.elems, minStack.minElems)

	if minStack.GetMin() != 2 {
		t.Logf("stack: %v, min: %v", minStack.elems, minStack.minElems)
		t.Fatalf("Failed to get min of the stack(3), got %d, but want 2", minStack.GetMin())
	}

	minStackII := NewMinStackII()
	minStackII.Push(10)
	minStackII.Push(15)
	minStackII.Push(9)
	minStackII.Push(5)

	if minStackII.GetMin() != 5 {
		t.Logf("StackII(1): %v", minStackII.elems[:minStackII.size])
		t.Fatalf("Failed to get min of stackII(1), got %d, but want 5", minStackII.GetMin())
	}

	minStackII.Push(3)
	minStackII.Push(23)
	minStackII.Push(1)

	if minStackII.GetMin() != 1 {
		t.Logf("StackII(2): %v", minStackII.elems[:minStackII.size])
		t.Fatalf("Failed to get min of stackII(2), got %d, but want 5", minStackII.GetMin())
	}
	minStackII.Pop()

	if minStackII.GetMin() != 3 {
		t.Logf("StackII(3): %v", minStackII.elems[:minStackII.size])
		t.Fatalf("Failed to get min of stackII(3), got %d, but want 5", minStackII.GetMin())
	}
}
