package Graph

import (
	"container/heap"
	"math"
)

//https://leetcode-cn.com/problems/network-delay-time/

/*
有 n 个网络节点，标记为 1 到 n。
给你一个列表 times，表示信号经过 有向 边的传递时间。 times[i] = (ui, vi, wi)，
其中 ui 是源节点，vi 是目标节点， wi 是一个信号从源节点传递到目标节点的时间。
现在，从某个节点 K 发出一个信号。需要多久才能使所有节点都收到信号？
如果不能使所有节点收到信号，返回 -1

Example 1:
Input:
   times=[[2,1,1],[2,3,1],[3,4,1]] n = 4 k = 2
Output:
   2

Example 2:
Input:
   times=[[1,2,1]] n=2, k=1
Output:
   1

Example 3:
Input:
   times=[[1,2,1]] n=2, k=2
Output:
   -1
*/

//单源最短路径算法: Dijkstra, 核心思想: 贪心
func NetworkDelayTime(times [][3]int, n, k int) int {
	const inf = math.MaxInt64 / 2
	g := make([][]int, n)
	for i := range g {
		g[i] = make([]int, n)
		for j := range g[i] {
			g[i][j] = inf
		}
	}
	for _, t := range times {
		x, y := t[0]-1, t[1]-1
		g[x][y] = t[2]
	}

	dist := make([]int, n)
	for i := range dist {
		dist[i] = inf
	}

	dist[k-1] = 0
	used := make([]bool, n)
	for i := 0; i < n; i++ {
		x := -1
		for y, u := range used {
			if !u && (x == -1 || dist[y] < dist[x]) {
				x = y
			}
		}
		used[x] = true
		for y, time := range g[x] {
			dist[y] = min(dist[y], dist[x]+time)
		}
	}

	var ans int
	for _, d := range dist {
		if d == inf {
			return -1
		}
		ans = max(ans, d)
	}

	return ans
}

func NetworkDelayTimeII(times [][3]int, n, k int) int {
	type edge struct{ to, time int }
	g := make([][]edge, n)
	for _, t := range times {
		x, y := t[0]-1, t[1]-1
		g[x] = append(g[x], edge{y, t[2]})
	}

	const inf int = math.MaxInt64 / 2
	dist := make([]int, n)
	for i := range dist {
		dist[i] = inf
	}
	dist[k-1] = 0
	h := &hp{{0, k - 1}}
	for h.Len() > 0 {
		p := heap.Pop(h).(pair)
		x := p.x
		if dist[x] < p.d {
			continue
		}
		for _, e := range g[x] {
			y := e.to
			if d := dist[x] + e.time; d < dist[y] {
				dist[y] = d
				heap.Push(h, pair{d, y})
			}
		}
	}

	var ans int
	for _, d := range dist {
		if d == inf {
			return -1
		}
		ans = max(ans, d)
	}
	return ans

}
