package Str

import (
	"math"
)

func MyAtoi(s string) int {
	var firstNumber, sign, hasSign bool
	var res int
	for i := 0; i < len(s); i++ {
		if !firstNumber {
			if s[i] == '0' || s[i] == ' ' {
				continue
			}
			if !hasSign && (s[i] == '-' || s[i] == '+') {
				hasSign = true
				sign = s[i] == '-'
				continue
			}
			if s[i] < '0' || s[i] > '9' {
				return 0
			}
		}

		if firstNumber && s[i] < '0' || s[i] > '9' {
			break
		}
		if '0' <= s[i] && s[i] <= '9' {
			firstNumber = true
			res = res*10 + int(s[i]-'0')
			if sign {
				if res > -math.MinInt32/10 && i+1 < len(s) && ('0' <= s[i+1] && s[i+1] <= '9') {
					return math.MinInt32
				}
				if res == -math.MinInt32/10 && i+1 < len(s) && int(s[i+1]-'0') > -math.MinInt32%10 {
					return math.MinInt32
				}
			} else {
				if res > math.MaxInt32/10 && i+1 < len(s) && ('0' <= s[i+1] && s[i+1] <= '9') {
					return math.MaxInt32
				}
				if res == math.MaxInt32/10 && i+1 < len(s) && int(s[i+1]-'0') > math.MaxInt32%10 {
					return math.MaxInt32
				}
			}
		}
	}
	if sign {
		return -res
	}
	return res
}

//________________________________________________
//|      |         |        |           |        |
//|	   |   ' '   |   -/+  |   number  | other  |
//|______|_________|________|___________|________|
//|      |         |        |           |        |
//|start |   start | signed |   number  |  end   |
//|______|_________|________|___________|________|
//|      |         |        |           |        |
//|signed|  end    |  end   |   number  |  end   |
//|______|_________|________|___________|________|
//|      |         |        |           |        |
//|number|  end    |   end  |   number  |  end   |
//|______|_________|________|___________|________|
//|      |         |        |           |        |
//| end  |  end    |  end   |   end     |  end   |
//|______|_________|________|___________|________|

type State int

const (
	Start State = iota
	Signed
	InNumber
	End
)

var (
	StateTable = map[State][]State{
		Start:    {Start, Signed, InNumber, End},
		Signed:   {End, End, InNumber, End},
		InNumber: {End, Signed, InNumber, End},
		End:      {End, End, End, End},
	}
)

func getState(c byte) (s State) {
	switch {
	case c == ' ':
		s = Start
	case c == '-' || c == '+':
		s = Signed
	case '0' <= c && c <= '9':
		s = InNumber
	default:
		s = End
	}
	return s
}

func MyAtoiII(str string) int {
	var res int64
	signed := 1
	var s State
	s = Start
	for i := 0; i < len(str); i++ {
		s = StateTable[s][getState(str[i])]
		switch {
		case s == InNumber:
			//fmt.Printf("str[%d]=%c, res=%d\n", i, str[i], res)
			res = res*10 + int64(str[i]-'0')
			if signed == 1 {
				if res > math.MaxInt32 {
					return math.MaxInt32
				}
			} else {
				if -res < math.MinInt32 {
					return math.MinInt32
				}
			}
		case s == Signed:
			if str[i] == '-' {
				signed = -1
			}
		}
	}

	return signed * int(res)
}

func minInt64(a, b int64) int64 {
	if a < b {
		return a
	}
	return b
}

func maxInt64(a, b int64) int64 {
	if a > b {
		return a
	}
	return b
}
