package Array

func MedianTwoSortedArray(nums1 []int, nums2 []int) float64 {
	len1, len2 := len(nums1), len(nums2)
	if len1 > len2 {
		return MedianTwoSortedArray(nums2, nums1)
	}
	if (len1+len2)&1 == 1 {
		return float64(findKthTwoSortedArray(nums1, len1, nums2, len2, (len1+len2+1)/2))
	}
	return float64(findKthTwoSortedArray(nums1, len1, nums2, len2, (len1+len2)/2)+findKthTwoSortedArray(nums1, len1, nums2, len2, (len1+len2)/2+1)) / 2
}

func findKthTwoSortedArray(nums1 []int, len1 int, nums2 []int, len2 int, k int) int {
	if len1 == 0 {
		return nums2[k-1]
	}
	if len2 == 0 {
		return nums1[k-1]
	}
	if k == 1 {
		return min(nums1[0], nums2[0])
	}
	//k := len1 + len2
	i1 := min(len1, k/2)
	i2 := k - i1
	if nums1[i1-1] < nums2[i2-1] {
		return findKthTwoSortedArray(nums1[i1:], len1-i1, nums2, len2, k-i1)
	} else if nums1[i1-1] > nums2[i2-1] {
		return findKthTwoSortedArray(nums1, len1, nums2[i2:], len2-i2, k-i2)
	}
	return nums1[i1-1]
}

// 非递归方式
func MedianTwoSortedArrayII(nums1 []int, nums2 []int) float64 {
	len1, len2 := len(nums1), len(nums2)
	if len1 > len2 {
		return MedianTwoSortedArrayII(nums2, nums1)
	}

	idxMin, idxMax := 0, len1
	for idxMin <= idxMax {
		i := (idxMin + idxMax)/2
		j := (len1+len2+1)/2 - i
		if  j != 0 && i != len1 && nums1[i] < nums2[j-1] {
			idxMin = i + 1
		} else if i != 0 && j != len2 && nums1[i-1] > nums2[j] {
			idxMax = i - 1
		} else {
			var maxLeft int
			if i == 0 {
				maxLeft = nums2[j-1]
			} else if j == 0 {
				maxLeft = nums1[i-1]
			} else {
				maxLeft = max(nums1[i-1], nums2[j-1])
			}

			if (len1+len2)& 1==1 {
				return float64(maxLeft)
			}
			var minRight int
			if i == len1 {
				minRight = nums2[j]
			} else if j == len2 {
				minRight = nums1[i]
			} else {
				minRight = min(nums1[i], nums2[j])
			}
			//fmt.Printf("maxLeft=%d, minRight=%d\n", maxLeft, minRight)
			return (float64(maxLeft)+float64(minRight))/2
		}
	}
	return 0.0
}

func MedianTwoSortedArrayIII(nums1, nums2 []int) float64 {
	var left, right int
	var p1,p2 int
	mid := len(nums1)+len(nums2)
	for i:=0; i <= mid; i++ {
		left = right
		if p1 < len(nums1) && (p2 >= len(nums2) || nums1[p1] < nums2[p2]) {
			right = nums1[p1]
			p1++
		} else {
			right = nums2[p2]
			p2++
		}
	}
	if (len(nums1)+len(nums2))%2 == 1 {
		return float64(right)
	}
	return (float64(left)+float64(right))/2
}
