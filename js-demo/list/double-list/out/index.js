"use strict";
var ListNode = /** @class */ (function () {
    function ListNode(val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
    return ListNode;
}());
function arrayToListNode(nums) {
    if (nums.length === 0) {
        return null;
    }
    var dummy = new ListNode(0);
    var current = dummy;
    for (var _i = 0, nums_1 = nums; _i < nums_1.length; _i++) {
        var num = nums_1[_i];
        var newNode = new ListNode(num);
        current.next = newNode;
        newNode.prev = current;
        current = current.next;
    }
    dummy.next.prev = null;
    return dummy.next;
}
// 示例
var arr = [1, 2, 3, 4, 5];
var listNode = arrayToListNode(arr);
console.log(listNode);
