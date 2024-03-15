package Stack

import "math"

type MinStack struct {
	elems    []int
	minElems []int
}

func NewMinStack() *MinStack {
	return &MinStack{elems: []int{}, minElems: []int{}}
}

func (m *MinStack) Push(x int) {
	if len(m.elems) > 0 {
		m.minElems = append(m.minElems, min(m.Top(), x))
	} else {
		m.minElems = append(m.minElems, x)
	}
	m.elems = append(m.elems, x)
}

func (m *MinStack) Pop() {
	m.elems = m.elems[:len(m.elems)-1]
	m.minElems = m.minElems[:len(m.minElems)-1]
}

func (m MinStack) Top() int {
	if len(m.minElems) == 0 {
		return -1
	}
	return m.minElems[len(m.minElems)-1]
}

func (m MinStack) GetMin() int {
	if len(m.minElems) == 0 {
		return math.MinInt
	}
	return m.minElems[len(m.minElems)-1]
}

const MAX_SIZE = 100

type MinStackII struct {
	elems []int
	size int
}

func NewMinStackII() *MinStackII {
	return &MinStackII{elems: make([]int, 0, MAX_SIZE)}
}

func (m *MinStackII) Push(x int) {
	if m.size == 0 {
		m.size++
		m.elems = append(m.elems, x)
		return
	}
	m.elems = append(m.elems, min(m.Top(), x))
	m.size++
}

func (m *MinStackII) Pop() {
	if m.size > 0 {
		m.elems = m.elems[:len(m.elems)-1]
		m.size--
	}
}

func (m MinStackII) Top() int {
	if m.size == 0 {
		return math.MinInt
	}
	return m.elems[m.size-1]
}

func (m MinStackII) GetMin() int {
	return m.Top()
}
