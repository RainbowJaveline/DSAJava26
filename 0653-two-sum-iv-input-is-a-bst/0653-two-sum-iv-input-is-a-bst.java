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
    public boolean findTarget(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        inorder(root , list);
        int e=list.size()-1;
        int s = 0;
        int ans = 0;
        while(s<e){
            if(list.get(s) + list.get(e) > k){
                e--;
            }else if (list.get(s) + list.get(e) < k){
                s++;
            }else{
                return true;
            }
        }
        return false;
        
    }

    public void inorder(TreeNode root , List<Integer> list){
        if(root == null) {
            return ;
        }
        inorder(root.left , list);
        list.add(root.val);
        inorder(root.right ,list);
    }
}