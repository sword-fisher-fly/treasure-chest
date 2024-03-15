package Array

import "sort"

func IntersectTwoArray(nums1, nums2 []int) []int {
	i, j, k := 0, 0, 0
	sort.Ints(nums1)
	sort.Ints(nums2)

	for i < len(nums1) && i < len(nums2) {
		if nums1[i] < nums2[j] {
			i++
		} else if nums1[i] > nums2[j] {
			j++
		} else {
			//==

			nums1[k]=nums1[i]
			i++
			j++
			k++
		}
	}
	return nums1[:k]
}
