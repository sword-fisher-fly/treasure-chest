package Array

//https://leetcode-cn.com/problems/kth-largest-element-in-an-array/solution/

func FindKthLargest(arr []int, k int) int {
	heapSize := len(arr)
	buildMaxHeap(arr, heapSize)
	for i := len(arr) - 1; i >= len(arr)-k+1; i-- {
		arr[0], arr[i] = arr[i], arr[0]
		heapSize--
		maxHeapify(arr, 0, heapSize)
	}
	return arr[0]
}

func buildMaxHeap(arr []int, heapSize int) {
	for i := heapSize / 2; i >= 0; i-- {
		maxHeapify(arr, i, heapSize)
	}
}

func maxHeapify(arr []int, i int, heapSize int) {
	l, r := i*2+1, i*2+2
	largest := i
	if l < heapSize && arr[l] > arr[largest] {
		largest = l
	}

	for r < heapSize && arr[r] > arr[largest] {
		largest = r
	}
	if largest != i {
		arr[i], arr[largest] = arr[largest], arr[i]
		maxHeapify(arr, largest, heapSize)
	}
}
