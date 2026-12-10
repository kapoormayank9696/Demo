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

    // Main function
    public static void main(String[] args) {
        int n = 10; // Example input
        int[] dp = new int[n + 1];
        int result = fibonacci(n, dp);
        System.out.println("Fibonacci number at position " + n + " is: " + result);
    }
}
