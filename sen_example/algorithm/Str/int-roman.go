package Str

import "strings"

func IntToRoman(num int) string {
	var roman string
	for num > 0 {
		count := 0
		if num >= 1000 {
			count = num/1000
			roman = strings.Repeat("M", count)
			num = num%1000
		}else if num >= 900 {
			roman += "CM"
			num = num%900
		}else if num >= 500 {
			roman += "D"
			num = num%500
		}else if num >= 400 {
			roman += "CD"
			num = num%400
		}else if num >= 100 {
			count = num/100
			roman += strings.Repeat("C", count)
			num = num%100
		}else if num >= 90 {
			roman += "XC"
			num = num%90
		}else if num >= 50 {
			roman += "L"
			num = num%50
		}else if num >= 40 {
			roman += "XL"
			num = num%40
		}else if num >= 10 {
			count = num/10
			roman += strings.Repeat("X", count)
			num = num%10
		}else if num >= 9 {
			roman += "IX"
			num = num%9
		}else if num >= 5 {
			roman += "V"
			num = num%5
		}else if num >= 4 {
			roman += "IV"
			num = num%4
		}else {
			roman += strings.Repeat("I", num)
			num = 0
		}
	}
	return roman
}

func IntToRomanII(num int) string {
	var (
		thousands = []string{"", "M", "MM", "MMM"}
		hundreds  = []string{"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"}
		tens      = []string{"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"}
		ones      = []string{"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"}
	)
	return thousands[num/1000] + hundreds[num%1000/100] + tens[num%100/10] + ones[num%10]
}

func IntToRomanIII(num int) string {
	intMap := map[int]string{
		1: "I",
		4: "IV",
		5: "V",
		9: "IX",
		10: "X",
		40: "XL",
		50: "L",
		90: "XC",
		100: "C",
		400: "CD",
		500: "D",
		900: "CM",
		1000: "M",
	}
	romanUnits := []int{1000,900,500,400,100,90,50,40,10,9,5,4,1}

	var roman string
	for _, u := range romanUnits {
		roman += strings.Repeat(intMap[u], num/u)
		num %= u
		if num == 0 {
			break
		}
	}
	return roman
}

/*

*/