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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> answer = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        if(root == null){
            return new ArrayList<>();
        }
        q.offer(root);
        while(!q.isEmpty()){
            int size = q.size();
            double avg = 0;
            double sum = 0;
            // double count = 0;
            for(int i=0 ; i<size ; i++){
                TreeNode node = q.poll();
                sum += node.val;
                // count++;
                if(node.left != null){
                    q.offer(node.left);
                }
                if(node.right!=null){
                    q.offer(node.right);
                }
            }
            avg = (sum) / size;
            answer.add(avg);
        }

        return answer;
    }
}