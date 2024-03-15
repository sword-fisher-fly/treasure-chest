package DFS

import "testing"

func TestRestoreIPAddress(t *testing.T) {
	testcases := []string{
		"2553423422",
		"25525534",
		"12345",
	}

	for _, tc := range testcases {
		ips := RestoreIPAddress(tc)
		t.Logf("RestoreIPAddress: %s -> %v", tc, ips)
	}
}
