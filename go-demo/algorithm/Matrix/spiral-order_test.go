package Matrix

import (
	"reflect"
	"testing"
)

func TestSpiralOrder(t *testing.T) {
	testcases := []struct{
		matrix [][]int
		expected []int
	}{
		{[][]int{
			{1,2,3,4},
			{5,6,7,8},
			{9,10,11,12},
		}, []int{1,2,3,4,8,12,11,10,9,5,6,7}},
		{[][]int{
			{1,2,3},
			{4,5,6},
			{7,8,9},
		}, []int{1,2,3,6,9,8,7,4,5}},
	}

	for _, tc := range testcases {
		res := SpiralOrder(tc.matrix)
		if !reflect.DeepEqual(res, tc.expected) {
			t.Fatalf("Failed to spiral matrix, got %v, but want %v", res, tc.expected)
		}

		resII := SpiralOrderII(tc.matrix)
		if !reflect.DeepEqual(resII, tc.expected) {
			t.Fatalf("Failed to spiral matrixII, got %v, but want %v", resII, tc.expected)
		}

		resIII := SpiralOrderIII(tc.matrix)
		if !reflect.DeepEqual(resII, tc.expected) {
			t.Fatalf("Failed to spiral matrixIII, got %v, but want %v", resIII, tc.expected)
		}
	}
}
