package Array

//https://leetcode-cn.com/problems/sort-colors/solution/yan-se-fen-lei-by-leetcode-solution/

// 方法一： 扫描数组两遍，一遍判断为0的元素，交换位置使0元素位置前移，第二遍判断为1的元素，交换位置使1元素位置前移
func SortColor(nums []int) []int {
	var index int
	for i := 0; i < len(nums); i++ {
		if nums[i] == 0 {
			nums[index], nums[i] = nums[i], nums[index]
			index++
		}
	}

	for i := 0; i < len(nums); i++ {
		if nums[i] == 1 {
			nums[index], nums[i] = nums[i], nums[index]
			index++
		}
	}
	return nums
}

// 1 0 2 1 0 2
// 1) p0=0 p1=1 1 0 2 1 0 2
// 2) p0=1 p1=2 0 1 2 1 0 2
// 3) p0=1 p1=2 0 1 2 1 0 2
// 4) p0=1 p1=3 0 1 1 2 0 2
// 5) p0=2 p1=4 0 0 1 2 1 2
//              0 0 1 1 2 2 

// 方法二： 分别记录0和1的最新位置，遇到1直接与当前位置值交换，遇到0直接与当前位置交换，
// 并判断0的位置是否小于1的位置, 如是则再次与当前位置交换
// 核心： 每次迭代保证到当前扫描位置前的所有元素从小到大有序
func SortColorII(nums []int) []int {
	var p0, p1 int
	for i := 0; i < len(nums); i++ {
		if nums[i] == 1 {
			nums[p1], nums[i] = nums[i], nums[p1]
			p1++
		} else if nums[i] == 0 {
			nums[p0], nums[i] = nums[i], nums[p0]
			if p0 < p1 {
				nums[p1], nums[i] = nums[i], nums[p1]
			}
			p0++
			p1++
		}

	}
	return nums
}

// 方法三: 抓住头尾使其位置正确，并迭代更新0和1的下一次更新位置
func SortColorIII(nums []int) []int {
	p0, p2 := 0, len(nums)-1

	for i := 0; i <= p2; i++ {
		for i <= p2 && nums[i] == 2 {
			nums[p2], nums[i] = nums[i], nums[p2]
			p2--
		}

		if nums[i] == 0 {
			nums[p0], nums[i] = nums[i], nums[p0]
			p0++
		}
	}
	return nums
}

func SortColorIIII(nums []int) []int {
	n := len(nums)
	i, p0, p2 := 0, 0, n-1
	for ; i <= p2; i++ {
		for p0 <= i && nums[i] == 0 {
			nums[i], nums[p0] = nums[p0], nums[i]
			p0++
		}
		if nums[i] == 2 {
			nums[i], nums[p2] = nums[p2], nums[i]
			i-- //当为三个数是[1,2,0]，回退指针去检查是不是有漏掉的1，主要是i要正向枚举在p0<i的时候可能漏掉。所以我觉额没有上面的好写
			p2--
		}
	}
	return nums
}
