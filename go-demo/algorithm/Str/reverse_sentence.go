package Str

// "I am a student"  ---> "student a am I"
func ReverseSentence(word string) string {
	if len(word) == 0 {
		return ""
	}
	idx := 0
	isPrefixSpace := word[0] == ' '
	stack := []string{}
	if isPrefixSpace {
		for i := 1; i < len(word); i++ {
			if word[i] != ' ' {
				idx = i
				break
			}
		}
		if idx != 0 {
			stack = append(stack, word[:idx])
		} else { //space sentence
			//stack = append(stack, word)
			return word
		}
	}
	isWord := true
	for i := idx; i < len(word); i++ {
		if isWord && word[i] == ' ' {
			stack = append(stack, word[idx:i])
			idx = i
			isWord = !isWord
		}
		if !isWord && word[i] != ' ' {
			stack = append(stack, word[idx:i])
			idx = i
			isWord = !isWord
		}
	}
	stack = append(stack, word[idx:])
	res := ""
	for i := len(stack)-1; i >= 0; i-- {
		res += stack[i]
	}
	return res
}

func ReverseSentenceII(s string) string {
	if len(s) == 0 {
		return ""
	}
	isWord := s[0] != ' '
	res := ""
	idx := 0
	for i := 1; i < len(s); i++ {
		if isWord && s[i] == ' ' || !isWord && s[i] != ' ' {
			res = s[idx:i] + res
			idx = i
			isWord = !isWord
		}
	}
	res = s[idx:] + res
	return res
}