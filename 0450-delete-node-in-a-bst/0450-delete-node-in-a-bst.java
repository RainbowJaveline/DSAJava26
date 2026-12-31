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
    TreeNode delNode = null;

    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode dummyNode = root;
        delNode = null;
        TreeNode parentNode = search(root,key , null);
        if (delNode == null) {
            return root;
        }

        // Case 1 & 2: Node has zero or one child
        if (delNode.left == null || delNode.right == null) {

            TreeNode child = (delNode.left != null)
                    ? delNode.left
                    : delNode.right;

            // Deleting the root
            if (parentNode == null) {
                return child;
            }

            // Connect parent to child
            if (parentNode.left == delNode) {
                parentNode.left = child;
            } else {
                parentNode.right = child;
            }
        }
        // Case 3: Node has two children
        else {
            TreeNode successorParent = delNode;
            TreeNode successor = delNode.right;

            // Find inorder successor
            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            // Replace deleted node's value
            delNode.val = successor.val;

            // Remove successor from its original position
            if (successorParent.left == successor) {
                successorParent.left = successor.right;
            } else {
                successorParent.right = successor.right;
                }
            }
        return root;
    }

    public TreeNode search(TreeNode root, int key, TreeNode parentNode) {
        if (root == null) {
            return null;
        }

        if (root.val == key) {
            delNode = root;
            return parentNode;
        } else if (root.val > key) {
            return search(root.left, key, root);
        } else {
            return search(root.right, key, root);
        }
    }
}