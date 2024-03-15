package DFS

import "testing"

func TestPartition(t *testing.T) {
	testcases := []string{
		"abacda",
		"aabb",
	}

	for _, tc := range testcases {
		res := Partition(tc)
		t.Logf("Partition: %v", res)

		res2 := PartitionII(tc)
		t.Logf("PartitionII: %v", res2)
	}
}
