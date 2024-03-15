package custom

import (
	"fmt"
	"testing"
	"time"
)

func BenchmarkWorkerPool(b *testing.B) {
	const (
		N = 10
	)
	b.Log("breakpoint 1")

	pool := NewPool(10)

	idx := 0
	task := func() {
		idx++
		fmt.Printf("idx: %d\n", idx)
	}

	b.Log("breakpoint 2")
	// wg := sync.WaitGroup{}
	for i := 0; i < N; i++ {
		if err := pool.Schedule(task); err != nil {
			b.Error(err)
		}
	}

	// wg.Wait()

	time.Sleep(5 * time.Second)
	pool.Free()
}

func BenchmarkWorkerPoolWithBlock(b *testing.B) {
}
