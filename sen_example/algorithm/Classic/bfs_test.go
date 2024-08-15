package Classic

import "testing"

func TestIsSymmetricTreeByBFS(t *testing.T) {
	for _, tc := range []struct {
		data     string
		expected bool
	}{
		{
			data:     "1,2,3,4,null",
			expected: false,
		},
		{
			data:     "1,2,null,3,4",
			expected: false,
		},
		{
			data:     "1,2,3,null,null,4,5",
			expected: false,
		},
		{
			data:     "1,null,2,null,null,3,4",
			expected: false,
		},
		{
			data:     "",
			expected: true,
		},
		{
			data:     "1",
			expected: true,
		},
		{
			data:     "1,2,2,3,4,4,3",
			expected: true,
		},
		{
			data:     "1,2,2,3,4,4,3,5,6,7,8,8,7,6,5",
			expected: true,
		},
	} {
		tree := Deserialize(tc.data)

		res := IsSymmetricTreeByBFS(tree)
		if res != tc.expected {
			t.Fatalf("Failed to judge whether a tree(%s) is symmetric or not, got %t, but want %t", Serialize(tree), res, tc.expected)
		}
	}
}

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
