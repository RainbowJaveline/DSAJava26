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
    TreeNode wrong1 = null;
    TreeNode wrong2 = null;
    TreeNode wrong21 = null;
    TreeNode wrong22 = null;
    TreeNode prev = null;
    public void recoverTree(TreeNode root) {
        inorder(root);
        if(wrong1 != null && wrong2 != null && wrong21 != null && wrong22 != null){
                int temp = wrong1.val;
                wrong1.val = wrong22.val;
                wrong22.val = temp;
        }else if( wrong1 != null && wrong2 != null) {
            int temp = wrong1.val;
            wrong1.val = wrong2.val;
            wrong2.val = temp;
        }
    }

    public void inorder(TreeNode root){
        if(root == null){
            return;
        }
        inorder(root.left);
        if(prev == null){
            prev = root;
        }else{
            if(prev.val >= root.val && wrong1 == null && wrong2 == null){
                wrong1 = prev;
                wrong2 = root;
            }else if ( prev.val >= root.val && wrong1 != null && wrong2 != null){
                wrong21 = prev;
                wrong22 = root;
            }
            prev = root;
        }
        inorder(root.right);
    }
}