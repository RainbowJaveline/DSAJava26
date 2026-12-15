/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode[] ans = new TreeNode[1];
        helper(root , p , q , ans);
        return ans[0];
    }

    int helper(TreeNode root , TreeNode p , TreeNode q , TreeNode[] ans){
        if(root == null){
            return 0;
        }

        int left = helper(root.left , p , q , ans);
        int right = helper(root.right , p , q , ans);
        int self = root == q || root == p ? 1 : 0;
        int total = self + left + right;
        if(total == 2 && ans[0] == null){
            ans[0] = root;
        }
        return total;
    }
}