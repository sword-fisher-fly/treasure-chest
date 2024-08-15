package Classic

import (
	"fmt"
	"sync"
)

//https://flaviocopes.com/golang-data-structure-graph/
type Item byte

type GraphNode struct {
	Value Item
}
type Graph struct {
	mu    sync.RWMutex
	nodes []*GraphNode
	edges map[GraphNode][]*GraphNode
}

func (n *GraphNode) String() string {
	return fmt.Sprintf("%c", n.Value)
}

func (g *Graph) AddNode(n *GraphNode) {
	g.mu.Lock()
	defer g.mu.Unlock()
	g.nodes = append(g.nodes, n)
}

func (g *Graph) AddEdge(n1, n2 *GraphNode) {
	g.mu.Lock()
	defer g.mu.Unlock()
	if g.edges == nil {
		g.edges = make(map[GraphNode][]*GraphNode)
	}
	g.edges[*n1] = append(g.edges[*n1], n2)
	g.edges[*n2] = append(g.edges[*n2], n1)
}

func (g *Graph) String() string {
	g.mu.Lock()
	defer g.mu.Unlock()
	var s string
	for i := 0; i < len(g.nodes); i++ {
		s += g.nodes[i].String()+"->"

		near := g.edges[*g.nodes[i]]
		for j :=0; j < len(near); j++ {
			s += near[j].String() + "->"
		}
		s = s[:len(s)-2]
		s += "\n"
	}
	return s
}














//https://leetcode.wang/leetcode-207-Course-Schedule.html
