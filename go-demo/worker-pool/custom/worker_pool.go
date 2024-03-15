package custom

import (
	"errors"
	"sync"
)

type Task func()

type Option func(*Pool)

type Pool struct {
	capacity           int
	maxTaskChannelSize int
	block              bool

	active chan struct{}
	tasks  chan Task

	PanicHandler func(interface{})

	wg   sync.WaitGroup
	quit chan struct{}
}

var (
	ErrNoIdleWorkerPool = errors.New("no idle worker in pool")
	ErrWorkerPoolFreed  = errors.New("wokerpool freed")
)

const (
	defaultCapacity = 10
	maxCapacity     = 1000
)

func NewPool(capacity int, opts ...Option) *Pool {
	if capacity <= 0 {
		capacity = defaultCapacity
	}

	if capacity > maxCapacity {
		capacity = maxCapacity
	}

	p := &Pool{
		capacity: capacity,
		quit:     make(chan struct{}),
		active:   make(chan struct{}, capacity),
	}

	for _, opt := range opts {
		opt(p)
	}

	taskCapacity := capacity
	if p.maxTaskChannelSize > 0 {
		taskCapacity = p.maxTaskChannelSize
	}

	p.tasks = make(chan Task, taskCapacity)

	go p.run()

	return p
}

func (p *Pool) run() {
	idx := 0

	for {
		select {
		case <-p.quit:
			return
		case p.active <- struct{}{}:
			idx++
			p.newWorker(idx)
		}
	}
}

func (p *Pool) newWorker(i int) {
	p.wg.Add(1)

	go func() {
		defer func() {
			if err := recover(); err != nil {
				<-p.active

				if p.PanicHandler != nil {
					p.PanicHandler(err)
				}
			}

			p.wg.Done()
		}()

		for {
			select {
			case <-p.quit:
				<-p.active // each worker occupy a channel item
				return
			case t := <-p.tasks:
				t()
			}
		}
	}()
}

func (p *Pool) Schedule(t Task) error {
	select {
	case <-p.quit:
		return ErrWorkerPoolFreed
	case p.tasks <- t:
		return nil
	default:
		if p.block {
			p.tasks <- t
			return nil
		}

		return ErrNoIdleWorkerPool
	}
}

// TODO:
func (p *Pool) Free() {
	close(p.quit)
	close(p.active)

	p.wg.Wait()
}

func WithBlock(block bool) Option {
	return func(p *Pool) {
		p.block = block
	}
}

func WithPanicHandler(f func(interface{})) Option {
	return func(p *Pool) {
		p.PanicHandler = f
	}
}

func WithMaxTaskChannelSize(size int) Option {
	return func(p *Pool) {
		p.maxTaskChannelSize = size
	}
}
