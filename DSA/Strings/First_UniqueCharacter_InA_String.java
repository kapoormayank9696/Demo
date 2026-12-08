// First Unique Character in a String Algorithm Implementation In Java
public class First_UniqueCharacter_InA_String {

    // Function to find the first unique character in a string
    public static int firstUniqChar(String s) {
        int[] arr = new int[26];
        for(int i=0; i<s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }
        for(int i=0; i<s.length(); i++) {
            if(arr[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }

    // Main function
    public static void main(String[] args) {
       String s = "leetcode";
       System.out.println("Input String: " + s); 
       int index = firstUniqChar(s);
       System.out.println("Index of first unique character: " + index);
    }
}
