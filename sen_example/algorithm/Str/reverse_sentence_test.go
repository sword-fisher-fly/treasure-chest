package Str

import "testing"

func TestReverseSentence(t *testing.T) {
	testcases := []struct {
		input  string
		output string
	}{
		{
			"  ",
			"  ",
		},
		{
			"I am a student",
			"student a am I",
		},
		{
			" I am a student",
			"student a am I ",
		},
		{
			"I",
			"I",
		},
	}

	for _, c := range testcases {
		if c.output != ReverseSentence(c.input) {
			t.Fatalf("reverse sentence mismatch, got %s, but want %s", ReverseSentence(c.input), c.output)
		}
	}
}

func TestReverseSentenceII(t *testing.T) {
	testcases := []struct {
		input  string
		output string
	}{
		{
			"  ",
			"  ",
		},
		{
			"I am a student",
			"student a am I",
		},
		{
			" I am a student",
			"student a am I ",
		},
		{
			"I",
			"I",
		},
	}
	for _, c := range testcases {
		res := ReverseSentenceII(c.input)
		if c.output != res {
			t.Fatalf("reverse sentence mismatch, got |%s|, but want |%s|", res, c.output)
		}
	}
}