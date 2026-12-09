// Peak Index in a Mountain Array Algorithm Implementation in Java
public class Peak_Index_InA_MountainArray {
    
    // Function to find the peak index in a mountain array
    public static int peakIndexInMountainArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1; // Move right if the next element is greater
            }
            
            else {
                right = mid; // Move left if the next element is smaller
            }
        }

        return left; // The peak index
    }

    // Main function
    public static void main(String[] args) {
        // Example mountain array
        int[] mountainArray = {0, 2, 4, 6, 5, 3, 1}; 
        int peakIndex = peakIndexInMountainArray(mountainArray);
        
        // Output the peak index
        System.out.println("Peak Index: " + peakIndex);
    }
}
