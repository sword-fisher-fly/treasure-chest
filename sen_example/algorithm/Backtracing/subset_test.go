package Backtracing
//
import "testing"

func formatSubset(t *testing.T, nums []int, res [][]int) {
	t.Logf(`
Nums: %+v
Output: %+v`, nums, res)
}

func TestSubsetsWithNoDup(t *testing.T) {
	testcases := []struct{
		nums []int
		expectedNums int
	}{
		{
			nums: []int{1, 2, 3, 4},
			expectedNums: 16,
		},
		{
			nums: []int{5,6,7},
			expectedNums: 8,
		},
	}
	for _, c := range testcases {
		res := SubsetsWithNoDup(c.nums)
		if c.expectedNums != len(res) {
			t.Fatalf("mismatch subset number, expected: %d, but generate: %d", c.expectedNums, len(res))
		}
		formatSubset(t, c.nums, res)
	}
}

func TestSubsetsWithDup(t *testing.T) {
	testcases := []struct{
		nums []int
		expectedNums int
	}{
		{
			nums: []int{1, 2, 2, 3, 4},
			expectedNums: 24,
		},
		{
			nums: []int{5,6,6,7},
			expectedNums: 12,
		},
		{
			nums: []int{2,3,3},
			expectedNums: 6,
		},
		{
			nums: []int{2,2,2},
			expectedNums: 4,
		},
		{
			nums: []int{1,2,2,3,3},
			expectedNums: 18,
		},
	}
	for _, c := range testcases {
		res := SubsetsWithDuplicate(c.nums)
		if c.expectedNums != len(res) {
			t.Fatalf("mismatch subset number, expected: %d, but generate: %d", c.expectedNums, len(res))
		}
		formatSubset(t, c.nums, res)
	}
}