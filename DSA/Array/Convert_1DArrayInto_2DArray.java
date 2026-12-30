// Convert 1D Array Into 2D Array Algorithm Implementation In Java
import java.util.Arrays;
public class Convert_1DArrayInto_2DArray {

    // Convert 1D Array Into 2D Array
    public static int[][] construct2DArray(int[] original, int m, int n) {
        if(m*n != original.length) {
            return new int[0][0];
        }

        int[][] result = new int[m][n];
        int k = 0;

        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                result[i][j] = original[k];
                k++;
            }
        }

        return result;
    }

    // Main function
    public static void main(String[] args) {
        int[] original = {1,2,3,4};
        System.out.println("Print Original 1-D Array: "+Arrays.toString(original));
        int m = 2, n = 2;
        int[][] result = construct2DArray(original, m, n);
        System.out.println("\nPrint 2D Array: ");
        for(int[] nums: result) {
            for(int num : nums) {
                System.out.print(num+" ");
            }
            System.out.print("\n");
        }
    }
}
