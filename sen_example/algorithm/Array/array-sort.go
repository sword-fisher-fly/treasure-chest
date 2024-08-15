package Array

import "sort"

type Array []int

func (a Array) Len() int {
	return len(a)
}

func (a Array) Less(i, j int) bool {
	return a[i] < a[j]
}

func (a Array) Swap(i, j int) {
	a[i], a[j] = a[j], a[i]
}

func SortArray(arr []int) []int {
	sort.Sort(Array(arr))
	return arr
}
