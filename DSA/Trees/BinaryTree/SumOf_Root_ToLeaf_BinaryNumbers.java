// Sum of Root To Leaf Binary Numbers Algorithm Implement in a Java

public class SumOf_Root_ToLeaf_BinaryNumbers {
    
    // TreeNode Class
    public static class TreeNode {
        // Public Specifiers
        public int val;
        public TreeNode left;
        public TreeNode right;

        // Parameterized Constructor
        public TreeNode(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }

    // Binary Tree Class
    public static class BinaryTree {
        public int index = -1;

        // Build Tree Function 
        public TreeNode buildTree(int[] arr) {
            if(index >= 0 && index < arr.length && arr[index] == -1) {
                return null;
            }
            index++;
            TreeNode root = new TreeNode(arr[index]);
            root.left = buildTree(arr);
            root.right = buildTree(arr);
            return root;
        }

        // Sum of Root To Leaf Binary Numbers Function
        public int sumRootToLeaf(TreeNode root) {
            return dfs(root, 0);
        }

        // Depth-First Search
        private int dfs(TreeNode node, int currentSum) {
            if (node == null) {
                return 0;
            }

            currentSum = (currentSum << 1) | node.val;

            if (node.left == null && node.right == null) {
                return currentSum;
            }

            return dfs(node.left, currentSum) + dfs(node.right, currentSum);
        }

        // Print Tree Function
        public void printTree(TreeNode root) {
            if (root == null) {
                return;
            }
            System.out.print(root.val + " ");
            printTree(root.left);
            printTree(root.right);
        }
    }

    // Main function
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        int[] arr = {1, 0, 0, -1, -1, 1, -1, -1, 1, -1, -1};
        TreeNode root = tree.buildTree(arr);
        tree.printTree(root);
        System.out.println();
        System.out.println("Sum of Root To Leaf Binary Numbers: " + tree.sumRootToLeaf(root));
    }
}
