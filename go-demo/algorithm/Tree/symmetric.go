package Tree

/*
         1
       /   \
      2     2
     / \   / \
    3  4   4  3
   / \ /\  /\ / \
   5 67 8 8 7 6  5
*/
func IsSymmetric(root *TreeNode) bool {
	if root == nil {
		return true
	}

	return isSymmetric(root.Left, root.Right)

}

func isSymmetric(r1, r2 *TreeNode) bool {
	if r1 == nil && r2 == nil {
		return true
	}
	if r1 == nil || r2 == nil {
		return false
	}
	return r1.Val == r2.Val && isSymmetric(r1.Left, r2.Right) && isSymmetric(r1.Right, r2.Left)
}

func IsSymmetricII(root *TreeNode) bool {
	if root == nil {
		return true
	}
	if root.Left == nil && root.Right == nil {
		return true
	}
	if root.Left == nil || root.Right == nil {
		return false
	}
	var s []*TreeNode
	s = append(s, root.Left, root.Right)

	for len(s) != 0 {
		p, q := s[0], s[1]
		s = s[2:]
		if p == nil && q == nil {
			continue
		}
		if p == nil || q == nil {
			return false
		}
		if p.Val != q.Val {
			return false
		}
		/*
		          1
		       /    \
		      2      2
		     / \    / \
		    3  4    4  3
		   / \ /\  /\ / \
		   5 67 8 8 7 6  5
		*/
		s = append(s, p.Left, q.Right, p.Right, q.Left)
	}
	return true
}
