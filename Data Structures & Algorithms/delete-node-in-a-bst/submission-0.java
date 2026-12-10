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
    public TreeNode deleteNode(TreeNode root, int key) {

        // Base case: key does not exist
        if (root == null) {
            return null;
        }

        // Search the left subtree
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }

        // Search the right subtree
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }

        // Found the node to delete
        else {
            // Case 1: No left child
            if (root.left == null) {
                return root.right;
            }

            // Case 2: No right child
            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children
            TreeNode successor = root.right;
            
            // Find the smallest node in a subtree
            while (successor.left != null) {
                successor = successor.left;
            }

            root.val = successor.val;

            root.right = deleteNode(root.right, successor.val);
        }

        return root;
    }
}

// Recursion 
// Time Complexity: O(h)
// Space Complexity: O(h)

// h = height of given binary search tree