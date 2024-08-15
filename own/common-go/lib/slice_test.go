package lib

import (
	"testing"

	"github.com/stretchr/testify/require"
)

func TestToNumberSlice(t *testing.T) {
	type I32 int32

	const (
		zero I32 = 0
		one  I32 = 1
	)

	arr := ToNumberSlice[int32]([]I32{zero, one})
	require.Equal(t, arr[0], int32(0))
	require.Equal(t, arr[1], int32(1))

	arr2 := ToNumberSlice[uint64]([]int32{0, 1})
	require.Equal(t, arr2[0], uint64(0))
	require.Equal(t, arr2[1], uint64(1))

	arr3 := ToNumberSlice[uint64]([]string{"1234", "5678"})
	require.Equal(t, arr3[0], uint64(1234))
	require.Equal(t, arr3[1], uint64(5678))

	arr4 := ToNumberSlice[uint64]([]string{"18446744073709551615", "114863224381243999"})
	require.Equal(t, arr4[0], uint64(18446744073709551615))
	require.Equal(t, arr4[1], uint64(114863224381243999))

	arr5 := ToNumberSlice[int64]([]string{"-1234", "-5678"})
	require.Equal(t, arr5[0], int64(-1234))
	require.Equal(t, arr5[1], int64(-5678))

	arr6 := ToNumberSlice[int64]([]string{"-9223372036854775808", "-5678"})
	require.Equal(t, arr6[0], int64(-9223372036854775808))
	require.Equal(t, arr6[1], int64(-5678))
}
