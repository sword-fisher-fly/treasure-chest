package Graph

//https://leetcode-cn.com/problems/course-schedule-ii/

// 拓扑排序法
// 假设休课程A前必须先休课程B，则用有向边B->A表示
// [u,v] 表示有向边u->v

// 有点问题？？
func FindOrder(numCourses int, prerequisites [][2]int) []int {
	edges := make(map[int][]int, numCourses)

	visited := make(map[int]int, numCourses)
	result := make([]int, 0) // 模拟栈
	valid := true            // 判断有向图是否有环

	for _, v := range prerequisites {
		edges[v[1]] = append(edges[v[1]], v[0])
	}

	for i := 0; i < numCourses && valid; i++ {
		if visited[i] == 0 {
			dfsCourse(i, visited, edges, &result, &valid)
		}
	}

	if !valid {
		return []int{}
	}

	return result
}

func dfsCourse(u int, visited map[int]int, edges map[int][]int, result *[]int, valid *bool) {
	visited[u] = 1

	if edge, ok := edges[u]; ok {
		for _, v := range edge {
			// 未搜索
			val := visited[v]
			if val == 0 {
				dfsCourse(v, visited, edges, result, valid)
				if !*valid {
					return
				}
			} else if val == 1 {
				*valid = false
				return
			}
			// 已完成
			visited[u] = 2
			*result = append(*result, u)
		}
	}
}

func FindOrderII(numCourses int, prerequisites [][2]int) []int {

	var (
		edges   = make([][]int, numCourses)
		visited = make([]int, numCourses)
		result  []int
		valid   bool = true
		dfs     func(u int)
	)

	dfs = func(u int) {
		visited[u] = 1
		for _, v := range edges[u] {
			if visited[v] == 0 {
				dfs(v)
				if !valid {
					return
				}
			} else if visited[v] == 1 {
				valid = false
				return
			}
		}
		visited[u] = 2
		result = append(result, u)
	}

	for _, info := range prerequisites {
		edges[info[1]] = append(edges[info[1]], info[0])
	}

	for i := 0; i < numCourses && valid; i++ {
		if visited[i] == 0 {
			dfs(i)
		}
	}
	if !valid {
		return []int{}
	}
	for i := 0; i < len(result)/2; i++ {
		result[i], result[numCourses-i-1] = result[numCourses-i-1], result[i]
	}
	return result
}

func FindOrderBFS(numCourses int, prerequisites [][2]int) []int {
	//有向图
	edges := make(map[int][]int)
	//每个节点入度
	indeg := make(map[int]int)
	var result []int

	for _, v := range prerequisites {
		edges[v[1]] = append(edges[v[1]], v[0])
		indeg[v[0]]++
	}

	var queue []int
	for i := 0; i < numCourses; i++ {
		if indeg[i] == 0 {
			queue = append(queue, i)
		}
	}

	// 依次寻找入度为0的课程，也即是没有前置依赖需求的课程或已满足前置依赖课程
	for len(queue) != 0 {
		u := queue[0]
		queue = queue[1:]
		result = append(result, u)
		for _, v := range edges[u] {
			indeg[v]--
			if indeg[v] == 0 {
				queue = append(queue, v)
			}
		}
	}

	if len(result) != numCourses {
		return []int{}
	}

	return result

}
