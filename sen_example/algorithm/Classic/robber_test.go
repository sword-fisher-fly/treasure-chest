package Classic

import "testing"

func TestRobberHostInLine(t *testing.T) {
	testcases := []struct{
		arr []int
		expected int
	}{
		{
			arr: []int{1,2,3,4,5},
			expected: 9,
		},
		{
			arr: []int{1,3},
			expected: 3,
		},
		{
			arr: []int{1,3,2,3,5,6,7},
			expected: 15,
		},
	}

	for _, tc := range testcases {
		res := RobberHouseInLine(tc.arr)

		if res != tc.expected {
			t.Fatalf("Failed to robber house: %v in line, got max gold %d, but want %d", tc.arr, res, tc.expected)
		}

		res2 := RobberHouseInLineCompressSpace(tc.arr)

		if res2 != tc.expected {
			t.Fatalf("Failed to robber house(compress space): %v in line, got max gold %d, but want %d", tc.arr, res2, tc.expected)
		}
	}
}

func TestRobberHouseInCyclic(t *testing.T) {
	testcases := []struct{
		arr []int
		expected int
	}{
		{
			arr: []int{1,2,3,4,5},
			expected: 8,
		},
		{
			arr: []int{1,3},
			expected: 3,
		},
		{
			arr: []int{1,3,2,3,5,6,7},
			expected: 15,
		},
	}
	for _, tc := range testcases {
		res := RobberHouseInCyclic(tc.arr)

		if res != tc.expected {
			t.Fatalf("Failed to robber house %v in cyclic, got max gold %d, but want %d", tc.arr, res, tc.expected)
		}
	}
}

func TestRobberHouseInBinaryTree(t *testing.T) {
	testcases := []struct{
		data string
		expected int
	}{
		{
			data: "3,2,3,null,3,null,1",
			expected: 7,
		},
		{
			data: "1,2,3",
			expected: 5,
		},
		{
			data: "3,4,5,1,3,null,1",
			expected: 9,
		},
	}

	for _, tc := range testcases {
		root := Deserialize(tc.data)
		res := RobberHouseInBinaryTree(root)

		if res != tc.expected {
			t.Fatalf("Failed to robber house in binary tree `%s`, got %d, but want %d", tc.data, res, tc.expected)
		}
	}
}
