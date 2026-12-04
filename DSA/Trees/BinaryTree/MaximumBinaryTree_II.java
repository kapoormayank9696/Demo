// Maximum Binary Tree II Algorithm Implementation In Java
public class MaximumBinaryTree_II {
    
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

        // Insert Into Max Tree Function
        public TreeNode insertIntoMaxTree(TreeNode root, int val) {
            if(root == null) {
                return new TreeNode(val);
            }
            
            if(val > root.val) {
                TreeNode node = new TreeNode(val);
                node.left = root;
                return node;
            }
            
            root.right = insertIntoMaxTree(root.right,val);
            return root;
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

    // Main function
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(2);

        Solution solution = new Solution();
        
        int val = 5;
        TreeNode updatedRoot = solution.insertIntoMaxTree(root, val);
        
        System.out.print("In-order Traversal of the Updated Max Tree: ");
        solution.printInOrder(updatedRoot);
    }
}
