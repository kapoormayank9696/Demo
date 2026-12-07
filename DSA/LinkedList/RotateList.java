// Rotate List Algorithm Implementation in Java
public class RotateList {

    // Linked List Class
    public static class ListNode {
        public int val;
        public ListNode next;

        // Parameterized Constructor
        public ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // Solution class
    public static class Solution {
        public ListNode head = null;

        // Build Linked List
        public ListNode buildLinkedList(int val) {
            ListNode newNode = new ListNode(val);
            if (head == null) {
                head = newNode;
            } else {
                ListNode current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newNode;
            }
            return head;
        }
        
        // Rotate Linked List
        public ListNode rotateRight(ListNode head, int k) {
            if(head == null || head.next == null || k == 0) {
                return head;
            }
            int size = 0;
            ListNode current = head;
            while(current != null) {
                size++;
                current = current.next;
            }

            k = k % size;
            while(k > 0) {
                ListNode temp = head;
                ListNode prev = null;

                while(temp.next != null) {
                    prev = temp;
                    temp = temp.next;
                }
                if (prev != null) {
                    prev.next = null;
                }
                temp.next = head;
                head = temp;
                k--;
            }
            
            return head;
        }

        // Print Linked List
        public void printLinkedList() {
            ListNode current = head;
            while (current != null) {
                System.out.print(current.val + " -> ");
                current = current.next;
            }
            System.out.println(" null");
        }
    }

    // Main function
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] values = {1, 2, 3, 4, 5};
        for (int val : values) {
            solution.buildLinkedList(val);
        }

        System.out.print("Original Linked List: ");
        solution.printLinkedList();

        int k = 2;
        ListNode rotatedHead = solution.rotateRight(solution.head, k);

        System.out.print("Rotated Linked List by " + k + " positions: ");
        solution.head = rotatedHead; // Update the head to the new rotated head
        solution.printLinkedList();
    }
}

