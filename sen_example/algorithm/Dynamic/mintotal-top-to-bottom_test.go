package Dynamic

import "testing"

func TestMinTotal(t *testing.T) {
	triangle := [][]int{
		{2},
		{3,4},
		{6,5,7},
		{4,1,8,3},
	}

	res := MinTotal(triangle)
	t.Logf("Min total is %d", res)
}
