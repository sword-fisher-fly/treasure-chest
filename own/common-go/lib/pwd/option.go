package pwd

import "fmt"

type options struct {
	useDigits     bool
	useSpecials   bool
	useUpperCases bool
	useLowerCases bool
}

type Option func(*options)

var (
	defaultOptions = &options{
		useDigits:     true,
		useSpecials:   true,
		useUpperCases: true,
		useLowerCases: true,
	}
)

func evaluateOpts(opts []Option) (*options, error) {
	optsCopy := &options{}
	*optsCopy = *defaultOptions

	for _, o := range opts {
		o(optsCopy)
	}

	if !optsCopy.useSpecials &&
		!optsCopy.useDigits &&
		!optsCopy.useLowerCases &&
		!optsCopy.useUpperCases {
		return nil, fmt.Errorf("all opts are false")
	}

	return optsCopy, nil
}

func WithDigits(v bool) Option {
	return func(o *options) {
		o.useDigits = v
	}
}

func WithSpecials(v bool) Option {
	return func(o *options) {
		o.useSpecials = v
	}
}

func WithUpperCases(v bool) Option {
	return func(o *options) {
		o.useUpperCases = v
	}
}

func WithLowerCases(v bool) Option {
	return func(o *options) {
		o.useLowerCases = v
	}
}
