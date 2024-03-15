package Classic

import "strings"

/*
   The string "PAYPALISHIRING" is written in a zigzag pattern on a given number of
 rows like this: you may want to display this pattern in a fixed font for better legibility.

 numRows: 3
  P A H N
  APLSIIG
  Y I R
*/

func ConvertToNLines(s string, numRows int) string {
	if numRows == 1 {
		return s
	}

	rows := []strings.Builder{}
	for i := 0; i < min(numRows, len(s)); i++ {
		rows = append(rows, strings.Builder{})
	}
	var direction bool
	curRow := 0
	for i := range s {
		rows[curRow].WriteByte(s[i])
		if curRow == 0 || curRow == numRows -1 {
			direction = !direction
		}
		if direction {
			curRow += 1
		} else {
			curRow -=1
		}
	}

	ret := strings.Builder{}
	for i := range rows {
		ret.WriteString(rows[i].String())
	}
	return ret.String()
}

func ConvertToNRowsInTrickyWay(s string, numRows int) string {
	if numRows == 1 {
		return s
	}
	cycleLen := 2*numRows - 2
	ret := strings.Builder{}
	lenS := len(s)
	for i :=0; i < numRows; i++ {
		for j := 0; j + i < lenS; j +=cycleLen {
			ret.WriteByte(s[j+i])
			if i != 0 && i != numRows - 1 && j + cycleLen - i < lenS {
				ret.WriteByte(s[j+cycleLen-i])
			}
		}
	}
	return ret.String()
}

func FirstMissingPositive(nums []int) int {
	n := len(nums)
	for i := 0; i < n; i++ {
		// 3,2,0
		for nums[i] > 0 && nums[i] <= n && nums[i] != nums[nums[i]-1] {
			nums[i], nums[nums[i]-1] = nums[nums[i]-1], nums[i]
		}
	}
	for i := 0; i < n; i++ {
		if nums[i] != i+1 {
			return i+1
		}
	}

	return n+1
}

// the number on one element has exceeds the half of the total number of the array, got it.
func MajorityNum(nums []int) int {
	if len(nums) < 1 {
		return 0
	}
	count, group := 1, nums[0]

	for i := 1; i < len(nums); i++ {
		if count == 0 {
			group = nums[i]
			count++
			continue
		}
		if nums[i] == group {
			count++
		} else {
			count--
		}
	}
	return group
}

func MajorityElementExceedOneThird(nums []int) []int {
	if len(nums) < 2 {
		return nums
	}

	threshold := len(nums)/3
	count1, group1 := 0, 0
	count2, group2 := 0, 1

	for i := 0; i < len(nums); i++ {
		if nums[i] == group1 {
			count1++
		} else if nums[i] == group2 {
			count2++
		} else if count1 == 0 {
			group1 = nums[i]
			count1++
		} else if count2 == 0 {
			group2 = nums[i]
			count2++
		} else {
			count1--
			count2--
		}
	}
	var res []int
	// filter the real element that the number in the array has exceed the One-Third
	count1, count2 = 0, 0
	for i := 0; i < len(nums); i++ {
		if nums[i] == group1 {
			count1++
		}
		if nums[i] == group2 {
			count2++
		}
	}
	if count1 > threshold {
		res = append(res, group1)
	}

	if count2 > threshold {
		res = append(res, group2)
	}
	return res
}

func CountBits(n int) int {
	var count int
	for n > 0 {
		if n & 1 == 1 {
			count++
		}
		n >>= 1
	}
	return count
}

func CountBitsII(n int) int {
	var count int
	for n > 0 {
		n = n & (n-1) // 如果是偶数，如 4&3=100&011=0，如果是奇数, 如 5&4=100， 从后向前消除1
		count++
	}

	return count
}
