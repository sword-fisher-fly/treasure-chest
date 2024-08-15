package test

import "testing"

type Runner interface {
	Run(t *testing.T)
}
