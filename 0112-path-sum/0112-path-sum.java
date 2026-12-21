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
    boolean res = false;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) {
            return false;
        }
        helper(root , targetSum , 0);
        return res;
    }
    public void helper(TreeNode root , int targetSum , int sum) {
        if(root == null) return;
        sum += root.val;
        if(root.left == null && root.right == null){
            if(targetSum == sum){
                res = true;
            }
            return;
        }

        helper(root.left , targetSum , sum);
        helper(root.right , targetSum , sum);

        return;
    }
}