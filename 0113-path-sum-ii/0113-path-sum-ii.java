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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if(root == null) {
            return new ArrayList<>();
        }
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        helper(root , targetSum , 0 , temp , ans);
        return ans;
    }

    public void helper(TreeNode root , int targetSum , int sum , List<Integer> temp, List<List<Integer>> ans) {
        if(root == null){
            return;
        }
        sum += root.val;
        temp.add(root.val);
        if(root.left == null && root.right == null){
            if(sum == targetSum){
                ans.add(new ArrayList<>(temp));
            }
            temp.removeLast();
            return;
        }

        helper(root.left , targetSum , sum , temp , ans);
        helper(root.right , targetSum , sum , temp , ans);
        temp.removeLast();
        return;
    }
}