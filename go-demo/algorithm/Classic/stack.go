package Classic

import (
	"strings"
)

// 给出由小写字母组成的字符串S，重复项删除操作会选择两个相邻且相同的字母，并删除它们
// Input: "abbaca" Output: "ca"

func DeleteDuplicateLetterAdjacent(s string) string {
	var stack []string
	for i := range s {
		if len(stack) == 0 || stack[len(stack)-1] != s[i:i+1] {
			stack = append(stack, s[i:i+1])
		} else {
			stack = stack[:len(stack)-1]
		}
	}

	return strings.Join(stack, "")
}

// 逆波兰表示法(相当于二叉树的后序遍历：左右中)
// 中缀表达式（自然表示方式）和后缀表达式
// 前提输入字符串序列有效
// Input: ["2", "1", "+", "3", "*"]    Output: 9  ((2+1)*3)=9
// Input: ["4", "13", "5", "/", "+"]   Output: 6  (4+(13/5))=6
// Input: ["10", "6", "9", "3", "+", "-11", " * ", "/", " * ", "17", "+", "5", "+"] Output: 22

func EvalRPN(tokens []string) int {
	var stack []int
	for i := 0; i < len(tokens); i++ {
		var num1, num2 int
		if tokens[i] == "+" || tokens[i] == "-" || tokens[i] == "*" || tokens[i] == "/" {
			num1 = stack[len(stack)-1]
			num2 = stack[len(stack)-2]
			stack = stack[:len(stack)-2]
		}
	
		switch tokens[i] {
		case "+":
			stack = append(stack, num2+num1)
		case "-":
			stack = append(stack, num2-num1)
		case "*":
			stack = append(stack, num2*num1)
		case "/":
			stack = append(stack, num2/num1)
		default:
			stack = append(stack, atoi(tokens[i]))
		}
	}

	return stack[0]
}

func IsValidBracket(s string) bool {
	var stack []byte
	for i := range s {
		switch s[i] {
		case '(' :
			stack = append(stack, ')')
		case '[':
			stack = append(stack, ']')
		case '{':
			stack = append(stack, '}')
		default:
			if len(s) == 0 || stack[len(stack)-1] != s[i] {
				return false
			} 
			stack = stack[:len(stack)-1]
		}		
	}

	return len(stack)==0
}

// 1) /a/b/c/./d   ->   /a/b/c/d
// 2) /a/../b/./d  ->   /b/d
// 3) ./../../a/./d/../e -> ../../a/e
func CleanPath(path string) string {

	return path
}
