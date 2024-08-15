package pwd

import (
	"fmt"
	"testing"

	"github.com/stretchr/testify/require"
)

func TestPassword(t *testing.T) {
	_, err := New(WithSpecials(false), WithDigits(false), WithLowerCases(false), WithUpperCases(false))
	require.Error(t, err)

	p, err := New(WithSpecials(false))
	require.NoError(t, err)

	for i := 0; i < 4; i++ {
		pass, _ := p.Generate(12)
		fmt.Println(pass)
		ok := p.Check(pass)
		fmt.Println(ok)
	}

	pass := "Aa"
	fmt.Println(pass)
	ok := p.Check(pass)
	fmt.Println(ok)
}
