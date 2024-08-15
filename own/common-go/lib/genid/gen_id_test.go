package genid

import (
	"context"
	"fmt"
	"testing"

	"github.com/stretchr/testify/assert"
)

func TestSetup(t *testing.T) {
	ctx := context.TODO()

	assert.NotPanics(t, func() {
		Setup(ctx, "127.0.0.1")
	})

	assert.NotPanics(t, func() {
		Setup(ctx, "192.168.0.1")
	})

	assert.NotPanics(t, func() {
		Setup(ctx, "20.10.1.3")
	})

	assert.Panics(t, func() {
		Setup(ctx, "192.168")
	})

	assert.Panics(t, func() {
		Setup(ctx, "192.168.0.256")
	})
}

func TestNextID(t *testing.T) {
	ctx := context.TODO()
	Setup(ctx, "127.0.0.1")

	id, err := NextID()
	assert.NoError(t, err)
	fmt.Println(id)
}
