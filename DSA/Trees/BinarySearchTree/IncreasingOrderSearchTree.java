// Increasing Order Search Tree Algorithm Implementation In Java
public class IncreasingOrderSearchTree {

    // Node class for the binary tree
    public static class TreeNode {

        // Data members
        public int val;
        public TreeNode left;
        public TreeNode right;

        // Parameterized Constructor
        TreeNode(int x) {
            this.val = x;
            this.left = null;
            this.right = null;
        }
    }

    // Solution class
    public static class Solution {

        // Function to insert the nodes in the binary tree
        public TreeNode insert(TreeNode root, int val) {

            if (root == null) {
                return new TreeNode(val);
            }

            // Left Subtree
            if (val < root.val) {
                root.left = insert(root.left, val);
            }

            // Right Subtree
            else {
                root.right = insert(root.right, val);
            }

            return root;
        }

        // Function to print the binary tree pre order
        public void printPreOrder(TreeNode root) {

            if (root != null) {
                System.out.print(root.val + " ");
                printPreOrder(root.left);
                printPreOrder(root.right);
            }
        }

        // Helper Function Of Increasing BST
        public TreeNode increasingBST(TreeNode root, TreeNode tail) {

            if (root == null) return tail;

            TreeNode node = increasingBST(root.left, root);

            root.left = null;

            root.right = increasingBST(root.right, tail);

            return node;
        }

        // Function Of Increasing BST
        public TreeNode increasingBST(TreeNode root) {
            return increasingBST(root, null);
        }
    }

    // Main function
    public static void main(String[] args) {

        Solution sol = new Solution();

        TreeNode root = null;

        // Insert nodes into BST
        root = sol.insert(root, 5);
        root = sol.insert(root, 3);
        root = sol.insert(root, 6);
        root = sol.insert(root, 2);
        root = sol.insert(root, 4);
        root = sol.insert(root, 8);
        root = sol.insert(root, 1);
        root = sol.insert(root, 7);
        root = sol.insert(root, 9);

        // Original BST
        System.out.print("Original BST Preorder:");
        sol.printPreOrder(root);

        // Increasing Order BST
        TreeNode result = sol.increasingBST(root);

        System.out.print("\n\nIncreasing Order BST Preorder:");
        sol.printPreOrder(result);
    }
}