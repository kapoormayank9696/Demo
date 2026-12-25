// Transpose Matrix Algorithm Implementation In Java
public class TransposeMatrix {
    
    // Transpose Matrix Function
    public static int[][] transpose(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[][] result = new int[m][n];

        for(int i=0;i < n; i++) {
            for(int j=0;j < m; j++) {
                result[j][i] = matrix[i][j];
            }
        }
        return result;
    }

    // Main function
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        System.out.println("Before Transpose Matrix Print: ");
        for(int[] nums : matrix) {
            for(int num : nums) {
                System.out.print(num+" ");
            }
            System.out.print('\n');
        }

        int[][] result = transpose(matrix);
        System.out.println("\nAfter Transpose Matrix : ");
        for(int[] nums : result) {
            for(int num : nums) {
                System.out.print(num+" ");
            }
            System.out.print('\n');
        }
    }
}
