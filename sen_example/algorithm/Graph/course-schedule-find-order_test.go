package Graph

import (
	"reflect"
	"testing"
)

func TestFindOrder(t *testing.T) {
	testcases := []struct {
		numCourses    int
		prerequisites [][2]int
		expected      []int
	}{
		{
			numCourses:    2,
			prerequisites: [][2]int{{1, 0}},
			expected:      []int{0, 1},
		},
		{
			numCourses:    4,
			prerequisites: [][2]int{{1, 0}, {2, 1}, {3, 1}, {3, 2}},
			expected:      []int{0, 1, 2, 3},
		},
	}

	for _, tc := range testcases {
		ret := FindOrderII(tc.numCourses, tc.prerequisites)
		if !reflect.DeepEqual(ret, tc.expected) {
			t.Fatalf("failed to find course order, got %v, but want %v", ret, tc.expected)
		}

		ret2 := FindOrderBFS(tc.numCourses, tc.prerequisites)
		if !reflect.DeepEqual(ret2, tc.expected) {
			t.Fatalf("failed to find course orderII, got %v, but want %v", ret2, tc.expected)
		}
	}
}
