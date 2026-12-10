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
            TreeNode successor = root.right; //Go to right subtree
            
            while (successor.left != null) {
                successor = successor.left; //Find the in-order successor in right subtree
            }

            root.val = successor.val; //Copy its value up to replace the deleted node's value

            //Delete the original successor from the right subtree
            root.right = deleteNode(root.right, successor.val); 
            
        }

        return root;
    }
}

// Recursion 
// Time Complexity: O(h)
// Space Complexity: O(h)

// h = height of given binary search tree

// Case 3 code logic 
            // We need a replacement value that keeps the BST valid:
            //   - Must be LARGER than everything in the left subtree
            //   - Must be SMALLER than everything in the right subtree
            //
            // The PERFECT candidate is the IN-ORDER SUCCESSOR:
            // the SMALLEST value in the RIGHT subtree.
            // Find it by going right once, then as far left as possible.
            //
            // Example — deleting 5:
            //       5          →        6
            //      / \                 / \
            //     3   8              3   8
            //        / \                  \
            //       6   9                  9
            //       ↑
            //   successor (smallest in right subtree)
            //
            // Step 1: Find the in-order successor (leftmost node in right subtree)
            // Step 2: Copy its value up to replace the deleted node's value
            // Step 3: Delete the original successor from the right subtree
            //         (it's now a duplicate and guaranteed to be easy to delete
            //          since the leftmost node has no left child)
            // ---------------------------------------------------