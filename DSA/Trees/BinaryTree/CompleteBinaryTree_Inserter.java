// Complete Binary Tree Inserter Algorithm Implementation In Java
import java.util.LinkedList;
import java.util.Queue;

public class CompleteBinaryTree_Inserter {

    // Node class for the binary tree
    public static class TreeNode {

        // Data members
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

    // CBT Inserter Class
    public static class CBTInserter {

        public TreeNode root;
        public Queue<TreeNode> q;

        // Parameterized Constructor
        public CBTInserter(TreeNode root) {

            this.root = root;
            q = new LinkedList<>();

            Queue<TreeNode> temp = new LinkedList<>();
            temp.add(root);

            while(!temp.isEmpty()) {

                TreeNode node = temp.poll();

                if(node.left != null) {
                    temp.add(node.left);
                }

                if(node.right != null) {
                    temp.add(node.right);
                }

                if(node.left == null || node.right == null) {
                    q.add(node);
                }
            }
        }

        // Insert Function
        public int insert(int val) {

            TreeNode node = new TreeNode(val);

            TreeNode parent = q.peek();

            if(parent.left == null) {
                parent.left = node;
            }
            else {
                parent.right = node;
                q.poll();
            }

            q.add(node);

            return parent.val;
        }

        // Get Root Function
        public TreeNode get_root() {
            return root;
        }
    }

    // Main function
    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);

        CBTInserter obj = new CBTInserter(root);

        System.out.println(obj.insert(5));
        System.out.println(obj.insert(6));

        TreeNode result = obj.get_root();

        System.out.println("Root: " + result.val);
    }
}
