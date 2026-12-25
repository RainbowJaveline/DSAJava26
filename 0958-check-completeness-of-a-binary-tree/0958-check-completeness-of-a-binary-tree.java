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
    public boolean isCompleteTree(TreeNode root) {
    if (root == null) {
        return true;
    }

    Queue<TreeNode> q = new ArrayDeque<>();
    boolean foundNull = false;

    q.offer(root);

    while (!q.isEmpty()) {
        TreeNode node = q.poll();

        if (node.left != null) {
            if (foundNull) {
                return false;
            }
            q.offer(node.left);
        } else {
            foundNull = true;
        }

        if (node.right != null) {
            if (foundNull) {
                return false;
            }
            q.offer(node.right);
        } else {
            foundNull = true;
        }
    }

    return true;
}
}


// class Solution {
//     boolean bool = true;
//     public boolean isCompleteTree(TreeNode root) {
//         if(root.left == null && root.right == null){
//             return true;
//         }
//         int h = height(root);
//         return helper(root , h , 1);
//     }

//     public boolean helper(TreeNode root , int height , int currHeight){
//         if(root == null) {
//             return false;
//         }

//         if(height - 1 == currHeight){
//             if(root.left == null){
//                 return false;
//             }else{
//                 return true;
//             }
//         }
        
//         boolean leftBool = helper(root.left , height , currHeight+1);
//         boolean rightBool = helper(root.right , height , currHeight+1);

//         return leftBool && rightBool;
//     }

//     public int height(TreeNode root) {
//         if(root == null) {
//             return 0;
//         }

//         int lh = height(root.left);
//         int rh = height(root.right);

//         return 1 + Math.max(lh,rh);
//     }