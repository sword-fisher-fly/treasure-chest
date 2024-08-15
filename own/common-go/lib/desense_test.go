package lib

import (
	"testing"

	"github.com/stretchr/testify/require"
)

func TestDesenseMobile(t *testing.T) {
	s := "+8613612345678"
	require.Equal(t, DesenseMobile(s), "+86136****5678")
}

func TestDesenseCredential(t *testing.T) {
	s := "1113234"
	require.Equal(t, DesenseCredential(s), "*******")
}

func TestDesenseEmail(t *testing.T) {
	s := "aa@tt.com"
	require.Equal(t, DesenseEmail(s), "**@tt.com")
}

func TestDesenseRealname(t *testing.T) {
	s := "王老五"
	require.Equal(t, DesenseRealname(s), "王**")
	s = "李四"
	require.Equal(t, DesenseRealname(s), "李*")
}

func TestDesenseStrPtr(t *testing.T) {
	var s *string

	require.Equal(t, DesenseStrPtr(s, DesenseMobile), (*string)(nil))

	v := "1234"
	require.Equal(t, *DesenseStrPtr(&v, DesenseCredential), "****")
}
