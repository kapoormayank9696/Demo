// Triangle Algorithm Implementation In Java

import java.util.List;

public class Triangle {

    // Function to calculate the minimum path sum in a triangle
    public static int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n+1];

        // DP Store Last Row in it
        for(int i = 0;i < n; i++) {
            dp[i] = triangle.get(n-1).get(i);
        }

        // Now traversal from 2nd last row to first row
        for(int i = n-2 ; i >= 0; i--) {
            for(int j = 0;j <= i; j++) {
                dp[j] = triangle.get(i).get(j) + Math.min(dp[j],dp[j+1]);
            }
        }

        return dp[0];
    }

    // Main function
    public static void main(String[] args) {
        List<List<Integer>> triangle = List.of(
                List.of(2),
                List.of(3, 4),
                List.of(6, 5, 7),
                List.of(4, 1, 8, 3)
        );
        System.out.println("Triangle: " + triangle);
        System.out.println("Minimum path sum in the triangle: " + minimumTotal(triangle));
    }
}

