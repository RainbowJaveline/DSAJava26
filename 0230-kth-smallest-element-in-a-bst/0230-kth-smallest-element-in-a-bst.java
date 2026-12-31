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
    List<Integer> listNum = new ArrayList<>();
    int idx = 0;
    public int kthSmallest(TreeNode root, int k) {
        if(root == null){
            return 0;
        }        
        int leftAns = kthSmallest(root.left , k);
        idx+=1;
        if(k == idx){
            return root.val;
        }
        int rightAns = kthSmallest(root.right , k);
        return leftAns>0 ? leftAns : rightAns;
    }
}