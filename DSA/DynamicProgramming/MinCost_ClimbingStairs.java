// Min Cost Climbing Stairs Algorithm Implementation In Java

import java.util.Arrays;
public class MinCost_ClimbingStairs {
    
    // Function Min Cost Climbing Stairs
    public static int minCostClimbingStairs (int[] cost) {
        int n = cost.length;
        int[] dp = new int[n+1];
        dp[0] = cost[0];
        dp[1] = cost[1];

        for(int i = 2;i < n; i++){
            dp[i] = cost[i] + Math.min(dp[i-1], dp[i-2]);
        }
        return Math.min(dp[n-1], dp[n-2]);
    }

    // Main function
    public static void main(String[] args) {
        int[] cost = {10, 15, 20};
        System.out.println("Print cost of Stairs: "+Arrays.toString(cost));
        System.out.println("Minimum cost to reach the top: " + minCostClimbingStairs(cost));
    }
}
