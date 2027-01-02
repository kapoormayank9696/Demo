// Ugly Number Algorithm Implementation In Java
public class UglyNumber {
    
    // Ugly Number Function
    public static boolean isUgly(int num) {
        if(num <= 0) return false;
        
        while(num % 2 == 0) num = num / 2;
        while(num % 3 == 0) num = num / 3;
        while(num % 5 == 0) num = num / 5;

        return num == 1;
    }

    // Main function
    public static void main(String[] args) {
        int n = 10;
        System.out.println("Input Number is : "+n);

        if(isUgly(n)) {
            System.out.println(n+" is an Ugly Number");
        }
        else {
            System.out.println(n+" is not an Ugly Number");
        }       
    }
}
