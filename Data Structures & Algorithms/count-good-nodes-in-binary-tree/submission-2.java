/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int goodNodes(TreeNode root) {
        return helper(root, -101);
    }

    private int helper(TreeNode root, int maxPrevValue) {
        if (root == null)    return 0;
        int leftNum = helper(root.left, Math.max(maxPrevValue, root.val));
        int rightNum = helper(root.right, Math.max(maxPrevValue, root.val));
        if (root.val < maxPrevValue)    return leftNum + rightNum;
        return leftNum + rightNum + 1;
    }
}
