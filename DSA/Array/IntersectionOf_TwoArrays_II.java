// Intersection of Two Arrays II Algorithm Implementation In Java

import java.util.Arrays;
public class IntersectionOf_TwoArrays_II {
    
    // Intersect Function
    public static int[] intersect(int[] nums1, int[] nums2) {
        int k = 0;
        for(int i = 0;i < nums1.length; i++) {
            for(int j = 0;j < nums2.length; j++) {
                if(nums1[i] == nums2[j]) {
                    nums1[k] = nums2[j];
                    k++;
                    nums2[j] = -1;
                    break;
                }
            }
        }
        return Arrays.copyOf(nums1,k);
    }

    // Main function
    public static void main(String[] args) {
        int[] nums1 = {4,9,5};
        int[] nums2 = {9,4,9,8,4};

        System.out.println("Print nums1: "+Arrays.toString(nums1));
        System.out.println("Print nums2: "+Arrays.toString(nums2));

        System.out.println("Intresect Array from nums1 and nums2: "+Arrays.toString(intersect(nums1,nums2)));
    }
}
