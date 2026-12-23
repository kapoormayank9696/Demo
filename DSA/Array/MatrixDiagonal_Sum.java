// Matrix Diagonal Sum Algorithm Implementation In Java
public class MatrixDiagonal_Sum {

    // Matrix Diagonal Sum Function
    public static int diagonalSum(int[][] mat) {
        int sum = 0;
        for(int i=0;i<mat.length;i++) {
            for(int j=0;j<mat[i].length;j++) {
                if(i == j || i+j == mat.length-1) {
                    sum = sum + mat[i][j];
                }
            }
        }
        return sum;
    }

    // Main function
    public static void main(String[] args) {
        int[][] mat = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        System.out.println("Display 2D Matrix: ");
        for(int[] nums : mat) {
            for(int num : nums) {
                System.out.print(num+" ");
            }
            System.out.print("\n");
        }

        System.out.println("Diagonal Sum Of 2D Matrix: "+diagonalSum(mat));
    }
}
