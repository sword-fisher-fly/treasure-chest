package Classic

import (
	"sort"
	"strings"
)

/*
组合问题：N个数里面按一定规则找出k个数的集合
排列问题：N个数按一定规则全排列，有几种排列方式
切割问题：一个字符串按一定规则有几种切割方式
子集问题：一个N个数的集合里有多少符合条件的子集
棋盘问题：N皇后，解数独等等
*/

func Combine(n, k int) [][]int {
	var res [][]int
	combineHelper(n, k, 1, []int{}, &res)
	return res
}

func combineHelper(n, k, startIndex int, path []int, res *[][]int) {
	if len(path) == k {
		temp := make([]int, len(path))
		copy(temp, path)
		*res = append(*res, temp)
		return
	}

	//for i := startIndex; i <= n; i++ {
	for i := startIndex; i <= n-(k-len(path))+1; i++ {
		path = append(path, i)
		combineHelper(n, k, i+1, path, res)
		path = path[:len(path)-1]
	}
} 

//https://leetcode-cn.com/problems/combination-sum-iii/
// 找出所有相加之和为n的k个数的组合。组合中只允许含有1-9的正整数，并且每种组合中不存在重复的数字

func CombineSum(n, k int) [][]int{
	var res [][]int
	combineSumHelper(n, k, 0, 1, []int{}, &res)
	return res
}

func combineSumHelper(targetSum, k, sum int, startIndex int, path []int, res *[][]int) {
	if sum > targetSum {
		return
	}
	if len(path) == k {
		if sum == targetSum {
			temp := make([]int, k)
			copy(temp, path)
			*res = append(*res, temp)
		}
		return
	}

	for i := startIndex; i <= 9; i++ {
		path = append(path, i)
		combineSumHelper(targetSum, k, sum+i, i+1, path, res)
		path = path[:len(path)-1]
	}
}

//https://leetcode-cn.com/problems/combination-sum/
func CombinationSum(nums []int, target int) [][]int {
	res := [][]int{}
	temp := []int{}
	combinationSumHelper(nums, target, 0, temp, &res)
	return res
}

func combinationSumHelper(nums []int, target, start int, temp []int, res *[][]int) {
	if target < 0 {
		return
	}
	if target == 0 {
		c := make([]int, len(temp))
		copy(c, temp)
		*res = append(*res, c)
		return
	}

	//剪枝
	//for i := start; i < len(nums); i++ {
	for i := start; i < len(nums) && target-nums[i]>=0; i++ {
		temp = append(temp, nums[i])
		combinationSumHelper(nums, target-nums[i], i, temp, res)
		temp = temp[:len(temp)-1]
	}
}

// https://leetcode-cn.com/problems/combination-sum-ii/
// 给定一个数组candidates和一个目标数target，找出candidates中所有可以使数字和
// 为target的组合

func CombinationFromCandidates(candidates []int, targetSum int) [][]int {
	var res [][]int
	used := make([]bool, len(candidates))
	sort.Ints(candidates)
	combinationFromCandidatesHelper(candidates, targetSum, 0, used, []int{}, &res)
	return res
}

func combinationFromCandidatesHelper(candidates []int, targetSum int, startIndex int, used []bool, path []int, res *[][]int) {
	if targetSum < 0 {
		return
	}
	if targetSum == 0 {
		temp := make([]int, len(path))
		copy(temp, path)
		*res = append(*res, temp)
		return
	}
	for i := startIndex; i < len(candidates); i++ {
		if i > 0 && candidates[i-1] == candidates[i] && !used[i-1] {
			continue
		}
		path = append(path, candidates[i])
		used[i] = true
		combinationFromCandidatesHelper(candidates, targetSum-candidates[i], i+1, used, path, res)
		used[i] = false
		path = path[:len(path)-1]
	}
}

/* 1) Given a string containing only digits, restore it by returning
   all possible valid IP address combinations.
Input: "25525511135"
Output: ["255.255.11.135","255.255.111.35"]
*/

// 模板化的一种解法
// https://mp.weixin.qq.com/s?__biz=MzUxNjY5NTYxNA==&mid=2247485390&idx=1&sn=e95ad5b1c40f06fc18cd3fec54fd1cbc&scene=21#wechat_redirect

func RestoreIPAddressDFS(s string) []string {
	if len(s) > 0 && s[0] == '0' {
		return nil
	}
	var res []string
	var buf strings.Builder
	dfsRestoreIPAddress(s, 0, &buf, &res, 0)
	return res
}

func dfsRestoreIPAddress(s string, start int, buf *strings.Builder, res *[]string, count int) {
	if len(s) - start > 3*(4-count) {
		return
	}
	if start == len(s) {
		if count == 4 {
			*res = append(*res, buf.String()[:buf.Len()-1])
		}
		return
	}

	if start > len(s) || count == 4 {
		return
	}

	before := &strings.Builder{}
	before.WriteString(buf.String())
	buf.WriteByte(s[start])
	buf.WriteByte('.')
	dfsRestoreIPAddress(s, start+1, buf, res, count+1)

	if s[start] == '0' {
		return
	}

	if start + 1 < len(s) {
		temp := &strings.Builder{}
		temp.WriteString(before.String())
		temp.WriteString(s[start:start+2])
		temp.WriteByte('.')
		dfsRestoreIPAddress(s, start+2, temp, res, count+1)
	}

	if start + 2 < len(s) {
		temp := &strings.Builder{}
		temp.WriteString(before.String())
		num := atoi(s[start: start+3])
		if num >=0 && num <= 255 {
			temp.WriteString(s[start:start+3])
			temp.WriteByte('.')
			dfsRestoreIPAddress(s, start+3, temp, res, count+1)
		}
	}
}

// 优雅一些
func RestoreIPAddressDFSII(s string) []string {
	if len(s) > 0 && s[0] == '0' {
		return nil
	}
	var res []string
	ip := []string{}
	dfsRestoreIPAddressII(s, ip, &res, 0)
	return res
}

func dfsRestoreIPAddressII(s string, ip []string, res *[]string, start int) {
	if len(ip) == 4 && start == len(s) {
		tmp := make([]string, len(ip))
		copy(tmp, ip)
		*res = append(*res, strings.Join(ip, "."))
		return
	}

	if (len(s)-start > (4-len(ip))*3) || (len(s)-start < 4-len(ip)) {
		return
	}

	num := 0
	for i := start; i < start+3 && i < len(s); i++ {
		num = num*10 + int(s[i]-'0')
		if num < 0 || num > 255 {
			continue
		}
		ip = append(ip, s[start:i+1])
		dfsRestoreIPAddressII(s, ip, res, i+1)
		ip = ip[:len(ip)-1]
		//import below
		//fmt.Printf("res=%v, num=%d\n", *res, num)
		if num == 0 {
			break
		}
	}
}

var letterMap = [...]string{
	"",
	"",
	"abc",
	"def",
	"ghi",
	"jkl",
	"mno",
	"pqrs",
	"tuv",
	"wxyz",
}

func LetterCombinations(digits string) []string {
	var res []string
	var tmp []byte
	letterCombinationHelper(digits, 0, tmp, &res)
	return res
}

func letterCombinationHelper(digits string, index int, tmp []byte,  res *[]string) {
	if index == len(digits) {
		c := make([]byte, len(digits))
		copy(c, tmp)
		*res = append(*res, string(c))
		return
	}

	digit := digits[index] - '0'
	letters := letterMap[digit]
	for i := 0; i < len(letters); i++ {
		tmp = append(tmp, letters[i])
		letterCombinationHelper(digits, index+1, tmp, res)
		tmp = tmp[:len(tmp)-1]
	}
}

func LetterCombinationsII(digits string) []string {
	var res []string
	letterCombinationHelperII(digits, "", 0, &res)
	return res
}

func letterCombinationHelperII(digits string, path string, index int, res *[]string) {
	if index == len(digits) {
		*res = append(*res, path)
		return
	}
	//digit := digits[index] - '0'
	num := atoi(digits[index:index+1])
	letters := letterMap[num]
	for i := 0; i < len(letters); i++ {
		letterCombinationHelperII(digits, path+letters[i:i+1], index+1, res)
	}
}

/*
   Given n pairs of parentheses, write a function to generate all combinations
of well-formed parentheses.
For example, given n = 3, a solution set is:
"((()))", "(()())", "(())()", "()(())", "()()()"
*/

func GenerateParenthesis(n int) []string {
	res := []string{}
	generateParenthesisHelper(n, "", 0, 0, &res)
	return res
}

func generateParenthesisHelper(n int, cur string, left, right int, res *[]string) {
	if len(cur) == 2 * n {
		*res = append(*res, cur)
		return
	}

	if left < n {
		generateParenthesisHelper(n, cur+"(", left+1, right, res)
	}

	if right < left { // 右括号不要超过左括号
		generateParenthesisHelper(n, cur+")", left, right+1, res)
	}
}

func GenerateParenthesisII(n int) []string {
	if n == 0 {
		return []string{""}
	}
	var res []string
	for i := 0; i < n; i++ {
		for _, left := range GenerateParenthesisII(i) {
			for _, right := range GenerateParenthesisII(n-1-i) {
				res = append(res, "("+left+")"+right)
			}
		}
	}
	return res
}
