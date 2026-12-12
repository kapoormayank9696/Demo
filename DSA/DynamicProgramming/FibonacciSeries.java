// Fibonacci Series Algorithm Implementation in Java
public class FibonacciSeries {

    // Fibonacci using Dynamic Programming with Memoization
    public static int fibonacci(int n,int[] dp) {
        if (n <= 1) {
            return n;
        }

        if (dp[n] != 0) {
            return dp[n];
        }
        
        dp[n] = fibonacci(n - 1, dp) + fibonacci(n - 2, dp);
        return dp[n];
    }

    // Function using Tabulation (Bottom-Up Approach)
    public static int fibonacciTabulation(int n) {
        if(n <= 1) {
            return n;
        }

        int[] nums = new int[n + 1];
        nums[0] = 0;
        nums[1] = 1;

        for (int i = 2; i <= n; i++) {
            nums[i] = nums[i - 1] + nums[i - 2];
        }

        return nums[n];
    }

    // Main function
    public static void main(String[] args) {
        int n = 10; // Example input

        // Initialize dp array for memoization
        int[] dp = new int[n + 1];

        System.out.println("Fibonacci number at position " + n + " is: " + fibonacci(n, dp));
        System.out.println("Fibonacci number at position " + n + " using Tabulation is: " + fibonacciTabulation(n));
    }
}
