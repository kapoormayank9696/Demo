// Add One Row to Tree Algorithm Implementation In Java
public class Add_OneRowToTree {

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
        
        // Build Tree Function
        public TreeNode buildTree(TreeNode root, int val, int depth) {
            if(root == null){
                return null;
            }
            if(depth == 1) {
                TreeNode left = new TreeNode(val);
                TreeNode right = new TreeNode(val);

                left.left = root.left;
                right.right = root.right;
                root.left = left;
                root.right = right;
                
                return root;
            }

            // Recursive Function
            root.left = buildTree(root.left,val,depth-1);
            root.right = buildTree(root.right,val,depth-1);
            return root;
        }

        // Add One Row Function
        public TreeNode addOneRow(TreeNode root, int val, int depth) {
            if(depth == 1) {
                TreeNode node = new TreeNode(val);
                node.left = root;
                return node;
            }
        
            return buildTree(root,val,depth-1);
        }

        // In-order Traversal Function
        public void printInOrder(TreeNode root) {
            if(root == null) {
                return;
            }

            printInOrder(root.left);
            System.out.print(root.val + " ");
            printInOrder(root.right);
        }
    }

    // Main Function
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(1);
        root.right.left = new TreeNode(5);

        Solution solution = new Solution();
        int val = 1;
        int depth = 2;

        TreeNode modifiedRoot = solution.addOneRow(root, val, depth);

        // Print the modified tree (in-order traversal)
        System.out.print("In-order Traversal of Modified Tree: ");
        solution.printInOrder(modifiedRoot);
    }
}
