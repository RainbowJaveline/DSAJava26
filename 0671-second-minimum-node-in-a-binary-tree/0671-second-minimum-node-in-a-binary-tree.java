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
    private int minVal;
    private long secondSmall = Long.MAX_VALUE;

    public int findSecondMinimumValue(TreeNode root) {
        if (root == null) return -1;
        minVal = root.val;
        helper(root);
        return secondSmall == Long.MAX_VALUE ? -1 : (int) secondSmall;
    }

    private void helper(TreeNode node) {
        if (node == null) return;

        // If this node is strictly greater than the global minimum,
        // it's a valid candidate. We don't need to check its children
        // because they are guaranteed to be >= node.val.
        if (node.val > minVal) {
            secondSmall = Math.min(secondSmall, node.val);
            return;
        }

        // Otherwise, node.val == minVal, so keep searching both subtrees.
        helper(node.left);
        helper(node.right);
    }
}