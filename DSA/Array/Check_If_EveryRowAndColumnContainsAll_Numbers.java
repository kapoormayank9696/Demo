// Check if Every Row and Column Contains All Numbers Algorithm Implementation In Java
public class Check_If_EveryRowAndColumnContainsAll_Numbers {
    
    // Check Valid Matrix
    public static boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        for(int i=0;i<n;i++) {
            boolean[] row = new boolean[n+1];
            boolean[] col = new boolean[n+1];
            for(int j=0;j<n;j++) {
                // Check Rows
                int r = matrix[i][j];
                if(row[r]) {
                    return false;
                }

                row[r] = true;

                // Check Columns
                int c = matrix[j][i];

                if(col[c]) {
                    return false;
                }
                col[c] = true;
            }
        }
        return true;
    }

    // Main function
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3},
            {3,1,2},
            {2,3,1} 
        };

        System.out.println("Print 2D Matrix: ");
        for(int[] nums: matrix) {
            for(int num : nums) {
                System.out.print(num+" ");
            }
            System.out.print("\n");
        }

        System.out.println("Matrix is valid or not: "+checkValid(matrix));
    }
}
