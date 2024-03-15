package TwoPointer

// 给定一个字符串
// 1) 最长无重复字符的子字符串长度
// 2) 最长无重复字符的子字符串，一个或多个，求其中一个即可

func LengthOfLongestSubString(str string) int {
//   if len(str) == 0 {
// 	  return 0
//   }
  var i,j int
  set := map[rune]struct{}{}
  maxLen := 0
  for i < len(str) && j < len(str) {
	 if _, ok := set[rune(str[j])]; !ok {
		set[rune(str[j])] =  struct{}{}
		j++
		maxLen = max(maxLen, j-i)
	 } else {
		delete(set, rune(str[i]))
		i++
	 }
  }
  return maxLen
}

// abcdcabefgh
//     j=4, i=3
func LengthOfLongestSubStringII(str string) int {
	var maxLen int
	index := [128]int{}
	for i,j:=0,0; j < len(str); j++ {
		i = max(index[str[j]], i)
		maxLen= max(maxLen, j-i+1)
		index[str[j]]=j+1 // 下一个i的位置
	}
	return maxLen
}
