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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
         if(root == null){
            return new ArrayList<>();
        }
        List<List<Integer>> answer = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int leftToRight = 1;
        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> temp = new ArrayList<>(size);
            int first = 0;
            int last = size - 1;
            while(size--!=0){
                TreeNode node = q.poll();
                
                if(leftToRight == 1){
                    temp.addLast(node.val);
                }else{
                    temp.addFirst(node.val);
                }
                
                if(node.left != null){
                    q.offer(node.left);
                }
                if(node.right != null){
                    q.offer(node.right);
                }
    
            }
            answer.add(temp);
            leftToRight = 1 - leftToRight; 
        }
        return answer;
    }
}