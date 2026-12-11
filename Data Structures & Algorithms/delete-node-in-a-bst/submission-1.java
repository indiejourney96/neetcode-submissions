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

        TreeNode parent = null;
        TreeNode current = root;

        // Step 1: Search for the node to delete
        while (current != null && current.val != key) {
            parent = current;

            if (key < current.val) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        // Key does not exist
        if (current == null) {
            return root;
        }

        // Step 2: Handle node with two children
        if (current.left != null && current.right != null) {

            // Find inorder successor (smallest node in right subtree)
            TreeNode successorParent = current;
            TreeNode successor = current.right;

            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            // Replace current value with successor value
            current.val = successor.val;

            // Now delete the successor instead
            parent = successorParent;
            current = successor;
        }

        // Step 3: Handle node with zero or one child
        TreeNode child;

        if (current.left != null) {
            child = current.left;
        } else {
            child = current.right;
        }

        // Step 4: Reconnect the parent to the child
        if (parent == null) {
            return child;
        }

        if (parent.left == current) {
            parent.left = child;
        } else {
            parent.right = child;
        }

        return root;
    }
}

// Iterative 
// Time Complexity: O(h)
// Space Complexity: O(1)