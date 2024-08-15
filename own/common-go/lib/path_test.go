package lib

import "testing"

func TestNewPath(t *testing.T) {
	testCases := []struct {
		params []string
		step   string
		exp    string
	}{
		{
			[]string{"/0/1", "99"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"0/1/", "99"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"/0/1/", "99"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"0/1", "99"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"/0/1", "/99"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"0/1/", "/99"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"/0/1/", "/99"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"0/1", "/99"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"/0/1", "99/"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"0/1/", "99/"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"/0/1/", "99/"},
			"/",
			"/0/1/99/",
		},
		{
			[]string{"0/1", "99/"},
			"/",
			"/0/1/99/",
		},
	}

	for _, test := range testCases {
		res := NewPath(test.step, test.params...)
		if res != test.exp {
			t.Errorf("Format Wrong NewPath: testcase:%v, Expect:%v, Result:%v", test, test.exp, res)
		}
	}
}
