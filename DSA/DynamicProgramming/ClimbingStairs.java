// Climbing Stairs Algorithm Implementation in Java

import java.util.Arrays;
public class ClimbingStairs {

    // Climbing Stairs using Dynamic Programming with Memoization
    public static int climbStairsDP(int n, int[] f) {
        if(n == 1 || n == 2) {
            return n;
        }

        if(f[n] != -1) {
            return f[n];
        }

        return f[n] = climbStairsDP(n-1,f) + climbStairsDP(n-2,f);
    }

    // Function to initiate the climbing stairs calculation
    public static int climbStairs(int n) {
        int[] f = new int[n+1];
        Arrays.fill(f, -1);
        return climbStairsDP(n,f);
    }

    // Main function
    public static void main(String[] args) {
        int n = 5; // Example input
        int result = climbStairs(n);
        System.out.println("Number of ways to climb " + n + " stairs: " + result);
    }
}
