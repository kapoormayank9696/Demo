// N-th Tribonacci Number Algorithm Implementation In Java
public class N_thTribonacci_Number {
    
    // N-th Tribonacci Number Function
    public static int tribonacci(int n) {
        if(n == 0) {
            return 0;
        }
        
        if(n == 1 || n == 2) {
            return 1;
        }

        int a = 0, b = 1, c = 1,d;
        while(n-- > 2) {
            d = a+b+c;
            a=b;
            b=c;
            c=d;
        }
        return c;
    }

    // Main function
    public static void main(String[] args) {
        int n = 25;
        System.out.println("Number use in it: "+n);
        System.out.println("N-th Tribonacci Number: "+tribonacci(n));
    }
}
