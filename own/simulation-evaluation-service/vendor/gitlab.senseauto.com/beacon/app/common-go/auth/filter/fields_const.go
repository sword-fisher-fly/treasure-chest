package filter

import (
	"errors"
)

const (
	eq       = "eq"
	neq      = "neq"
	gt       = "gt"
	gte      = "gte"
	lt       = "lt"
	lte      = "lte"
	in       = "in"
	notin    = "not_in"
	prefix   = "prefix"
	suffix   = "suffix"
	infix    = "infix"
	prefixin = "prefix_in"
	suffixin = "suffix_in"
	infixin  = "infix_in"
)

var (
	errInvalidField          = errors.New("invalid field")
	errWrongFieldType        = errors.New("wrong field type")
	errInvalidInterfaceSlice = errors.New("invalid interface slice")
	errInvalidNumber         = errors.New("invalid number value")
	errInvalidString         = errors.New("invalid string value")
	errInvalidBool           = errors.New("invalid bool value")
	errUnmatchedEq           = errors.New("unmatched value of [eq]")
	errNoIntersection        = errors.New("no intersection of [in]")
)
