// Integer Break Algorithm Implementation In Java
public class IntegerBreak {
    
    // Integer Break By DP
    public static int integerBreak(int n) {
        int[] dp = new int[n+1];
        dp[1] = 0;
        
        for(int i=2; i<= n; i++) {
            for(int j=1; j<i; j++) {
                dp[i] = Math.max(dp[i], j*Math.max(i-j,dp[i-j]));
            }
        }

        return dp[n];
    }

    // Main function
    public static void main(String[] args) {
        int n = 10;
        System.out.println("Integer n: "+n);
        System.out.println("Integer Break From n: "+integerBreak(n));
    }
}
