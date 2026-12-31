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
class BSTIterator {
    List<Integer> listNum;
    int idx;
    public void inorder(TreeNode root) {
        if(root == null){
            return;
        }        
        inorder(root.left);
        listNum.add(root.val);
        inorder(root.right);
    }
    public BSTIterator(TreeNode root) {
        listNum = new ArrayList<>();
        idx = -1;
        inorder(root);
    }
    
    public int next() {
        idx+=1;
        int num =listNum.get(idx);
        return num;
    }
    
    public boolean hasNext() {
        if(idx + 1 < listNum.size()) {
            return true;
        }else{
            return false;
        }
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */