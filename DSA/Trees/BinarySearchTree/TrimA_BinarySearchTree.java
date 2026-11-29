// Trim a Binary Search Tree Algorithm Implementation In Java
public class TrimA_BinarySearchTree {
    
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

        // Function Of Trim BST
        public TreeNode trimBST(TreeNode root, int low, int high) {
            if(root == null) {
                return null;
            }
            
            if(root.val < low) {
                return trimBST(root.right, low, high);
            }
            if(root.val > high) {
                return trimBST(root.left, low, high);
            }
            // Recursion Function
            root.left = trimBST(root.left,low, high);
            root.right = trimBST(root.right,low, high);
            return root;
        }
    }

    // Main function
    public static void main(String[] args) {
        Solution sol = new Solution();

        TreeNode root = null;

        // Insert nodes into BST
        root = sol.insert(root, 3);
        root = sol.insert(root, 0);
        root = sol.insert(root, 4);
        root = sol.insert(root, 2);
        root = sol.insert(root, 1);

        // Original BST
        System.out.print("Original BST Preorder: ");
        sol.printPreOrder(root);

        // Trim BST
        int low = 1;
        int high = 3;

        TreeNode result = sol.trimBST(root, low, high);

        // Trimmed BST
        System.out.print("\n\nTrimmed BST Preorder: ");
        sol.printPreOrder(result);
    }
}
