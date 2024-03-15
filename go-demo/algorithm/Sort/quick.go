package Sort

import "fmt"

func QuickSort(arr []int) []int {
	QuickSortHelper(arr, 0, len(arr)-1)
	return arr
}

func QuickSortHelper(arr []int, lo, hi int) {
	if lo >= hi {
		return
	}
	pivot := partition(arr, lo, hi)
	QuickSortHelper(arr, lo, pivot-1)
	QuickSortHelper(arr, pivot+1, hi)
}

func partition(arr []int, lo, hi int) int {
	pivot := arr[hi]
	i := lo - 1
	for j := lo; j < hi; j++ {
		if arr[j] < pivot {
			i++
			//fmt.Printf("i=%d, j=%d\n", i, j)
			if i != j {
				arr[i], arr[j] = arr[j], arr[i]
			}
		}
	}
	arr[i+1], arr[hi] = arr[hi], arr[i+1]
	fmt.Printf("partition: lo=%d, hi=%d, i+1=%d, arr: %v\n", lo, hi, i+1, arr)
	return i + 1
}
