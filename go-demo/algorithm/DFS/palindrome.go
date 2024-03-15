package DFS

func Partition(s string) [][]string {
	ret := [][]string{}
	path := []string{}
	dfsPartition(s, path, &ret, 0)
	return ret
}

func dfsPartition(s string, path []string, ret *[][]string, start int) {
	if start == len(s) {
		tmp := make([]string, len(path))
		copy(tmp, path)
		*ret = append(*ret, tmp)
		return
	}

	for i := start; i < len(s); i++ {
		if isPanlindrome(s, start, i) {
			path = append(path, s[start:i+1])
			dfsPartition(s, path, ret, i+1)
			path = path[:len(path)-1]
		}
	}
}

func isPanlindrome(s string, start, end int) bool {
	for start < end && s[start] == s[end] {
		start++
		end--
	}
	return start >= end
}

func PartitionII(s string) [][]string {
	n := len(s)
	p := make([][]bool, n)
	for i := range p {
		p[i] = make([]bool, n)
	}
	for i := n - 1; i >= 0; i-- {
		for j := i; j < n; j++ {
			p[i][j] = s[i] == s[j] && ((j-i < 2) || p[i+1][j-1])
		}
	}
	sub_palins := make([][][]string, n)
	for i := range sub_palins {
		sub_palins[i] = make([][]string, 0)
	}
	for i := n - 1; i >= 0; i-- {
		for j := i; j < n; j++ {
			if p[i][j] {
				palindrome := s[i : j+1]
				if j+1 < n {
					for _, v := range sub_palins[j+1] {
						v = append(v, palindrome)
						sub_palins[i] = append(sub_palins[i], v)
					}
				} else {
					sub_palins[i] = append(sub_palins[i], []string{palindrome})
				}
			}
		}
	}
	return sub_palins[0]
}
