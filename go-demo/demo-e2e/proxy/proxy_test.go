package main

import (
	"strings"
	"testing"
)

func TestSplitN(t *testing.T) {
	for _, c := range []struct {
		name      string
		raw       string
		separator string
		n         int
		wanted    int
	}{
		{
			name:      "with-leading-slash",
			raw:       "/ws/1",
			separator: "/",
			n:         3,
			wanted:    3,
		},
		{
			name:      "with-leading-slash-expected-more",
			raw:       "/ws/1",
			separator: "/",
			n:         4,
			wanted:    3,
		},
		{
			name:      "without-leading-slash",
			raw:       "ws/1",
			separator: "/",
			n:         2,
			wanted:    2,
		},
		{
			name:      "with-tailing-slash",
			raw:       "/ws/1/",
			separator: "/",
			n:         4,
			wanted:    4,
		},
		{
			name:      "with-tailing-slash-without-leading-slash",
			raw:       "ws/1/",
			separator: "/",
			n:         3,
			wanted:    3,
		},
	} {
		t.Run(c.name, func(t *testing.T) {
			fields := strings.SplitN(c.raw, c.separator, c.n)

			if len(fields) != c.wanted {
				t.Fatalf("failed to split url path: %s, expected: %d, but actual: %d", c.raw, c.wanted, len(fields))
			}

		})
	}
}
