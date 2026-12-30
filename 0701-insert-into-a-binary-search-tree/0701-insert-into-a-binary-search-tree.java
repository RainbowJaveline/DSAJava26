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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) {
            return new TreeNode(val);
        }
        TreeNode node = helper(root , val );
        if(node.val > val) {
            node.left = new TreeNode(val);
            return root;
        }else{
            node.right = new TreeNode(val);
            return root;
        }
    }

    public TreeNode helper(TreeNode root , int val) {
        if(root.val > val && root.left == null){
            return root;
        }
        if(root.val < val && root.right == null) {
            return root;
        }
        if(root.val < val) {
            return helper(root.right , val);
        }else {
            return helper(root.left , val);
        }
    }
}