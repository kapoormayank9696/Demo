// Jump Game Algorithm Implementation In Java
public class JumpGame {

    // Jump Game Function
    public static boolean canJump(int[] nums) {
        int maxReach = 0;

        for(int i=0; i<nums.length; i++) {
            if(i > maxReach) {
                return false;
            }
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        
        return true;
    }

    // Main function
    public static void main(String[] args) {
        int[] nums = {2,3,1,1,4};
        System.out.print("Print nums: ");
        for(int num : nums) {
            System.out.print(num+" ");
        }

        System.out.println("\nJump Game In This Array: "+ canJump(nums));
    }
}
