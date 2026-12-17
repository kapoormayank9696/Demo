// Decode Ways Algorithm Implementation In Java
public class DecodeWays {

    // Decode Ways Function
    public static int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n+1];
        dp[0] = 1;

        for(int i=1; i<=n; i++) {
            if(s.charAt(i-1) != '0') {
                dp[i] = dp[i] + dp[i-1];
            }

            if(i > 1 && (s.charAt(i-2) == '1' || s.charAt(i-2) == '2' && s.charAt(i-2) <= '6')) {
                dp[i] = dp[i] + dp[i-2];
            }
        }
        
        return dp[n];
    }

    // Main function
    public static void main(String[] args) {
        String s = "226";
        System.out.println("String s: "+s);

        System.out.println("Decode Ways: "+numDecodings(s));
    }
}
