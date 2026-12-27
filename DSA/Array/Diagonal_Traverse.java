// Diagonal Traverse Algorithm Implementation In Java

import java.util.Arrays;
public class Diagonal_Traverse {

    // Diagonal Traverse Function
    public static int[] findDiagonalOrder(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int[] result = new int[n*m];
        int i=0 ,j=0;

        for(int k=0;k<n*m;k++) {
            result[k] = mat[i][j];

            // Moving Up
            if((i+j)%2 == 0) {
                if(j == m-1) {
                    i++;
                } 
                else if (i == 0) {
                    j++;
                } 
                else {
                    i--;
                    j++;
                }
            } 
            
            // Moving Down
            else {
                if(i == n-1) {
                    j++;
                } 
                else if(j == 0) {
                    i++;
                }
                else {
                    j--;
                    i++;
                }
            }
        }

        return result;
    }

    // Main function
    public static void main(String[] args) {
        int[][] mat = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        System.out.println("Before Daigonal Traverse Matrix Print: ");
        for(int[] nums : mat){
            for(int num : nums) {
                System.out.print(num+" ");
            }
            System.out.print("\n");
        }

        int[] result = findDiagonalOrder(mat);
        System.out.println("After Diagonal Order Of Matrix: "+Arrays.toString(result));
    }
}
