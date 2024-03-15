package Classic

import (
	"reflect"
	"testing"
)

func TestMaxPathSum(t *testing.T) {
	testcases := []struct {
		data     string
		expected int
	}{
		{
			data:     "1,2,3",
			expected: 6,
		},
		{
			data:     "-10,9,20,null,null,15,7",
			expected: 42,
		},
	}

	for _, tc := range testcases {
		root := Deserialize(tc.data)
		res := MaxPathSum(root)
		if res != tc.expected {
			t.Fatalf("Failed to calculate max path sum for `%s`, got %d, but want %d", tc.data, res, tc.expected)
		}
	}
}

func TestPathSum(t *testing.T) {
	testcases := []struct{
		data string
		sum int
		has  bool
		paths [][]int
	}{
		{
			//5 4 8 11 -1 13 4 7 2 -1 -1 -1 -1 5 1
			data: "5,4,8,11,null,13,4,7,2,null,null,5,1",
			sum: 22,
			has: true,
			paths: [][]int{{5,4,11,2},{5,8,4,5}},
		},
	}

	for _, tc := range testcases {
		root := Deserialize(tc.data)
		has := HasPathSum(root, tc.sum)
		if has != tc.has {
			t.Fatalf("Failed to judge whether a tree(%s) has path sum for `%d`, got %t, but want %t", tc.data, tc.sum, has, tc.has)
		}

		has2 := HasPathSumII(root, tc.sum)
		if has2 != tc.has {
			t.Fatalf("Failed to judge whether a tree(%s) has path sumII for `%d`, got %t, but want %t", tc.data, tc.sum, has2, tc.has)
		}

		has3 := HasPathSumIII(root, tc.sum)
		if has3 != tc.has {
			t.Fatalf("Failed to judge whether a tree(%s) has path sumIII for `%d`, got %t, but want %t", tc.data, tc.sum, has3, tc.has)
		}

		has4 := HasPathSumIV(root, tc.sum)
		if has4 != tc.has {
			t.Fatalf("Failed to judge whether a tree(%s) has path sumIV for `%d`, got %t, but want %t", tc.data, tc.sum, has4, tc.has)
		}

		root = Deserialize(tc.data)
		paths := PathSum(root, tc.sum)
		if !reflect.DeepEqual(paths, tc.paths) {
			t.Fatalf("Failed to find all the path sum in the tree(%s) that are equal to `%d`, got %v, but want %v", tc.data, tc.sum, paths, tc.paths)
		}

		paths2 := PathSumII(root, tc.sum)
		if !reflect.DeepEqual(paths2, tc.paths) {
			t.Fatalf("Failed to find all the path sumII in the tree(%s) that are equal to `%d`, got %v, but want %v", tc.data, tc.sum, paths2, tc.paths)
		}
	}
}

func TestPathTraverse(t *testing.T) {
	testcases := []struct{
		data string
		paths [][]int
	}{
		{
			//5 4 8 11 -1 13 4 7 2 -1 -1 -1 -1 5 1
			/*
			         5
					/ \
				   4   8
				  /   / \
				 11	 13  4
				 /\     /\
				7  2   5  1
			*/ 
			data: "5,4,8,11,null,13,4,7,2,null,null,5,1",
			paths: [][]int{{5,4,11,2},{5,8,4,5}},
		},
		{
			data: "1,2,3",

		},
	}

	for _, tc := range testcases {
		root := Deserialize(tc.data)
		t.Logf("Level traverse: %v", LevelTraverseBFS(root))
		res := PathTraverse(root)

		t.Logf("All path from root to leaf: %v", res)
	}
}

func TestPathSumFromRootToLeaf(t *testing.T) {
	testcases := []struct{
		data string
		expected int
	}{
		{
			data: "1,2,3",
			expected: 25,
		},
		{
			data: "4,9,0,5,1",
			expected: 1026,
		},
	}

	for _, tc := range testcases{
		root := Deserialize(tc.data)

		sum := PathSumFromRootToLeaf(root)
		if sum != tc.expected {
			t.Fatalf("Failed to calculate path sum for `%s`, got %d, but want %d", tc.data, sum, tc.expected)
		}

		sum2 := PathSumFromRootToLeafII(root)
		if sum2 != tc.expected {
			t.Fatalf("Failed to calculate path sumII for `%s`, got %d, but want %d", tc.data, sum2, tc.expected)
		}
	}
}
