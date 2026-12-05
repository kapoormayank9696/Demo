// Count Good Nodes in Binary Tree Algorithm Implementation In Java

public class Count_Good_Nodes_InBinaryTree {

    // TreeNode class for the binary tree
    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        // Parameterized Constructor
        public TreeNode(int x) {
            this.val = x;
            this.left = null;
            this.right = null;
        }
    }

    // Solution class
    public static class Solution {
        int count = 0;

        // Count Good Nodes Function
        public void countGoods(TreeNode root, int currMax) {

            if(root.val >= currMax) {
                currMax = root.val;
                count++;
            }

            if(root.left != null)
                this.countGoods(root.left, currMax);

            if(root.right != null)
                this.countGoods(root.right, currMax);
        }

        // Good Nodes Function
        public int goodNodes(TreeNode root) {

            count = 0;

            if(root == null)
                return 0;

            this.countGoods(root, Integer.MIN_VALUE);

            return this.count;
        }
    }

    // Main function
    public static void main(String[] args) {

        // Creating Binary Tree
        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(1);
        root.right = new TreeNode(4);

        root.left.left = new TreeNode(3);

        root.right.left = new TreeNode(1);
        root.right.right = new TreeNode(5);

        // Creating Solution object
        Solution obj = new Solution();

        // Calling Good Nodes Function
        int result = obj.goodNodes(root);

        // Printing Result
        System.out.println("Count of Good Nodes: " + result);
    }
}
