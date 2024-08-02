class ListNode {
    val: number;
    next: ListNode | null;
    prev: ListNode | null;

    constructor(val: number) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}

function arrayToListNode(nums: number[]): ListNode | null {
    if (nums.length === 0) {
        return null;
    }
    let dummy: ListNode = new ListNode(0);
    let current: ListNode = dummy;
    for (const num of nums) {
        let newNode: ListNode = new ListNode(num);
        current.next = newNode;
        newNode.prev = current;
        current = current.next;
    }
    dummy.next!.prev = null;
    return dummy.next;
}

// 示例
const arr: number[] = [1, 2, 3, 4, 5];
const listNode: ListNode | null = arrayToListNode(arr);
console.log(listNode);