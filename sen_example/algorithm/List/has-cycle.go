package List

//https://leetcode-cn.com/problems/linked-list-cycle-ii/solution/huan-xing-lian-biao-ii-by-leetcode-solution/

func DetectCycle(head *ListNode) *ListNode {
	visited := make(map[*ListNode]struct{})
	for head != nil {
		if _, ok := visited[head]; ok {
			return head
		}
		visited[head] = struct{}{}
		head = head.Next
	}
	return nil
}

// a: 链表头到环入口点的节点数
// b: 环入口到相遇点的节点数
// c: 相遇点到环入口的节点数
// r: 环内节点数
// L: 链表节点数
// r=b+c L=a+b+c
// 慢指针: s = a+b
// 快指针:2s = s+n*r
// a+b=n*r=(n-1)*r+r  r=b+c
//a = (n -1)*r +c
func DetectCycleII(head *ListNode) *ListNode {
	slow, fast := head, head
	for fast != nil && fast.Next != nil {
		slow = slow.Next
		fast = fast.Next.Next
		if slow == fast {
			for head != slow {
				head = head.Next
				slow = slow.Next
			}
			return head
		}
	}

	return nil
}
