package Str

import (
	"bytes"
	"strings"
)

func CleanPath(path string) string {
	if len(path) == 0 {
		return "."
	}
	rooted := path[0] == '/'
	stack := []string{}
	if rooted {
		path = path[1:]
	}
	if len(path) > 0 {
		if path[len(path)-1] == '/' {
			path = path[:len(path)-1]
		}
	}

	for {
		idx := strings.IndexByte(path, '/')
		if idx < 0 {
			if path != ".." && path != "." {
				stack = append(stack, path)
			}
			if path == ".." {
				if rooted {
					if len(stack) > 0 {
						stack = stack[:len(stack)-1]
					}
				} else {
					if len(stack) == 0 {
						stack = append(stack, path)
					} else {
						if stack[len(stack)-1] != ".." {
							stack = stack[:len(stack)-1]
						}
					}
				}
			}
			break
		}
		if path[:idx] == ".." {
			if rooted {
				if len(stack) > 0 {
					stack = stack[:len(stack)-1]
				}
			} else {
				if len(stack) == 0 {
					stack = append(stack, path[:idx])
				} else {
					if stack[len(stack)-1] != ".." {
						stack = stack[:len(stack)-1]
					} else {
						stack = append(stack, path[:idx])
					}
				}
			}
		} else if path[:idx] == "." || path[:idx] == "" || path[:idx] == "/" {

		} else {
			stack = append(stack, path[:idx])
		}
		path = path[idx+1:]
	}
	if rooted {
		return "/" + strings.Join(stack, "/")
	}
	return strings.Join(stack, "/")
}

func CleanPathII(path string) string {
	if len(path) == 0 {
		return "."
	}
	stack := []string{}
	rooted := path[0] == '/'
	if path[len(path)-1] == '/' {
		path = path[:len(path)-1]
	}
	start, end := 0, len(path)
	if rooted {
		start = 1
		for i := 1; start < end && i < end; {
			if i+1 < end && path[i] == '.' && path[i+1] == '/' {
				start = i + 2
				i = i + 2
			} else if i+1 < end && path[i] == '.' && path[i+1] == '.' {
				if len(stack) > 0 {
					stack = stack[:len(stack)-1]
				}
				start = i + 3
				i = i + 3
			} else if path[i] == '/' {
				if path[start:i] != "" {
					stack = append(stack, path[start:i])
				}
				start = i + 1
				i++
			} else {
				i++
				if i == end && path[start:] != "." {
					stack = append(stack, path[start:])
				}
			}
		}
	} else {
		for i := 0; start < end && i < end; {
			if i+1 < end && path[i] == '.' && path[i+1] == '/' {
				start = i + 2
				i = i + 2
			} else if i+1 < end && path[i] == '.' && path[i+1] == '.' {
				if len(stack) > 0 {
					if stack[len(stack)-1] != ".." {
						stack = stack[:len(stack)-1]
					} else {
						stack = append(stack, "..")
					}
				} else {
					stack = append(stack, "..")
				}
				start = i + 3
				i = i + 3
			} else if path[i] == '/' {
				if path[start:i] != "" {
					stack = append(stack, path[start:i])
				}
				start = i + 1
				i++
			} else {
				i++
				if i == end && path[start:] != "." {
					stack = append(stack, path[start:])
				}
			}
		}
	}
	if rooted {
		return "/" + strings.Join(stack, "/")
	}
	return strings.Join(stack, "/")
}

//
//func CleanPathIII(p string) string {
//	return path.Clean(p)
//}

func CleanPathIII(p string) string {
	if len(p) == 0 {
		return "."
	}
	out := make([]byte, 0, len(p))
	rooted := p[0] == '/'
	r, n := 0, len(p)
	if rooted {
		out = append(out, '/')
		r++
	}
	for r < n {
		switch {
		case p[r] == '/':
			if len(out) > 0 && out[len(out)-1] != '/' && r != n-1 {
				out =append(out, '/')
			}
			r++
		case p[r] == '.' && (r+1 == n || p[r+1] == '/'):
			r++
		case p[r] == '.' && p[r+1] == '.' && (r+2 == n || p[r+2] == '/'):
			r += 2
			if !rooted {
				if len(out) == 0 {
					out = append(out, '.', '.')
				} else {
					if i := bytes.LastIndexByte(out[:len(out)-1], '/'); i > 0 && out[i+1] != '.' {
						out = out[:i]
					} else {
						out = append(out, '.', '.')
					}
				}
			} else {
				if len(out) > 1 {
					if i := bytes.LastIndexByte(out[:len(out)-1], '/'); i > 0 {
						out = out[:i]
					}
				}
			}

		default:
			for ; r < n && p[r] != '/'; r++ {
				out = append(out, p[r])
			}
		}
	}
	if len(out)>1 && out[len(out)-1] == '/' {
		return string(out[:len(out)-1])
	}
	return string(out)
}
