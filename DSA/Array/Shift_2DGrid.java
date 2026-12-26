// Shift 2D Grid Algorithm Implementation In Java

import java.util.ArrayList;
import java.util.List;
public class Shift_2DGrid {

    // Shift Grid Function
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        List<List<Integer>> result = new ArrayList<>();
        while(k > 0) {
            int last = grid[m-1][n-1];
            for(int i=m-1; i>=0; i--) {
                for(int j=n-1; j>=0; j--) {
                    if(i ==0 && j==0) {
                        grid[i][j] = last;
                    } else if(j == 0) {
                        grid[i][j] = grid[i-1][n-1];
                    }
                    else {
                        grid[i][j] = grid[i][j-1];
                    }
                }
            }
            k--;
        }

        for(int i=0;i<m;i++) {
            List<Integer> list = new ArrayList<>();
            for(int j=0;j<n;j++) {
                list.add(grid[i][j]);
            }
            result.add(list);
        }
        return result;
    }

    // Main function
    public static void main(String[] args) {
        int[][] grid = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        System.out.println("Before Shifted Array Elements: ");
        for(int[] nums : grid) {
            for(int num : nums) {
                System.out.print(num+" ");
            }
            System.out.print("\n");
        }

        System.out.println("After Shifted Array Elements: ");
        for(int[] nums : grid) {
            for(int num : nums) {
                System.out.print(num+" ");
            }
            System.out.print("\n");
        }
    }
}
