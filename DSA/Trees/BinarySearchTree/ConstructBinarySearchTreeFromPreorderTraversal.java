// Construct Binary Search Tree from Preorder Traversal Algorithm Implementation In Java

public class ConstructBinarySearchTreeFromPreorderTraversal {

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

        // Build Tree Function
        public TreeNode buildTree(TreeNode root, int val) {

            if(root == null) {
                return new TreeNode(val);
            }

            if(val < root.val) {
                root.left = buildTree(root.left, val);
            }

            if(root.val < val) {
                root.right = buildTree(root.right, val);
            }

            return root;
        }

        // BST From Pre-Order Function
        public TreeNode bstFromPreorder(int[] preorder) {

            TreeNode root = null;

            for(int num : preorder) {
                root = buildTree(root, num);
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
    }

    // Main function
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] preorder = {8, 5, 1, 7, 10, 12};

        // Construct BST from Preorder
        TreeNode root = sol.bstFromPreorder(preorder);

        // Print BST Preorder
        System.out.print("BST Preorder Traversal: ");
        sol.printPreOrder(root);
    }
}
