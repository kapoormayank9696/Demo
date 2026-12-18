// Find Indices of Stable Mountains Algorithm Implementation In Java

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Find_IndicesOfStableMountains {

    // Stable Mountains Function
    public static List<Integer> stableMountains(int[] height, int threshold) {
        List<Integer> result = new ArrayList<>();
        for(int i=1;i<height.length;i++) {
            if(height[i-1] > threshold) {
                result.add(i);
            }
        }
        return result;
    }

    // Main function
    public static void main(String[] args) {
        int[] height = {1,2,3,4,5};
        int threshold = 2;

        System.out.print("Print Height: "+Arrays.toString(height));
        List<Integer> result = stableMountains(height,threshold);;
        System.out.print("\nStable Mountains: ");
    
        for(int num : result) {
            System.out.print(num+" ");
        }
    }
}
