// LeetCode Problem 540 : Single Element in a Sorted Array

import java.util.Arrays;
public class Solution540 {
    
    // Single Non Duplicate Function
    public static int singleNonDuplicate(int[] nums) {
        int k = 0;
        for(int i = 0; i < nums.length; i++) {
            k = k ^ nums[i];
        }
        return k;
    }

    // Main function
    public static void main(String[] args) {
        int[] nums= {3,3,7,7,10,11,11};
        System.out.println("Array nums: "+Arrays.toString(nums));

        System.out.println("Single Non Duplicate Element From An Array: "+singleNonDuplicate(nums));
    }
}
