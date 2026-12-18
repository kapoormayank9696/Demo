// LeetCode Problem 1351 : Count Negative Numbers in a Sorted Matrix
public class Solution1351 {
    
    // Count Negatives Function
    public static int countNegatives(int[][] grid) {
        int count = 0;
        for(int[] nums : grid) {
            for(int num : nums) {
                if(num < 0) {
                    count++;
                }
            }
        }
        return count;
    }

    // Main function
    public static void main(String[] args) {
        int[][] grid = {
            {4,3,2,-1},
            {3,2,1,-1},
            {1,1,-1,-2},
            {-1,-1,-2,-3}
        };

        System.out.println("Print 2d Matrix: ");
        for(int[] nums : grid) {
            for(int num : nums) {
                System.out.print(num+" ");
            }
            System.out.print("\n");
        }
        System.out.println("\nCount Number of negative numbers from Grid (2d Matrix): "+countNegatives(grid));
    }
}
