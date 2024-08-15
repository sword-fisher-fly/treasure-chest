package Classic

import "fmt"

// serialize BST into array is 1...n, let i=1...n iteratively as the BST root node.
// each root node with the val i can be constructed as BST as many as the sum of dp[root-1]*dp[i-root]
// for root from 1 to i
func NumOfUniqueBST(n int) int {
	if n == 0 {
		return 0
	}
	dp := make([]int, n+1)
	dp[0] = 1

	// dp[1] = dp[0]*dp[0]
	// dp[2] = dp[0]*dp[1] + dp[1]*dp[0]
	// dp[3] = dp[0]*dp[2] + dp[1]*dp[1] + dp[2]*dp[0]
	for i := 1; i <= n; i++ {
		for root := 1; root <= i; root++ {
			left := root - 1
			right := i - root
			dp[i] += dp[left] * dp[right]
		}
	}

	return dp[n]
}

// dp[i]: 表示以arr[i]结尾的最长上升子序列长度
// 巧妙在每循环一次 dp[0...i-1] 记录了arr[i]以前的左右最长上升子序列长度，每次迭代最大导致最后的最大
func FindLongestAscendingSubSequenceLength(arr []int) int {
	if len(arr) < 2 {
		return len(arr)
	}

	dp := make([]int, len(arr))
	dp[0] = 1
	ret := 1
	for i := 1; i < len(arr); i++ {
		dp[i] = 1
		for j := 0; j < i; j++ {
			if arr[j] < arr[i] {
				dp[i] = max(dp[j]+1, dp[i])
			}
			ret = max(ret, dp[i])
		}
	}
	return ret
}

// dp[i]: 表示以arr[i]结尾的子数组最大值，依次从左到右扩大子数组范围寻找
func FindMaxSubArraySum(arr []int) int {
	if len(arr) < 1 {
		return 0
	}

	dp := make([]int, len(arr))
	ret := arr[0]
	dp[0] = arr[0]
	for i := 1; i < len(arr); i++ {
		dp[i] = max(dp[i-1]+arr[i], arr[i])
		ret = max(dp[i], ret)
	}
	return ret
}

/*
  A message containing letters from A-Z is being encoded to numbers using the following mapping:
  'A' -> 1
  'B' -> 2
  ...
  'Z  -> 26
Given a non-empty string containing only digits, determine the total number of ways to decode it.

Note:
   Assuming that the string is always can be decoded, which means the string does not contain the sub-string of [3-9]0.
*/
// 从后往前
func DecodeWays(s string) int {
	n := len(s)
	dp := make([]int, n+1)
	dp[n] = 1
	if s[n-1] != '0' {
		dp[n-1] = 1
	}
	for i := n-2; i >= 0; i-- {
		if s[i] == '0' {
			continue
		}
		ten := 10*(s[i]-'0')
		one := s[i+1] - '0'
		if ten + one <= 26 {
			dp[i] = dp[i+1] + dp[i+2]
		} else {
			dp[i] = dp[i+1]
		}
	}
	return dp[0]
}

func DecodeWaysII(s string) int {
	n := len(s)
	dp := make([]int, n+1)
	dp[0] = 1
	dp[1] = 1
	// 2110235
	// 2119235
	// 205 dp[2]=dp[0]
	//     dp[3]=dp
	for i := 2; i <= n; i++ {
		if s[i-1] == '0' {
			dp[i] = dp[i-2]
			continue
		}
		if s[i-2] == '0' {
			dp[i] = dp[i-1]
			continue
		}
		ten := (s[i-2]-'0') * 10
		one := s[i-1]-'0'
		if ten + one <= 26 {
		  dp[i] = dp[i-1] + dp[i-2]
		} else {
		  dp[i] = dp[i-1]
		}
	}
	return dp[n]
}

func DecodeWaysIII(s string) int {
	n := len(s)
	dp := make([]int, 3)
	dp[n%3] = 1
	if s[n-1] != '0' {
		dp[(n-1)%3] = 1
	}

	for i := n - 2; i >= 0; i-- {
		if s[i] == '0' {
			dp[i%3] = 0
			continue
		}
		ten := (s[i] - '0') * 10
		one := s[i+1] - '0'
		if ten + one <= 26 {
			dp[i%3] = dp[(i+1)%3]+dp[(i+2)%3]
		} else {
			dp[i%3] = dp[(i+1)%3]
		}
	}
	fmt.Printf("dp=%v\n", dp)
	return dp[0]
}

func DecodeWaysIV(s string) int {
	n := len(s)
	cur, end := 0, 1
	if s[n-1] != 0 {
		cur = 1
	}
	for i := n - 2; i >= 0; i-- {
		if s[i] == '0' {
			end, cur = cur, 0
			continue
		}
		ten := (s[i] - '0')*10
		one := s[i+1] - '0'
		if ten + one <= 26 {
			cur = cur + end
		}
		end = cur
	}

	return cur
}
