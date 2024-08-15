package Matrix

import (
	"reflect"
	"testing"
)

//顺时针90度
func TestRotateImage(t *testing.T) {
	matrix1 := [][]int{
		{1, 2, 3, 4},
		{5, 6, 7, 8},
		{9, 10, 11, 12},
		{13, 14, 15, 16},
	}

	expected1 := [][]int{
		{13, 9, 5, 1},
		{14, 10, 6, 2},
		{15, 11, 7, 3},
		{16, 12, 8, 4},
	}
	res := RotateImage(matrix1)
	t.Logf("Rotate image: %v", res)
	if !reflect.DeepEqual(res, expected1) {
		t.Fatalf("Failed to rotate image 90 degree in clock-wise, got %v, but want %v", res, expected1)
	}
}
