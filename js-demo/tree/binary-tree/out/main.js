"use strict";
var TreeNode = /** @class */ (function () {
    function TreeNode(val, left, right) {
        this.val = (val === undefined ? 0 : val);
        this.left = (left === undefined ? null : left);
        this.right = (right === undefined ? null : right);
    }
    return TreeNode;
}());
function sortedArrayToBST(nums) {
    if (nums.length === 0) {
        return null;
    }
    var mid = Math.floor(nums.length / 2);
    var node = new TreeNode(nums[mid]);
    node.left = sortedArrayToBST(nums.slice(0, mid));
    node.right = sortedArrayToBST(nums.slice(mid + 1));
    return node;
}
// 示例
var arr = [-10, -3, 0, 5, 9];
var bst = sortedArrayToBST(arr);
console.log(bst);
