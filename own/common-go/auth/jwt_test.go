package auth

import (
	"fmt"
	"testing"
	"time"

	"github.com/stretchr/testify/require"
)

func TestJWT(t *testing.T) {
	token, err := GenerateJWT(GenerateJWTConfig{
		Platform:       1,
		LoginID:        10000,
		Duration:       24 * time.Hour,
		PrivateKeyPath: "conf/jwt-private.pem",
	})

	require.NoError(t, err)
	fmt.Println(token)

	p, err := ParseJWT(ParseJWTConfig{
		SignedToken:   token,
		PublicKeyPath: "conf/jwt-public.pem",
	})

	require.NoError(t, err)
	require.Equal(t, uint64(10000), p.LoginID)
	fmt.Println(p)
}
