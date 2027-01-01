// Kth Missing Positive Number Algorithm Implementation In Java
public class Kth_MissingPositiveNumber {
    
    // Find Kth Positive Function
    public static int findKthPositive(int[] arr, int k) {
        
        for(int num : arr) {
            if(num <= k) k++;
            else break;
        }

        return k;
    }

    // Main function
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 7, 11};
        int k = 5;
        
        System.out.print("Print 1D Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.print("\n");
        System.out.println("Mising Positive Numbers From An Array : "+findKthPositive(arr,k));
    }
}

