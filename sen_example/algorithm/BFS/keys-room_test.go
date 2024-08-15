package BFS

import "testing"

func TestCanVisitKeysRoomBFS(t *testing.T) {

	testcases := []struct {
		rooms    [][]int
		expected bool
	}{
		{[][]int{{1}, {2}, {3}, {}}, true},
		{[][]int{{1, 3}, {3, 0, 1}, {2}, {0}}, false},
	}

	for _, tc := range testcases {
		res := CanVisitKeysRoomBFS(tc.rooms)
		if res != tc.expected {
			t.Fatalf("Failed to check whether it can visit all the rooms: %v, got %t, but want %t", tc.rooms, res, tc.expected)
		}
	}
}
