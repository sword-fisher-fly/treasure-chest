package pwd

import (
	"crypto/rand"
	"math/big"
	"strings"
)

const (
	digits     = "0123456789"
	specials   = "~=+%^*/()[]{}/!@#$?|"
	upperCases = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
	lowerCases = "abcdefghijklmnopqrstuvwxyz"
)

type Password struct {
	options *options
}

func New(opts ...Option) (*Password, error) {
	o, err := evaluateOpts(opts)
	if err != nil {
		return nil, err
	}

	return &Password{options: o}, nil
}

func (p *Password) Check(password string) bool {
	if ((p.options.useDigits && strings.ContainsAny(password, digits)) || !p.options.useDigits) &&
		((p.options.useSpecials && strings.ContainsAny(password, specials)) || !p.options.useSpecials) &&
		((p.options.useUpperCases && strings.ContainsAny(password, upperCases)) || !p.options.useUpperCases) &&
		((p.options.useLowerCases && strings.ContainsAny(password, lowerCases)) || !p.options.useLowerCases) {
		return true
	}

	return false
}

func (p *Password) Generate(n int) (string, error) {
	all := ""
	i := 0
	buf := make([]byte, n)

	if p.options.useLowerCases {
		all += lowerCases

		lowIdx, err := rand.Int(rand.Reader, big.NewInt(int64(len(lowerCases))))
		if err != nil {
			return "", err
		}

		buf[i] = lowerCases[int(lowIdx.Int64())]
		i++
	}

	if p.options.useUpperCases {
		all += upperCases

		upIdx, err := rand.Int(rand.Reader, big.NewInt(int64(len(upperCases))))
		if err != nil {
			return "", err
		}

		buf[i] = upperCases[int(upIdx.Int64())]
		i++
	}

	if p.options.useDigits {
		all += digits

		digitIdx, err := rand.Int(rand.Reader, big.NewInt(int64(len(digits))))
		if err != nil {
			return "", err
		}

		buf[i] = digits[int(digitIdx.Int64())]
		i++
	}

	if p.options.useSpecials {
		all += specials

		specialIdx, err := rand.Int(rand.Reader, big.NewInt(int64(len(specials))))
		if err != nil {
			return "", err
		}

		buf[i] = specials[int(specialIdx.Int64())]
		i++
	}

	for ; i < n; i++ {
		idx, err := rand.Int(rand.Reader, big.NewInt(int64(len(all))))
		if err != nil {
			return "", err
		}

		buf[i] = all[int(idx.Int64())]
	}

	if err := p.shuffle(buf); err != nil {
		return "", err
	}

	return string(buf), nil
}

func (p *Password) shuffle(buf []byte) error {
	for i := len(buf) - 1; i >= 0; i-- {
		result, err := rand.Int(rand.Reader, big.NewInt(int64(i+1)))
		if err != nil {
			return err
		}

		j := int(result.Int64())

		buf[i], buf[j] = buf[j], buf[i]
	}

	return nil
}
