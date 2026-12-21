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
    //Defining the Stacks
    Stack<TreeNode> asc = new Stack<>();
    Stack<TreeNode> desc = new Stack<>();
    public boolean findTarget(TreeNode root, int k) {
        if(root == null) {
            return false;
        }
        TreeNode temp = root;
        while(temp!=null) {
            asc.push(temp);
            temp = temp.left;
        }
        temp = root;
        while(temp!=null) {
            desc.push(temp);
            temp = temp.right;
        }
        TreeNode i = getSmall();
        TreeNode j = getBig();
        while ( i!=null && j!= null && !i.equals(j) && i.val<=j.val) {
            int sum = i.val + j.val;
            if( sum == k ) {
                return true;
            }else if ( sum > k ) {
                j = getBig();
            }else {
                i = getSmall();
            }
        }
        return false;
    }

    public TreeNode getSmall() {
        if(asc.isEmpty()) {
            return null;
        }
        TreeNode small = asc.pop();
        if(small.right != null){
            TreeNode right = small.right;
            while(right != null) {
                asc.push(right);
                right = right.left;
            }
        }
        return small;
    }

    public TreeNode getBig() {
        if(desc.isEmpty()) {
            return null;
        }
        TreeNode big = desc.pop();
        if(big.left != null) {
            TreeNode left = big.left;
            while(left!=null) {
                desc.push(left);
                left = left.right;
            }
        }
        return big;
    }
    
}