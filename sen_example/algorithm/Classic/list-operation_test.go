package Classic

import "testing"

func TestListOperation(t *testing.T) {
	list := NewLinkList()
	list.AddHead(1)
	list.AddAtIndex(0, 2)
	list.AddTail(3)
	t.Logf("list: %s", list)
	list.AddAtIndex(2,4)
	list.AddHeadII(10)
	t.Logf("list: %s", list)
	if list.Get(0) != 10 {
		t.Fatalf("Failed to get index `%d` of the list `%s`, got %d, but want 10", 0, list, list.Get(0))
	}

	list.DeleteAtIndex(2)
	if list.Get(2) != 4 {
		t.Fatalf("Failed to get index 2 of the list `%s`, got %d, but want 4", list, list.Get(2))
	}
	t.Logf("list: %s", list)
}
