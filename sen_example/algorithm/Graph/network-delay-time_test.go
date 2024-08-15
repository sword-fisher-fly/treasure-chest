package Graph

import "testing"

func TestNetworkDelay(t *testing.T) {
	testcases := []struct {
		times    [][3]int
		n, k     int
		expected int
	}{
		{
			times:    [][3]int{{2, 1, 1}, {2, 3, 1}, {3, 4, 1}},
			n:        4,
			k:        2,
			expected: 2,
		},
		{
			times:    [][3]int{{1, 2, 1}},
			n:        2,
			k:        1,
			expected: 1,
		},
		{
			times:    [][3]int{{1, 2, 1}},
			n:        2,
			k:        2,
			expected: -1,
		},
	}

	for _, tc := range testcases {
		ret := NetworkDelayTime(tc.times, tc.n, tc.k)
		if ret != tc.expected {
			t.Fatalf("failed to find min distance of the network: %v, got %v, but want %v", tc.times, ret, tc.expected)
		}

		ret2 := NetworkDelayTimeII(tc.times, tc.n, tc.k)
		if ret2 != tc.expected {
			t.Fatalf("failed to find min distanceII of the network: %v, got %v, but want %v", tc.times, ret2, tc.expected)
		}
	}
}
