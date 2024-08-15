package Str

import (
	"strings"
)

func IsValidNumber(str string) bool {
	str = strings.TrimSpace(str)
	if len(str) == 0 {
		return false
	}
	sign := str[0] == '+' || str[0] == '-'
	if sign {
		if len(str) < 2 {
			return false
		}
		str = str[1:]
	}
	var dotAppear, scientificSymbolAppear bool
	var firstPartCheck bool
	var firstPart []byte
	n := len(str)
	for i := 0; i < n; i++ {
		if str[i] == '.' {
			if dotAppear || i+1 == n || !isDigit(str[i+1]) || len(firstPart) == 0 {
				return false
			}
			dotAppear = true
			continue
		}
		if str[i] == 'e' || str[i] == 'E' {
			if scientificSymbolAppear || i+1 == n {
				return false
			}
			scientificSymbolAppear = true
			continue
		}

		if !dotAppear && !scientificSymbolAppear {
			firstPart = append(firstPart, str[i])
		}

		if dotAppear && !scientificSymbolAppear && !firstPartCheck {
			if len(firstPart) == 0 || len(firstPart) > 1 && firstPart[0] == '0' {
				return false
			}
			firstPartCheck = true
		}

		if scientificSymbolAppear {
			if !firstPartCheck && len(firstPart) > 0 && firstPart[0] == '0' {
				return false
			}
			var scientificPart []byte
			scientificPart = append(scientificPart, str[i:]...)
			if str[i] == '-' || str[i] == '+' {
				scientificPart = scientificPart[1:]
			}
			if len(scientificPart) == 0 || scientificPart[0] == '0' {
				return false
			}
			for j := 0; j < len(scientificPart); j++ {
				if !isDigit(scientificPart[j]) {
					return false
				}
			}
			return true
		}

		if !isDigit(str[i]) {
			return false
		}
	}
	if !dotAppear && !scientificSymbolAppear && len(firstPart) > 1 {
		return firstPart[0] != '0'
	}
	return true
}

func isDigit(c byte) bool {
	return '0' <= c && c <= '9'
}

func IsValidNumberII(str string) bool {
	str = strings.TrimSpace(str)
	if len(str) == 0 {
		return false
	}
	sign := str[0] == '+' || str[0] == '-'
	if sign {
		if len(str) < 2 {
			return false
		}
		str = str[1:]
	}
	var dotAppear, scientificSymbolAppear bool
	var firstPartCheck bool
	var firstPart []byte
	n := len(str)
	for i := 0; i < n; i++ {
		if str[i] == '.' {
			if dotAppear || i+1 == n || !isDigit(str[i+1]) || len(firstPart) == 0 || len(firstPart) > 1 && firstPart[0] == '0' {
				return false
			}
			dotAppear = true
			firstPartCheck = true
			i++
			continue
		}
		if str[i] == 'e' || str[i] == 'E' {
			if !firstPartCheck && len(firstPart) > 0 && firstPart[0] == '0' || i+1 == n {
				return false
			}
			var scientificPart []byte
			scientificPart = append(scientificPart, str[i+1:]...)
			//fmt.Printf("scientific: %s\n", string(scientificPart))
			if scientificPart[0] == '-' || scientificPart[0] == '+' {
				scientificPart = scientificPart[1:]
			}
			if len(scientificPart) == 0 || scientificPart[0] == '0' || !isDigit(scientificPart[0]){
				return false
			}
			for j := 1; j < len(scientificPart); j++ {
				if !isDigit(scientificPart[j]) {
					return false
				}
			}
			return true
		}

		if !isDigit(str[i]) {
			return false
		}

		if !dotAppear && !scientificSymbolAppear {
			firstPart = append(firstPart, str[i])
		}
	}
	if !dotAppear && !scientificSymbolAppear && len(firstPart) > 1 {
		return firstPart[0] != '0'
	}
	return true
}
