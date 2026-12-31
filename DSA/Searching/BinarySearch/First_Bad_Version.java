// First Bad Version Algorithm Implementation In Java
public class First_Bad_Version {
    
    // Version Control API
    public static int firstBad = 4;

    // Check Bad Version
    public static boolean isBadVersion(int version) {
        return version >= firstBad;
    }

    // First Bad Version Function
    public static int firstBadVersion(int n) {
        int start = 1 , end = n;
        
        while(start <= end) {
            int mid = start + (end-start)/2;
            if(!isBadVersion(mid)) {
                start = mid+1;
            } else {
                end = mid-1;
            }
        }

        return start;
    }

    // Main function
    public static void main(String[] args) {
        int n = 5;
        System.out.println("Input number n is : "+n);
        System.out.println("First Bad Version n is : "+firstBadVersion(n));
    }
}
