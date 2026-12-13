// House Robber Algorithm Implementation In Java
public class HouseRobber {
    
    // House Robber Function
    public static int houseRobber(int[] nums) {
        int n = nums.length;

        if(n == 1) {
            return nums[0];
        }
        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for(int i=2;i<n;i++){
            dp[i] = Math.max(dp[i-1], nums[i] + dp[i-2]);
        }
        return dp[n - 1];
    }

    // Main function
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        System.out.println("Maximum amount that can be robbed: " + houseRobber(nums));
    }
}
